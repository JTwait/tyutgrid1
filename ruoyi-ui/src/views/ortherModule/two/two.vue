<template>
  <div class="plan-simulation">
    <div class="header">
      <h2>发电计划模拟</h2>
      <p class="subtitle">基于预测数据制定发电计划，通过人工调整观察偏差变化</p>
    </div>

    <!-- 控制面板 -->
    <div class="control-panel">
      <div class="control-row">
        <div class="date-selector">
          <label for="dateSelect">选择日期: </label>
          <select id="dateSelect" v-model="selectedDate" @change="loadDayData">
            <option v-for="date in availableDates" :key="date" :value="date">
              {{ date }}
            </option>
          </select>
        </div>

        <div class="control-buttons">
          <button class="btn" @click="resetAdjustments">重置调整</button>
          <button class="btn" @click="autoOptimize">自动优化</button>
        </div>
      </div>

      <!-- 统计信息 -->
      <div class="stats-panel">
        <div class="stat-item">
          <div class="stat-label">预测偏差率</div>
          <div class="stat-value" :class="getDeviationClass(deviationRate)">
            {{ deviationRate.toFixed(2) }}%
          </div>
        </div>
        <div class="stat-item">
          <div class="stat-label">调整次数</div>
          <div class="stat-value">{{ adjustmentCount }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">最大偏差</div>
          <div class="stat-value">{{ maxDeviation.toFixed(1) }} MW</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">平均偏差</div>
          <div class="stat-value">{{ avgDeviation.toFixed(1) }} MW</div>
        </div>
      </div>
    </div>

    <!-- 图表容器 -->
    <div ref="chartContainer" class="chart-container"></div>

    <!-- 拖拽说明 -->
    <div class="drag-instructions">
      <div class="instruction-item">
        <div class="instruction-icon">↕️</div>
        <div class="instruction-text">拖动预测曲线上的点来调整发电计划</div>
      </div>
      <div class="instruction-item">
        <div class="instruction-icon">📊</div>
        <div class="instruction-text">灰色区域显示调整后与实际的偏差</div>
      </div>
      <div class="instruction-item">
        <div class="instruction-icon">🎯</div>
        <div class="instruction-text">目标是减少灰色区域面积（降低偏差）</div>
      </div>
    </div>

    <!-- 模拟结果 -->
    <div class="result-panel">
      <h3>模拟结果分析</h3>
      <div class="result-content">
        <p v-if="deviationRate < 5" class="good-result">
          ✅ 优秀！您的调整将偏差率降低到{{ deviationRate.toFixed(2) }}%，这是一个非常好的结果。
        </p>
        <p v-else-if="deviationRate < 10" class="medium-result">
          ⚠️ 良好！偏差率为{{ deviationRate.toFixed(2) }}%，仍有改进空间。
        </p>
        <p v-else class="poor-result">
          ❌ 需要注意！偏差率{{ deviationRate.toFixed(2) }}%较高，请考虑重新调整。
        </p>

        <div class="improvement">
          <p v-if="originalDeviationRate > 0">
            原始预测偏差率: <strong>{{ originalDeviationRate.toFixed(2) }}%</strong>
            → 调整后: <strong>{{ deviationRate.toFixed(2) }}%</strong>
            <span v-if="deviationRate < originalDeviationRate" class="improvement-text">
              (降低了{{ (originalDeviationRate - deviationRate).toFixed(2) }}%)
            </span>
          </p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
export default {
  name: 'PowerPlanSimulation',

  data() {
    return {
      selectedDate: '2025-12-17',
      availableDates: ['2025-12-17', '2025-12-18', '2025-12-19', '2025-12-20'],
      chartInstance: null,

      // 数据
      timeData: [],
      originalPrediction: [],  // 原始预测
      adjustedPlan: [],        // 调整后的计划
      actualData: [],          // 实际数据

      // 统计
      deviationRate: 0,
      originalDeviationRate: 0,
      maxDeviation: 0,
      avgDeviation: 0,
      adjustmentCount: 0,

      // 拖拽相关
      isDragging: false,
      dragIndex: -1,
      dragStartY: 0
    }
  },

  mounted() {
    this.initData()
    this.initChart()
    this.loadDayData()
  },

  methods: {
    // 初始化数据
    initData() {
      this.timeData = Array.from({ length: 24 }, (_, i) => `${i}:00`)
    },

    // 加载选定日期的数据
    loadDayData() {
      // 生成模拟数据
      this.generateSimulationData()

      // 初始化调整计划（开始时与原始预测相同）
      this.adjustedPlan = [...this.originalPrediction]
      this.adjustmentCount = 0

      // 计算原始偏差
      this.calculateDeviation(this.originalPrediction)
      this.originalDeviationRate = this.deviationRate

      // 更新图表
      this.updatePlanChart()
    },

    // 生成模拟数据
    generateSimulationData() {
      // 基于日期生成不同的数据模式
      const dateSeed = this.selectedDate.charCodeAt(11) || 1

      // 生成原始预测数据（模拟预测算法的输出）
      this.originalPrediction = Array.from({ length: 24 }, (_, i) => {
        // 基本曲线 + 随机波动
        const base = 30 + 20 * Math.sin((i - 6) * Math.PI / 12)
        const random = Math.sin(i * 0.5 + dateSeed) * 5
        return Math.max(0, base + random)
      })

      // 生成实际数据（模拟实际情况）
      this.actualData = Array.from({ length: 24 }, (_, i) => {
        // 在实际数据中添加额外随机性，模拟预测误差
        const prediction = this.originalPrediction[i]
        const error = (Math.random() - 0.5) * 8
        return Math.max(0, prediction + error)
      })
    },

    // 初始化图表
    initChart() {
      const container = this.$refs.chartContainer
      if (!container) return

      this.chartInstance = echarts.init(container)

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '发电计划与实际情况对比',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 'bold'
          }
        },
        tooltip: {
          trigger: 'axis',
          formatter: function(params) {
            let result = params[0].name + '<br/>'
            params.forEach(param => {
              const value = param.value.toFixed(1)
              const marker = param.marker
              const seriesName = param.seriesName
              result += `${marker} ${seriesName}: ${value} MW<br/>`
            })
            return result
          }
        },
        legend: {
          data: ['原始预测', '调整计划', '实际发电'],
          top: 30
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: '15%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: this.timeData,
          axisLabel: {
            interval: 1
          }
        },
        yAxis: {
          type: 'value',
          name: '功率 (MW)',
          min: 0
        },
        series: [] // 系列数据会在update方法中填充
      }

      this.chartInstance.setOption(option)
    },

    // 绑定拖拽事件
    bindDragEvents() {
      if (!this.chartInstance) return

      const chartDom = this.chartInstance.getDom()

      chartDom.addEventListener('mousedown', this.handleMouseDown)
      chartDom.addEventListener('mousemove', this.handleMouseMove)
      chartDom.addEventListener('mouseup', this.handleMouseUp)
      chartDom.addEventListener('mouseleave', this.handleMouseUp)
    },

    // 鼠标按下事件
    handleMouseDown(event) {
      if (!this.chartInstance) return

      const pointInPixel = [event.offsetX, event.offsetY]
      const pointInGrid = this.chartInstance.convertFromPixel('grid', pointInPixel)

      if (pointInGrid) {
        const hourIndex = Math.round(pointInGrid[0])
        if (hourIndex >= 0 && hourIndex < 24) {
          this.isDragging = true
          this.dragIndex = hourIndex
          this.dragStartY = pointInPixel[1]
        }
      }
    },

    // 鼠标移动事件
    handleMouseMove(event) {
      if (!this.isDragging || !this.chartInstance) return

      const pointInPixel = [event.offsetX, event.offsetY]
      const pointInGrid = this.chartInstance.convertFromPixel('grid', pointInPixel)

      if (pointInGrid) {
        const newValue = Math.max(0, Math.round(pointInGrid[1]))

        // 更新调整计划
        if (newValue !== this.adjustedPlan[this.dragIndex]) {
          this.adjustedPlan[this.dragIndex] = newValue
          this.adjustmentCount++

          // 重新计算偏差
          this.calculateDeviation(this.adjustedPlan)

          // 更新图表
          this.updatePlanChart()
        }
      }
    },

    // 鼠标释放事件
    handleMouseUp() {
      this.isDragging = false
      this.dragIndex = -1
    },

    // 更新图表数据
    updatePlanChart() {
      // 计算偏差区域数据
      const deviationData = this.actualData.map((actual, index) => {
        const adjusted = this.adjustedPlan[index]
        return adjusted - actual
      })

      const option = {
        xAxis: {
          data: this.timeData
        },
        series: [
          {
            name: '原始预测',
            type: 'line',
            data: this.originalPrediction,
            smooth: true,
            lineStyle: {
              color: '#95a5a6',
              width: 2,
              type: 'dashed'
            },
            itemStyle: {
              color: '#95a5a6'
            }
          },
          {
            name: '调整计划',
            type: 'line',
            data: this.adjustedPlan,
            smooth: true,
            lineStyle: {
              color: '#3498db',
              width: 4
            },
            itemStyle: {
              color: '#3498db'
            },
            symbol: 'circle',
            symbolSize: 8,
            emphasis: {
              itemStyle: {
                color: '#e74c3c',
                borderColor: '#fff',
                borderWidth: 2
              }
            }
          },
          {
            name: '实际发电',
            type: 'line',
            data: this.actualData,
            smooth: true,
            lineStyle: {
              color: '#2ecc71',
              width: 3
            },
            itemStyle: {
              color: '#2ecc71'
            }
          },
          {
            name: '偏差区域',
            type: 'bar',
            data: deviationData,
            barWidth: '60%',
            itemStyle: {
              color: function(params) {
                // 正偏差（计划>实际）用红色，负偏差用蓝色
                return params.value >= 0 ? 'rgba(231, 76, 60, 0.3)' : 'rgba(52, 152, 219, 0.3)'
              }
            },
            tooltip: {
              show: false
            }
          }
        ]
      }

      if (this.chartInstance) {
        this.chartInstance.setOption(option)
      }
    },

    // 计算偏差
    calculateDeviation(planData) {
      let totalDeviation = 0
      let maxDev = 0
      let totalPower = 0

      for (let i = 0; i < 24; i++) {
        const deviation = Math.abs(planData[i] - this.actualData[i])
        totalDeviation += deviation
        totalPower += this.actualData[i]

        if (deviation > maxDev) {
          maxDev = deviation
        }
      }

      this.maxDeviation = maxDev
      this.avgDeviation = totalDeviation / 24
      this.deviationRate = (totalDeviation / totalPower) * 100
    },

    // 重置调整
    resetAdjustments() {
      this.adjustedPlan = [...this.originalPrediction]
      this.adjustmentCount = 0
      this.calculateDeviation(this.adjustedPlan)
      this.updatePlanChart()
    },

    // 自动优化（模拟智能调整）
    autoOptimize() {
      this.adjustedPlan = this.actualData.map((actual, index) => {
        // 模拟智能算法调整：向实际值靠近
        const original = this.originalPrediction[index]
        const adjustment = (actual - original) * 0.7 // 模拟算法调整70%
        return Math.max(0, original + adjustment)
      })

      this.adjustmentCount = 5 // 模拟算法进行了5次调整
      this.calculateDeviation(this.adjustedPlan)
      this.updatePlanChart()
    },

    // 获取偏差率对应的CSS类
    getDeviationClass(rate) {
      if (rate < 5) return 'good'
      if (rate < 10) return 'medium'
      return 'poor'
    },

    // 处理窗口大小变化
    handleResize() {
      if (this.chartInstance) {
        this.chartInstance.resize()
      }
    },

    // 组件销毁前清理
    beforeUnmount() {
      window.removeEventListener('resize', this.handleResize)
      if (this.chartInstance) {
        const chartDom = this.chartInstance.getDom()

        chartDom.removeEventListener('mousedown', this.handleMouseDown)
        chartDom.removeEventListener('mousemove', this.handleMouseMove)
        chartDom.removeEventListener('mouseup', this.handleMouseUp)
        chartDom.removeEventListener('mouseleave', this.handleMouseUp)

        this.chartInstance.dispose()
      }
    }
  }
}
</script>

