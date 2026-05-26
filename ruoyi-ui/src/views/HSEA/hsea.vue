<template>
  <div class="dashboard">
    <!-- 顶部标题栏 -->
    <div class="top-bar">
      <div class="logo-area">
        <h1>谐波状态时空演化分析台</h1>
        <p>Harmonic State Spatiotemporal Evolution Analysis Platform</p>
      </div>
      <div class="datetime-area">{{ datetimeText }}</div>
    </div>

    <!-- 三列主体 -->
    <div class="three-columns">
      <!-- 第一列：静态特征与模型监控 -->
      <div class="column">
        <div class="column-title">📊 静态特征与模型监控</div>
        <div class="card" style="flex:2;">
          <div class="card-header">📈 概览</div>
          <div id="overview-donut" class="overview-chart-top" style="flex:1;min-height:120px;"></div>
          <div class="divider"></div>
          <div id="overview-bar" class="overview-chart-bottom" style="flex:1;min-height:120px;"></div>
        </div>
        <div class="card" style="flex:1.4;">
          <div class="card-header">📈 训练</div>
          <div id="training-trend" class="chart-container"></div>
        </div>
      </div>

      <!-- 第二列：时空双流联合展示 -->
      <div class="column">
        <div class="column-title">🌊 时空双流联合展示</div>
        <div class="card" style="flex:0.3;">
          <div class="card-header">🔍 筛选操作区</div>
          <div class="filter-area">
            <div class="filter-row">
              <span class="filter-label">谐波阶次切换：</span>
              <select id="harmonicSelect" class="harmonic-select" v-model="selectedHarmonic" @change="onHarmonicChange">
                <option value="3">3次谐波</option>
                <option value="9">9次谐波</option>
                <option value="13">13次谐波</option>
              </select>
              <div class="info-badge">当前: {{ selectedHarmonic }}次谐波 | 节点数: 108</div>
            </div>
          </div>
        </div>
        <div class="card" style="flex:2.2;">
          <div class="card-header">🌐 谐波传播拓扑图</div>
          <div id="node-graph" class="chart-container"></div>
        </div>
      </div>

      <!-- 第三列：误差分析结果 -->
      <div class="column">
        <div class="column-title">📉 误差分析结果</div>
        <div class="card" style="flex:1.2;">
          <div class="card-header">📊 误差分布</div>
          <div id="boxplot-chart" class="chart-container"></div>
        </div>
        <div class="card" style="flex:1.5;">
          <div class="card-header">🎯 算法拟合精度</div>
          <div id="scatter-chart" class="chart-container"></div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
// 需要在项目中安装 echarts: npm install echarts
import * as echarts from 'echarts'

