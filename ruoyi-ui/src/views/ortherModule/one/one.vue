<template>
  <div class="complementary-simulator">
    <div class="header">
      <h2>风光互补平滑效果模拟器</h2>
      <p class="subtitle">调整风电和光伏的容量比例，观察总功率曲线的平滑效果变化</p>
    </div>

    <!-- 控制面板 -->
    <div class="control-panel">
      <div class="control-group">
        <div class="control-row">
          <label class="control-label">风电容量比例: <span class="value">{{ windRatio }}%</span></label>
          <div class="slider-container">
            <input
              type="range"
              min="0"
              max="100"
              v-model="windRatio"
              class="slider"
              @input="updateComplementaryChart"
            />
          </div>
        </div>

        <div class="control-row">
          <label class="control-label">光伏容量比例: <span class="value">{{ pvRatio }}%</span></label>
          <div class="slider-container">
            <input
              type="range"
              min="0"
              max="100"
              v-model="pvRatio"
              class="slider"
              @input="updateComplementaryChart"
            />
          </div>
        </div>
      </div>

      <!-- 统计面板 -->
      <div class="stats-panel">
        <div class="stat-item">
          <div class="stat-label">总波动系数</div>
          <div class="stat-value">{{ totalFluctuation.toFixed(4) }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">最大功率 (MW)</div>
          <div class="stat-value">{{ maxPower.toFixed(1) }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">最小功率 (MW)</div>
          <div class="stat-value">{{ minPower.toFixed(1) }}</div>
        </div>
        <div class="stat-item">
          <div class="stat-label">峰谷差 (MW)</div>
          <div class="stat-value">{{ (maxPower - minPower).toFixed(1) }}</div>
        </div>
      </div>
    </div>

    <!-- 图表容器 -->
    <div ref="chartContainer" class="chart-container"></div>

    <!-- 说明区域 -->
    <div class="explanation">
      <h3>模拟说明</h3>
      <p>1. 本模拟器使用24小时的风电和光伏模拟数据，展示风光互补的平滑效果。</p>
      <p>2. 风电数据模拟了典型的风速变化，光伏数据模拟了日出到日落的辐照度变化。</p>
      <p>3. 调整风电和光伏的容量比例，可以观察到总功率曲线的波动性变化。</p>
      <p>4. 波动系数计算了总功率的标准差，数值越小表示曲线越平滑。</p>
      <button class="btn-reset" @click="resetValues">重置比例</button>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
export default {
  name: 'WindSolarComplementary',

  data() {
    return {
      windRatio: 50, // 风电比例
      pvRatio: 50,   // 光伏比例
      chartInstance: null,
      timeData: [],     // 时间数据
      windData: [],     // 风电数据
      pvData: [],       // 光伏数据
      totalData: [],    // 总功率数据
      maxPower: 0,
      minPower: 0,
      totalFluctuation: 0
    }
  },

  mounted() {
    this.initData()
    this.initChart()
    this.updateComplementaryChart()
  },

  methods: {
    // 初始化模拟数据
    initData() {
      // 生成24小时的时间数据（0-23点）
      this.timeData = Array.from({ length: 24 }, (_, i) => `${i}:00`)

      // 生成风电模拟数据（模拟风速变化）
      this.windData = Array.from({ length: 24 }, (_, i) => {
        // 模拟夜间风大，白天风小的变化
        const base = 30 + 20 * Math.sin((i - 2) * Math.PI / 12)
        const random = Math.random() * 10 - 5 // 添加随机波动
        return Math.max(0, base + random)
      })

      // 生成光伏模拟数据（模拟日间发电）
      this.pvData = Array.from({ length: 24 }, (_, i) => {
        // 模拟日出到日落的变化，6点到18点有发电
        if (i >= 6 && i <= 18) {
          const hour = i - 6
          // 抛物线模拟正午发电量最高
          const value = 50 * Math.sin(hour * Math.PI / 12)
          const random = Math.random() * 5 - 2.5
          return Math.max(0, value + random)
        }
        return 0
      })

      // 计算初始总功率
      this.calculateTotalPower()
    },

    // 计算总功率
    calculateTotalPower() {
      this.totalData = this.timeData.map((_, index) => {
        const wind = this.windData[index] * (this.windRatio / 100)
        const pv = this.pvData[index] * (this.pvRatio / 100)
        return wind + pv
      })

      // 计算统计数据
      this.maxPower = Math.max(...this.totalData)
      this.minPower = Math.min(...this.totalData)

      // 计算波动系数（标准差）
      const mean = this.totalData.reduce((a, b) => a + b) / this.totalData.length
      const variance = this.totalData.reduce((sum, value) => {
        return sum + Math.pow(value - mean, 2)
      }, 0) / this.totalData.length
      this.totalFluctuation = Math.sqrt(variance)
    },

    // 初始化图表
    // 初始化图表的方法
    initChart() {
      const container = this.$refs.chartContainer
      if (!container) return

      this.chartInstance = echarts.init(container)

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '风光互补出力曲线',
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
          data: ['风电功率', '光伏功率', '总功率'],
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

    // 更新图表数据
    updateComplementaryChart() {
      // 确保比例总和为100%
      this.pvRatio = 100 - this.windRatio

      // 重新计算总功率
      this.calculateTotalPower()

      // 准备图表数据
      const option = {
        xAxis: {
          data: this.timeData
        },
        series: [
          {
            name: '风电功率',
            type: 'line',
            data: this.windData.map(val => val * (this.windRatio / 100)),
            smooth: true,
            lineStyle: {
              color: '#3498db',
              width: 3
            },
            itemStyle: {
              color: '#3498db'
            },
            areaStyle: {
              color: {
                type: 'linear',
                x: 0, y: 0, x2: 0, y2: 1,
                colorStops: [{
                  offset: 0, color: 'rgba(52, 152, 219, 0.6)'
                }, {
                  offset: 1, color: 'rgba(52, 152, 219, 0.1)'
                }]
              }
            }
          },
          {
            name: '光伏功率',
            type: 'line',
            data: this.pvData.map(val => val * (this.pvRatio / 100)),
            smooth: true,
            lineStyle: {
              color: '#f39c12',
              width: 3
            },
            itemStyle: {
              color: '#f39c12'
            },
            areaStyle: {
              color: {
                type: 'linear',
                x: 0, y: 0, x2: 0, y2: 1,
                colorStops: [{
                  offset: 0, color: 'rgba(243, 156, 18, 0.6)'
                }, {
                  offset: 1, color: 'rgba(243, 156, 18, 0.1)'
                }]
              }
            }
          },
          {
            name: '总功率',
            type: 'line',
            data: this.totalData,
            smooth: true,
            lineStyle: {
              color: '#2ecc71',
              width: 4
            },
            itemStyle: {
              color: '#2ecc71'
            }
          }
        ]
      }

      if (this.chartInstance) {
        this.chartInstance.setOption(option)
      }
    },

    // 重置比例
    resetValues() {
      this.windRatio = 50
      this.updateComplementaryChart()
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
        this.chartInstance.dispose()
      }
    }
  }
}
</script>

<style scoped>
.complementary-simulator {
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

.control-group {
  margin-bottom: 20px;
}

.control-row {
  margin-bottom: 16px;
  display: flex;
  align-items: center;
}

.control-label {
  min-width: 160px;
  font-weight: 600;
  color: #2c3e50;
}

.control-label .value {
  color: #3498db;
  font-weight: bold;
  margin-left: 8px;
}

.slider-container {
  flex: 1;
  display: flex;
  align-items: center;
}

.slider {
  flex: 1;
  height: 8px;
  -webkit-appearance: none;
  background: linear-gradient(to right, #1abc9c, #3498db);
  border-radius: 4px;
  outline: none;
  margin: 0 15px;
}

.slider::-webkit-slider-thumb {
  -webkit-appearance: none;
  width: 24px;
  height: 24px;
  border-radius: 50%;
  background: #2c3e50;
  cursor: pointer;
  border: 3px solid white;
  box-shadow: 0 2px 6px rgba(0,0,0,0.2);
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
  min-width: 120px;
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
  color: #2c3e50;
}

.chart-container {
  height: 450px;
  width: 100%;
  margin-bottom: 24px;
}

.explanation {
  background: #f8fafc;
  border-radius: 8px;
  padding: 20px;
  font-size: 14px;
  color: #5a6c7d;
  border-left: 4px solid #3498db;
}

.explanation h3 {
  color: #2c3e50;
  margin-bottom: 12px;
  font-size: 16px;
}

.explanation p {
  margin-bottom: 8px;
  line-height: 1.5;
}

.btn-reset {
  background: #3498db;
  color: white;
  border: none;
  padding: 10px 24px;
  border-radius: 6px;
  font-weight: 600;
  cursor: pointer;
  margin-top: 16px;
  transition: background 0.3s;
}

.btn-reset:hover {
  background: #2980b9;
}

@media (max-width: 768px) {
  .control-row {
    flex-direction: column;
    align-items: flex-start;
  }

  .control-label {
    margin-bottom: 10px;
  }

  .slider-container {
    width: 100%;
  }

  .stats-panel {
    flex-direction: column;
    align-items: center;
  }

  .stat-item {
    width: 100%;
  }
}
</style>