<style scoped>
.plan-simulation {
  background: white;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.08);
  margin-bottom: 30px;
}

.header {
  margin-bottom: 24px;
  text-align: center;
}

.header h2 {
  color: #2c3e50;
  margin-bottom: 8px;
  font-size: 24px;
}

.subtitle {
  color: #7f8c8d;
  font-size: 14px;
}

.control-panel {
  background: #f8fafc;
  border-radius: 10px;
  padding: 20px;
  margin-bottom: 24px;
  border: 1px solid #e9ecef;
}

.control-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  flex-wrap: wrap;
  gap: 16px;
}

.date-selector {
  display: flex;
  align-items: center;
}

.date-selector label {
  font-weight: 600;
  color: #2c3e50;
  margin-right: 10px;
}

.date-selector select {
  padding: 8px 16px;
  border-radius: 6px;
  border: 1px solid #ddd;
  background: white;
  font-size: 14px;
  color: #2c3e50;
  min-width: 150px;
}

.control-buttons {
  display: flex;
  gap: 12px;
}

.btn {
  padding: 10px 20px;
  border-radius: 6px;
  border: none;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s;
}

.btn:first-child {
  background: #95a5a6;
  color: white;
}

.btn:first-child:hover {
  background: #7f8c8d;
}

.btn:last-child {
  background: #3498db;
  color: white;
}