// ==================== 默认数据 ====================
const DEFAULT_DATA = {
  disturbanceData: [
    {name: '电压骤降', value: 32, color: '#f97316'},
    {name: '滤波注入', value: 28, color: '#3b82f6'},
    {name: '频率波动', value: 18, color: '#a855f7'}
  ],
  harmonicSampleData: {
    categories: ['3次谐波', '9次谐波', '13次谐波'],
    series: [
      {name: '电压骤降', data: [320, 280, 240], color: '#f97316'},
      {name: '滤波注入', data: [400, 260, 220], color: '#3b82f6'},
      {name: '频率波动', data: [280, 300, 260], color: '#a855f7'}
    ]
  },
  trainingData: {
    epochs: [0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100],
    rmse: [2.50, 1.20, 1.15, 0.80, 0.70, 0.65, 0.60, 0.55, 0.50, 0.48, 0.45],
    mae: [2.10, 1.00, 0.70, 0.45, 0.35, 0.30, 0.25, 0.20, 0.18, 0.15, 0.12],
    tmd: [2.10, 1.05, 0.90, 0.75, 0.65, 0.60, 0.55, 0.50, 0.48, 0.46, 0.44]
  },
  errorDistributionData: {
    estimated: [-0.32, -0.28, -0.15, -0.08, 0.02, 0.05, 0.12, 0.18, 0.25, 0.35, 0.42, 0.48, 0.55, 0.62, 0.78, 0.85, 0.92, 1.05, 1.18, 1.35],
    actual: [-0.45, -0.38, -0.22, -0.12, -0.05, 0.01, 0.08, 0.15, 0.22, 0.30, 0.38, 0.45, 0.52, 0.60, 0.70, 0.82, 0.95, 1.10, 1.28, 1.50]
  },
  fitAccuracyData: {
    points: [
      [1.2, 1.18], [1.5, 1.48], [1.8, 1.75], [2.0, 2.02], [2.3, 2.28],
      [2.5, 2.47], [2.8, 2.82], [3.0, 2.96], [3.2, 3.18], [3.5, 3.52],
      [3.8, 3.75], [4.0, 4.03], [4.2, 4.18], [4.5, 4.48], [4.8, 4.76],
      [5.0, 5.02], [5.3, 5.28], [5.5, 5.48], [5.8, 5.82], [6.0, 5.96],
      [1.0, 0.98], [2.2, 2.18], [3.3, 3.32], [4.4, 4.38], [5.6, 5.58]
    ],
    idealLine: [[0.5, 0.5], [1.0, 1.0], [1.5, 1.5], [2.0, 2.0], [2.5, 2.5], [3.0, 3.0], [3.5, 3.5], [4.0, 4.0], [4.5, 4.5], [5.0, 5.0], [5.5, 5.5], [6.0, 6.0]]
  }
}

export default {
  name: 'Screen2HarmonicDashboard',

  data() {
    return {
      datetimeText: '',
      datetimeTimer: null,
      selectedHarmonic: '3',
      currentData: JSON.parse(JSON.stringify(DEFAULT_DATA)),
      charts: {}
    }
  },

  mounted() {
    this.startClock()
    this.$nextTick(() => {
      this.initCharts()
      this.refreshAllCharts()
      this.renderNodeGraph('3')
    })
    window.addEventListener('resize', this.resizeAll)

    // 暴露全局接口供外部调用（可选）
    window.updateChartData = (newData) => {
      this.updateData(newData)
      this.refreshAllCharts()
    }
    window.fetchChartData = (apiUrl) => this.fetchData(apiUrl)
  },

  beforeDestroy() {
    if (this.datetimeTimer) clearInterval(this.datetimeTimer)
    Object.values(this.charts).forEach(c => c && c.dispose())
    window.removeEventListener('resize', this.resizeAll)
  },

  methods: {
    // ===== 时钟 =====
    startClock() {
      this.updateDatetime()
      this.datetimeTimer = setInterval(this.updateDatetime, 1000)
    },
    updateDatetime() {
      this.datetimeText = new Date().toLocaleString('zh-CN', {hour12: false})
    },

    // ===== 数据管理 =====
    updateData(newData) {
      if (newData.disturbanceData) this.currentData.disturbanceData = newData.disturbanceData
      if (newData.harmonicSampleData) this.currentData.harmonicSampleData = newData.harmonicSampleData
      if (newData.trainingData) this.currentData.trainingData = newData.trainingData
      if (newData.errorDistributionData) this.currentData.errorDistributionData = newData.errorDistributionData
      if (newData.fitAccuracyData) this.currentData.fitAccuracyData = newData.fitAccuracyData
    },
    async fetchData(apiUrl) {
      try {
        const res = await fetch(apiUrl)
        if (!res.ok) throw new Error(`HTTP ${res.status}`)
        const data = await res.json()
        this.updateData(data)
        return true
      } catch (e) {
        console.warn('接口获取失败，使用默认数据:', e)
        return false
      }
    },
    getBoxData(data) {
      const sorted = [...data].sort((a, b) => a - b)
      return [
        sorted[0],
        sorted[Math.floor(sorted.length * 0.25)],
        sorted[Math.floor(sorted.length * 0.5)],
        sorted[Math.floor(sorted.length * 0.75)],
        sorted[sorted.length - 1]
      ]
    },

    // ===== 图表初始化 =====
    initCharts() {
      this.charts.donut = echarts.init(document.getElementById('overview-donut'))
      this.charts.overviewBar = echarts.init(document.getElementById('overview-bar'))
      this.charts.training = echarts.init(document.getElementById('training-trend'))
      this.charts.nodeGraph = echarts.init(document.getElementById('node-graph'))
      this.charts.boxplot = echarts.init(document.getElementById('boxplot-chart'))
      this.charts.scatter = echarts.init(document.getElementById('scatter-chart'))
    },
    resizeAll() {
      Object.values(this.charts).forEach(c => c && c.resize())
    },

    // ===== 图表渲染 =====
    refreshAllCharts() {
      const d = this.currentData
      this.renderDonutChart(d.disturbanceData)
      this.renderBarChart(d.harmonicSampleData)
      this.renderTrainingChart(d.trainingData)
      this.renderBoxplotChart(d.errorDistributionData)
      this.renderScatterChart(d.fitAccuracyData)
    },

    renderDonutChart(data) {
      this.charts.donut.setOption({
        title: {text: '扰动类型占比', left: 'center', textStyle: {color: '#c0d8f5', fontSize: 24}},
        tooltip: {trigger: 'item', formatter: '{b}: {d}%'},
        legend: {
          show: true, orient: 'vertical', right: '5%', top: '25%', bottom: '5%',
          textStyle: {color: '#9ab3d0', fontSize: 20}, itemWidth: 12, itemHeight: 8, itemGap: 20
        },
        series: [{
          type: 'pie', radius: ['40%', '65%'], center: ['40%', '60%'],
          label: {show: true, formatter: '{b}', color: '#e2e8f0', fontSize: 20},
          data: data.map(item => ({name: item.name, value: item.value, itemStyle: {color: item.color}}))
        }]
      })
    },

    renderBarChart(data) {
      this.charts.overviewBar.setOption({
        title: {text: '各阶谐波(3/9/13次)样本数量', left: 'center', textStyle: {color: '#c0d8f5', fontSize: 24}},
        tooltip: {trigger: 'axis', axisPointer: {type: 'shadow'}},
        legend: {show: true, data: data.series.map(s => s.name), textStyle: {color: '#9ab3d0', fontSize: 14}, top: 30},
        grid: {top: 80, left: 50, right: 30, bottom: 10, containLabel: true},
        xAxis: {
          type: 'category',
          data: data.categories,
          axisLabel: {color: '#b9c7db', fontSize: 14, fontWeight: 'bold'}
        },
        yAxis: {
          type: 'value',
          name: '样本数量',
          nameTextStyle: {color: '#9aaec0', fontSize: 12},
          axisLabel: {color: '#b9c7db', fontSize: 12}
        },
        series: data.series.map(s => ({
          name: s.name, type: 'bar', data: s.data,
          itemStyle: {borderRadius: [4, 4, 0, 0], color: s.color},
          label: {show: true, position: 'top', color: '#facc15', fontSize: 12}
        }))
      })
    },

    renderTrainingChart(data) {
      this.charts.training.setOption({
        title: {text: '模型训练收敛趋势', left: 'center', textStyle: {color: '#c0d8f5', fontSize: 24}},
        tooltip: {trigger: 'axis', axisPointer: {type: 'shadow'}},
        legend: {show: true, data: ['RMSE', 'MAE', 'TMD'], textStyle: {color: '#9ab3d0', fontSize: 14}, top: 40},
        grid: {left: '8%', right: '8%', top: '28%', bottom: '8%', containLabel: true},
        xAxis: {
          name: 'Epoch',
          type: 'category',
          data: data.epochs,
          axisLabel: {color: '#b9c7db', fontSize: 14, interval: 0}
        },
        yAxis: {
          name: '误差值',
          axisLabel: {color: '#b9c7db', fontSize: 14},
          splitLine: {lineStyle: {color: '#2a3a5a', width: 0.5}}
        },
        series: [
          {
            name: 'RMSE',
            type: 'line',
            smooth: false,
            data: data.rmse,
            lineStyle: {width: 2, color: '#f97316'},
            symbol: 'circle',
            symbolSize: 6
          },
          {
            name: 'MAE',
            type: 'line',
            smooth: false,
            data: data.mae,
            lineStyle: {width: 2, color: '#3b82f6'},
            symbol: 'diamond',
            symbolSize: 6
          },
          {
            name: 'TMD',
            type: 'line',
            smooth: false,
            data: data.tmd,
            lineStyle: {width: 2, color: '#10b981'},
            symbol: 'triangle',
            symbolSize: 6
          }
        ]
      })
    },

    renderBoxplotChart(data) {
      this.charts.boxplot.setOption({
        tooltip: {
          trigger: 'axis', axisPointer: {type: 'shadow'},
          formatter: (params) => {
            const d = params[0].value
            return `${params[0].axisValue}<br/>最小值: ${d[0].toFixed(3)}<br/>下四分位: ${d[1].toFixed(3)}<br/>中位数: ${d[2].toFixed(3)}<br/>上四分位: ${d[3].toFixed(3)}<br/>最大值: ${d[4].toFixed(3)}`
          }
        },
        legend: {show: true, data: ['整体估计值', '真实值'], textStyle: {color: '#9ab3d0', fontSize: 14}, top: 10},
        grid: {left: '10%', right: '5%', top: '18%', bottom: '8%', containLabel: true},
        xAxis: {type: 'category', data: [''], axisLabel: {color: '#b9c7db', fontSize: 14}},
        yAxis: {
          type: 'value',
          name: '误差值',
          nameTextStyle: {color: '#9aaec0', fontSize: 12},
          axisLabel: {color: '#b9c7db', fontSize: 12}
        },
        series: [
          {
            name: '整体估计值',
            type: 'boxplot',
            data: [this.getBoxData(data.estimated)],
            itemStyle: {color: '#3b82f6', borderColor: '#3b82f6', borderWidth: 2},
            boxWidth: 40
          },
          {
            name: '真实值',
            type: 'boxplot',
            data: [this.getBoxData(data.actual)],
            itemStyle: {color: '#f97316', borderColor: '#f97316', borderWidth: 2},
            boxWidth: 40
          }
        ]
      })
    },

    renderScatterChart(data) {
      this.charts.scatter.setOption({
        tooltip: {
          trigger: 'axis',
          formatter: (params) => params[0] && params[0].value
            ? `真实值: ${params[0].value[0].toFixed(2)}<br/>估计值: ${params[0].value[1].toFixed(2)}` : ''
        },
        legend: {
          show: true,
          data: ['数据点', '理想拟合线 (y=x)'],
          textStyle: {color: '#9ab3d0', fontSize: 14},
          top: 10
        },
        grid: {left: '12%', right: '8%', top: '18%', bottom: '8%', containLabel: true},
        xAxis: {
          type: 'value',
          name: '真实值',
          nameTextStyle: {color: '#9aaec0', fontSize: 14},
          axisLabel: {color: '#b9c7db', fontSize: 12},
          min: 0,
          max: 6.5
        },
        yAxis: {
          type: 'value',
          name: '估计值',
          nameTextStyle: {color: '#9aaec0', fontSize: 14},
          axisLabel: {color: '#b9c7db', fontSize: 12},
          min: 0,
          max: 6.5
        },
        series: [
          {
            name: '数据点', type: 'scatter', data: data.points, symbolSize: 10,
            itemStyle: {color: '#10b981', borderColor: '#ffffff', borderWidth: 1, shadowBlur: 5},
            emphasis: {
              scale: true,
              label: {
                show: true,
                formatter: (p) => `(${p.value[0].toFixed(2)}, ${p.value[1].toFixed(2)})`,
                position: 'top'
              }
            }
          },
          {
            name: '理想拟合线 (y=x)',
            type: 'line',
            data: data.idealLine,
            lineStyle: {color: '#f97316', width: 2, type: 'dashed'},
            symbol: 'none'
          }
        ]
      })
    },

    renderNodeGraph(harmonic) {
      const mockNodes = []
      const mockLinks = []
      const rows = 12, cols = 9
      const startX = 450, startY = 180
      for (let i = 0; i < rows; i++) {
        for (let j = 0; j < cols; j++) {
          const harmonicValue = Math.floor(Math.random() * 150)
          mockNodes.push({
            name: `node_${i}_${j}`,
            value: [startX + i * 50, startY + j * 40, harmonicValue],
            symbolSize: harmonicValue > 120 ? 24 : (harmonicValue > 80 ? 14 : 7),
            itemStyle: {
              shadowBlur: harmonicValue > 100 ? 15 : 0,
              shadowColor: harmonicValue > 100 ? '#f59e0b' : '#38bdf8',
              borderColor: '#fff', borderWidth: harmonicValue > 120 ? 2 : 1
            },
            detail: {id: `10kV_N-0${i}${j}A`, u: (10 + Math.random() * 1.5).toFixed(2)}
          })
          if (i > 0 && Math.random() > 0.3) mockLinks.push({source: `node_${i - 1}_${j}`, target: `node_${i}_${j}`})
          if (j > 0 && Math.random() > 0.4) mockLinks.push({source: `node_${i}_${j - 1}`, target: `node_${i}_${j}`})
        }
      }
      this.charts.nodeGraph.setOption({
        title: {text: '谐波状态时空演化展示', left: 'center', top: 20, textStyle: {color: '#fff', fontSize: 16}},
        tooltip: {
          trigger: 'item',
          backgroundColor: 'rgba(13,25,47,0.95)', borderColor: '#38bdf8',
          formatter: (p) => p.dataType === 'node'
            ? `<div><b>节点 ID:</b> ${p.data.detail.id}<br/><b>电压幅值:</b> ${p.data.detail.u} kV<br/><b>谐波含量:</b> ${p.data.value[2]} %</div>` : ''
        },
        xAxis: {
          type: 'value',
          min: 400,
          max: 1100,
          splitLine: {lineStyle: {color: 'rgba(42,58,90,0.4)'}},
          axisLabel: {color: '#64748b'},
          axisLine: {show: false}
        },
        yAxis: {
          type: 'value',
          min: 150,
          max: 550,
          inverse: true,
          splitLine: {lineStyle: {color: 'rgba(42,58,90,0.4)'}},
          axisLabel: {color: '#64748b'},
          axisLine: {show: false}
        },
        visualMap: {
          min: 0,
          max: 150,
          dimension: 2,
          orient: 'vertical',
          right: 30,
          top: 'center',
          text: ['150', '0'],
          calculable: true,
          inRange: {color: ['#22d3ee', '#3b82f6', '#f59e0b', '#ef4444']}
        },
        series: [{
          type: 'graph', coordinateSystem: 'cartesian2d', layout: 'none',
          nodes: mockNodes, links: mockLinks, roam: true,
          lineStyle: {color: '#5f7f9e', width: 1.5, opacity: 0.5},
          emphasis: {focus: 'adjacency', lineStyle: {width: 4, color: '#fff'}},
          edgeSymbol: ['none', 'none']
        }]
      }, true)
    },

    onHarmonicChange() {
      this.renderNodeGraph(this.selectedHarmonic)
    }
  }
}
</script>