.btn:last-child:hover {
  background: #2980b9;
}

.stats-panel {
  display: flex;
  justify-content: space-around;
  flex-wrap: wrap;
  gap: 16px;
  padding-top: 20px;
  border-top: 1px solid #e9ecef;
}

.stat-item {
  background: white;
  border-radius: 8px;
  padding: 16px;
  text-align: center;
  min-width: 140px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.stat-label {
  font-size: 12px;
  color: #7f8c8d;
  margin-bottom: 6px;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
}

.stat-value.good {
  color: #27ae60;
}

.stat-value.medium {
  color: #f39c12;
}

.stat-value.poor {
  color: #e74c3c;
}

.chart-container {
  height: 500px;
  width: 100%;
  margin-bottom: 24px;
  cursor: pointer;
}

.drag-instructions {
  display: flex;
  justify-content: space-around;
  background: #f8f9fa;
  border-radius: 8px;
  padding: 16px;
  margin-bottom: 24px;
  flex-wrap: wrap;
  gap: 16px;
}

.instruction-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.instruction-icon {
  font-size: 20px;
}

.instruction-text {
  font-size: 14px;
  color: #5a6c7d;
}

.result-panel {
  background: #f8fafc;
  border-radius: 8px;
  padding: 20px;
  border-left: 4px solid #3498db;
}

.result-panel h3 {
  color: #2c3e50;
  margin-bottom: 16px;
  font-size: 18px;
}

.result-content p {
  margin-bottom: 12px;
  line-height: 1.6;
  padding: 10px;
  border-radius: 6px;
}

.good-result {
  background: rgba(39, 174, 96, 0.1);
  color: #27ae60;
  border-left: 4px solid #27ae60;
}

.medium-result {
  background: rgba(243, 156, 18, 0.1);
  color: #f39c12;
  border-left: 4px solid #f39c12;
}

.poor-result {
  background: rgba(231, 76, 60, 0.1);
  color: #e74c3c;
  border-left: 4px solid #e74c3c;
}

.improvement {
  margin-top: 16px;
  padding: 12px;
  background: white;
  border-radius: 6px;
  border: 1px solid #e9ecef;
}

.improvement-text {
  color: #27ae60;
  font-weight: bold;
  margin-left: 8px;
}

@media (max-width: 768px) {
  .control-row {
    flex-direction: column;
    align-items: stretch;
  }

  .date-selector {
    justify-content: space-between;
  }

  .control-buttons {
    justify-content: center;
  }

  .stats-panel {
    flex-direction: column;
    align-items: center;
  }

  .stat-item {
    width: 100%;
  }

  .drag-instructions {
    flex-direction: column;
  }
}
</style>