<style scoped>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

.dashboard {
  display: flex;
  flex-direction: column;
  height: 100vh;
  width: 100%;
  padding: 12px 16px 16px 16px;
  gap: 14px;
  background: radial-gradient(circle at 20% 30%, #11161d, #090b0f);
  font-family: 'Segoe UI', 'PingFang SC', Roboto, 'Helvetica Neue', sans-serif;
  color: #e6edf3;
  overflow: hidden;
}

.top-bar {
  height: 8vh;
  min-height: 70px;
  background: rgba(18, 25, 35, 0.65);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  border: 1px solid rgba(72, 187, 255, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  padding: 0 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.4);
}

.logo-area {
  text-align: center;
}

.logo-area h1 {
  font-size: 34px;
  font-weight: 800;
  background: linear-gradient(135deg, #c0e0ff, #3b82f6);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  letter-spacing: 2px;
}

.logo-area p {
  font-size: 18px;
  color: #8ba0bc;
  margin-top: 4px;
}

.datetime-area {
  position: absolute;
  right: 24px;
  bottom: 12px;
  font-size: 24px;
  color: #9ab3d0;
  font-family: monospace;
  background: rgba(0, 0, 0, 0.4);
  padding: 4px 12px;
  border-radius: 20px;
}

.three-columns {
  flex: 1;
  display: flex;
  gap: 10px;
  min-height: 0;
}

.column {
  display: flex;
  flex-direction: column;
  gap: 12px;
  min-height: 0;
  background: rgba(12, 18, 28, 0.5);
  backdrop-filter: blur(4px);
  border-radius: 24px;
  border: 1.5px solid rgba(59, 130, 246, 0.35);
  padding: 14px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.3);
}

.column:first-child {
  flex: 0.6;
}

.column:nth-child(2) {
  flex: 1;
}

.column:last-child {
  flex: 0.6;
}

.column:hover {
  border-color: rgba(59, 130, 246, 0.6);
}

.column-title {
  background: linear-gradient(135deg, #1e2a3e, #0f1725);
  border-radius: 16px;
  padding: 10px 16px;
  text-align: center;
  font-weight: 700;
  font-size: 28px;
  color: #c9e2ff;
  border: 1px solid rgba(59, 130, 246, 0.5);
  margin-bottom: 4px;
}

.card {
  background: rgba(16, 22, 32, 0.7);
  backdrop-filter: blur(4px);
  border-radius: 18px;
  border: 1px solid rgba(56, 128, 255, 0.2);
  padding: 10px 12px;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.card-header {
  font-size: 24px;
  font-weight: 600;
  color: #c9e2ff;
  margin-bottom: 8px;
  border-left: 3px solid #3b82f6;
  padding-left: 10px;
}

.chart-container {
  flex: 1;
  width: 100%;
  min-height: 0;
}

.filter-area {
  display: flex;
  flex-direction: column;
  gap: 15px;
  padding: 10px;
  background: rgba(0, 0, 0, 0.3);
  border-radius: 16px;
}

.filter-row {
  display: flex;
  align-items: center;
  gap: 15px;
  flex-wrap: wrap;
}

.filter-label {
  font-size: 18px;
  color: #c9e2ff;
  font-weight: 500;
}

.harmonic-select {
  background: #1f2a3e;
  border: 1px solid #3b82f6;
  border-radius: 12px;
  padding: 8px 16px;
  font-size: 18px;
  color: #e2e8f0;
  cursor: pointer;
  outline: none;
  transition: all 0.3s ease;
}

.harmonic-select:hover {
  background: #2a3a5a;
  border-color: #f97316;
}

.info-badge {
  background: rgba(59, 130, 246, 0.2);
  border-radius: 12px;
  padding: 8px 12px;
  font-size: 14px;
  color: #9ab3d0;
}

.overview-chart-top {
  flex: 1;
  min-height: 0;
}

.overview-chart-bottom {
  flex: 1;
  min-height: 0;
  margin-top: 8px;
}

.divider {
  height: 1px;
  background: rgba(59, 130, 246, 0.2);
  margin: 8px 0;
}
</style>
