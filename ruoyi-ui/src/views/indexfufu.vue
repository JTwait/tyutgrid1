<template>
  <div class="dashboard">
    <!-- 顶部统计卡片 - 专注于风光数据 -->
    <div class="stats-row">
      <div class="stat-card">
        <div class="stat-icon" style="background-color: #ff6b6b;">
          <i class="el-icon-sunny"></i>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ formatNumber(solarPower) }} MW</div>
          <div class="stat-label">光伏实时功率</div>
          <div class="stat-trend" :class="solarTrend >= 0 ? 'up' : 'down'">
            {{ solarTrend >= 0 ? '+' : '' }}{{ solarTrend.toFixed(1) }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background-color: #4ecdc4;">
          <i class="el-icon-wind-power"></i>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ formatNumber(windPower) }} MW</div>
          <div class="stat-label">风电实时功率</div>
          <div class="stat-trend" :class="windTrend >= 0 ? 'up' : 'down'">
            {{ windTrend >= 0 ? '+' : '' }}{{ windTrend.toFixed(1) }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background-color: #45b7d1;">
          <i class="el-icon-data-line"></i>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ formatNumber(totalPower) }} MW</div>
          <div class="stat-label">风光总功率</div>
          <div class="stat-trend" :class="totalTrend >= 0 ? 'up' : 'down'">
            {{ totalTrend >= 0 ? '+' : '' }}{{ totalTrend.toFixed(1) }}%
          </div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background-color: #96ceb4;">
          <i class="el-icon-pie-chart"></i>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ utilizationRate }}%</div>
          <div class="stat-label">风光消纳率</div>
          <div class="stat-trend" :class="utilizationTrend >= 0 ? 'up' : 'down'">
            {{ utilizationTrend >= 0 ? '+' : '' }}{{ utilizationTrend.toFixed(1) }}%
          </div>
        </div>
      </div>
    </div>

    <!-- 主要图表区域 -->
    <div class="chart-row">
      <!-- 左侧：风光出力对比 -->
      <div class="chart-container">
        <div class="chart-header">
          <h3>风光出力对比曲线</h3>
          <div class="chart-controls">
            <el-radio-group v-model="chartRange" size="small" @change="handleChartRangeChange">
              <el-radio-button label="今日"></el-radio-button>
              <el-radio-button label="昨日"></el-radio-button>
              <el-radio-button label="本周"></el-radio-button>
            </el-radio-group>
            <el-date-picker
              v-model="selectedDate"
              type="date"
              size="small"
              placeholder="选择日期"
              style="width: 140px; margin-left: 10px;"
            ></el-date-picker>
          </div>
        </div>
        <div class="chart-wrapper">
          <div ref="powerChart" style="width: 100%; height: 320px;"></div>
        </div>
      </div>

      <!-- 右侧：风光功率构成 -->
      <div class="chart-container">
        <div class="chart-header">
          <h3>风光功率构成</h3>
          <div class="chart-controls">
            <el-select v-model="dataType" size="small" style="width: 120px;">
              <el-option label="实时数据" value="realtime"></el-option>
              <el-option label="预测数据" value="prediction"></el-option>
              <el-option label="历史数据" value="history"></el-option>
            </el-select>
          </div>
        </div>
        <div class="chart-wrapper">
          <div ref="compositionChart" style="width: 100%; height: 320px;"></div>
        </div>
      </div>
    </div>

    <!-- 第二行：气象数据与效能分析 -->
    <div class="chart-row">
      <!-- 左侧：气象特征趋势 -->
      <div class="chart-container">
        <div class="chart-header">
          <h3>气象特征趋势</h3>
          <div class="chart-controls">
            <el-select v-model="weatherType" size="small" style="width: 120px;">
              <el-option label="温度/湿度" value="temp_humidity"></el-option>
              <el-option label="风速/风向" value="wind"></el-option>
              <el-option label="光照/气压" value="light_pressure"></el-option>
            </el-select>
          </div>
        </div>
        <div class="chart-wrapper">
          <div ref="weatherChart" style="width: 100%; height: 320px;"></div>
        </div>
      </div>

      <!-- 右侧：风光效能分析 -->
      <div class="chart-container">
        <div class="chart-header">
          <h3>风光效能分析</h3>
          <div class="chart-controls">
            <el-button type="text" size="small" @click="refreshEfficiencyData">刷新</el-button>
          </div>
        </div>
        <div class="chart-wrapper">
          <div ref="efficiencyChart" style="width: 100%; height: 320px;"></div>
        </div>
      </div>
    </div>

    <!-- 数据对比和运行状态 -->
    <div class="data-row">
      <!-- 左侧：预测与实际对比 -->
      <div class="data-card">
        <div class="data-header">
          <h4>预测与实际对比（风光总功率）</h4>
          <el-button type="text" size="small" @click="showComparisonDetail">查看详情</el-button>
        </div>
        <div class="comparison-table">
          <div class="comparison-row header">
            <div class="comparison-cell">时间</div>
            <div class="comparison-cell">预测值(MW)</div>
            <div class="comparison-cell">实际值(MW)</div>
            <div class="comparison-cell">误差(%)</div>
            <div class="comparison-cell">状态</div>
          </div>
          <div
            v-for="(item, index) in comparisonData"
            :key="index"
            class="comparison-row"
          >
            <div class="comparison-cell">{{ item.time }}</div>
            <div class="comparison-cell">{{ item.predicted }}</div>
            <div class="comparison-cell">{{ item.actual }}</div>
            <div class="comparison-cell" :class="getErrorClass(item.error)">
              {{ item.error }}
            </div>
            <div class="comparison-cell">
              <span :class="getStatusClass(item.status)">{{ item.status }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧：运行指标 -->
      <div class="data-card">
        <div class="data-header">
          <h4>风光运行指标</h4>
          <el-button type="text" size="small">指标报告</el-button>
        </div>
        <div class="indicators-container">
          <div class="indicator-grid">
            <div v-for="(indicator, index) in indicators" :key="index" class="indicator-item">
              <div class="indicator-name">{{ indicator.name }}</div>
              <div class="indicator-value">{{ indicator.value }}</div>
              <div class="indicator-trend" :class="indicator.trend >= 0 ? 'up' : 'down'">
                {{ indicator.trend >= 0 ? '+' : '' }}{{ indicator.trend }}%
              </div>
              <el-progress
                :percentage="indicator.percentage"
                :status="indicator.status"
                :show-text="false"
                style="margin-top: 8px;"
              />
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 系统状态和告警 -->
    <div class="status-row">
      <!-- 左侧：风光电站状态 -->
      <div class="status-card">
        <div class="status-header">
          <h4>风光电站运行状态</h4>
          <el-tag type="success" size="small">运行正常</el-tag>
        </div>
        <div class="status-items">
          <div class="status-item">
            <div class="status-label">光伏电站</div>
            <div class="status-value">
              <i class="el-icon-success" style="color: #67C23A;"></i>
              <span>5座正常</span>
            </div>
          </div>
          <div class="status-item">
            <div class="status-label">风电场</div>
            <div class="status-value">
              <i class="el-icon-success" style="color: #67C23A;"></i>
              <span>3座正常</span>
            </div>
          </div>
          <div class="status-item">
            <div class="status-label">数据采集</div>
            <div class="status-value">3分钟前更新</div>
          </div>
          <div class="status-item">
            <div class="status-label">预测准确率</div>
            <div class="status-value">{{ predictionAccuracy }}%</div>
          </div>
        </div>
      </div>

      <!-- 右侧：实时告警 -->
      <div class="alerts-card">
        <div class="alerts-header">
          <h4>风光系统告警</h4>
          <span class="alerts-count">{{ alerts.length }}</span>
        </div>
        <div class="alerts-list">
          <div v-for="(alert, index) in alerts" :key="index" class="alert-item">
            <div class="alert-icon" :class="`level-${alert.level}`">
              <i class="el-icon-warning"></i>
            </div>
            <div class="alert-content">
              <div class="alert-title">{{ alert.title }}</div>
              <div class="alert-time">{{ alert.time }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts';

export default {
  name: 'DashboardIndex',
  data() {
    return {
      // 实时数据
      solarPower: 325.4,
      windPower: 187.2,
      solarTrend: 2.3,
      windTrend: -1.5,
      totalTrend: 0.8,
      utilizationRate: 92.5,
      utilizationTrend: 1.2,
      predictionAccuracy: 94.2,

      // 选择器
      chartRange: '今日',
      selectedDate: new Date(),
      dataType: 'realtime',
      weatherType: 'temp_humidity',

      // 对比数据
      comparisonData: [
        { time: '08:00', predicted: '512.5', actual: '525.3', error: '2.5%', status: '正常' },
        { time: '10:00', predicted: '435.2', actual: '420.7', error: '3.4%', status: '警告' },
        { time: '12:00', predicted: '845.8', actual: '836.2', error: '1.1%', status: '正常' },
        { time: '14:00', predicted: '732.1', actual: '720.3', error: '1.6%', status: '正常' },
        { time: '16:00', predicted: '587.4', actual: '580.9', error: '1.1%', status: '正常' },
      ],

      // 运行指标
      indicators: [
        { name: '风电容量系数', value: '28.3%', trend: 0.8, percentage: 28.3, status: 'success' },
        { name: '光伏容量系数', value: '35.2%', trend: 1.2, percentage: 35.2, status: 'success' },
        { name: '设备可用率', value: '98.7%', trend: 0.3, percentage: 98.7, status: 'success' },
        { name: '风电预测准确率', value: '88.5%', trend: 0.5, percentage: 88.5, status: 'warning' },
        { name: '光伏预测准确率', value: '94.2%', trend: 1.2, percentage: 94.2, status: 'success' },
        { name: '风光互补率', value: '82.3%', trend: 2.1, percentage: 82.3, status: 'success' },
      ],

      // 告警数据
      alerts: [
        { title: '光伏电站功率波动异常', time: '10:25', level: 2 },
        { title: '风电场数据采集延迟', time: '09:45', level: 1 },
        { title: '气象站数据异常', time: '09:15', level: 1 },
        { title: '预测模型更新完成', time: '08:30', level: 3 },
      ],

      // 图表实例
      powerChart: null,
      compositionChart: null,
      weatherChart: null,
      efficiencyChart: null,

      // 图表颜色常量
      chartColors: {
        wind: '#4ecdc4',      // 风电颜色
        solar: '#ff6b6b',     // 光伏颜色
        total: '#45b7d1',     // 总功率颜色
        temp: '#ff6b6b',      // 温度颜色
        humidity: '#45b7d1',  // 湿度颜色
        windSpeed: '#4ecdc4', // 风速颜色
        light: '#ffb300',     // 光照颜色
      },

      // 定时器
      updateTimer: null,
    };
  },

  computed: {
    totalPower() {
      return this.solarPower + this.windPower;
    }
  },

  mounted() {
    this.initCharts();
    this.startRealTimeUpdates();
    window.addEventListener('resize', this.handleResize);
  },

  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize);
    this.stopRealTimeUpdates();
    if (this.powerChart) this.powerChart.dispose();
    if (this.compositionChart) this.compositionChart.dispose();
    if (this.weatherChart) this.weatherChart.dispose();
    if (this.efficiencyChart) this.efficiencyChart.dispose();
  },

  methods: {
    initCharts() {
      this.initPowerChart();
      this.initCompositionChart();
      this.initWeatherChart();
      this.initEfficiencyChart();
    },

    // 风光出力对比图表
    initPowerChart() {
      this.powerChart = echarts.init(this.$refs.powerChart);
      const hours = ['00:00', '04:00', '08:00', '12:00', '16:00', '20:00', '24:00'];

      const option = {
        tooltip: {
          trigger: 'axis',
          formatter: function(params) {
            let result = params[0].axisValue + '<br/>';
            params.forEach(param => {
              result += `${param.seriesName}: ${param.value} MW<br/>`;
            });
            return result;
          },
        },
        legend: {
          data: ['风电功率', '光伏功率', '总功率'],
          top: 10,
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: '20%',
          containLabel: true,
        },
        xAxis: {
          type: 'category',
          data: hours,
          axisLine: {
            lineStyle: {
              color: '#ddd',
            },
          },
        },
        yAxis: {
          type: 'value',
          name: '功率(MW)',
          axisLine: {
            lineStyle: {
              color: '#ddd',
            },
          },
          splitLine: {
            lineStyle: {
              color: '#f0f0f0',
            },
          },
        },
        series: [
          {
            name: '风电功率',
            type: 'line',
            data: [120, 150, 180, 160, 140, 100, 110],
            smooth: true,
            lineStyle: {
              color: this.chartColors.wind,
              width: 3,
            },
            itemStyle: {
              color: this.chartColors.wind,
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(78, 205, 196, 0.3)' },
                { offset: 1, color: 'rgba(78, 205, 196, 0.1)' },
              ]),
            },
          },
          {
            name: '光伏功率',
            type: 'line',
            data: [0, 50, 180, 320, 280, 120, 0],
            smooth: true,
            lineStyle: {
              color: this.chartColors.solar,
              width: 3,
            },
            itemStyle: {
              color: this.chartColors.solar,
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(255, 107, 107, 0.3)' },
                { offset: 1, color: 'rgba(255, 107, 107, 0.1)' },
              ]),
            },
          },
          {
            name: '总功率',
            type: 'line',
            data: [120, 200, 360, 480, 420, 220, 110],
            smooth: true,
            lineStyle: {
              color: this.chartColors.total,
              width: 3,
              type: 'dashed',
            },
            itemStyle: {
              color: this.chartColors.total,
            },
          },
        ],
      };
      this.powerChart.setOption(option);
    },

    // 功率构成图表 - 固定颜色
    initCompositionChart() {
      this.compositionChart = echarts.init(this.$refs.compositionChart);
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{a} <br/>{b}: {c} MW ({d}%)',
        },
        legend: {
          orient: 'vertical',
          left: 'left',
          top: 'center',
          data: ['风电', '光伏'],
        },
        series: [
          {
            name: '功率构成',
            type: 'pie',
            radius: ['40%', '70%'],
            center: ['60%', '50%'],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: '#fff',
              borderWidth: 2,
            },
            label: {
              show: false,
              position: 'center',
            },
            emphasis: {
              label: {
                show: true,
                fontSize: 18,
                fontWeight: 'bold',
              },
            },
            labelLine: {
              show: false,
            },
            // 使用固定的颜色数组
            color: [this.chartColors.wind, this.chartColors.solar],
            data: [
              { value: this.windPower, name: '风电' },
              { value: this.solarPower, name: '光伏' },
            ],
          },
        ],
      };
      this.compositionChart.setOption(option);
    },

    // 气象特征图表
    initWeatherChart() {
      this.weatherChart = echarts.init(this.$refs.weatherChart);
      const times = ['00:00', '04:00', '08:00', '12:00', '16:00', '20:00', '24:00'];

      const option = {
        tooltip: {
          trigger: 'axis',
        },
        legend: {
          data: ['温度', '湿度', '风速', '光照强度'],
          top: 10,
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: '20%',
          containLabel: true,
        },
        xAxis: {
          type: 'category',
          data: times,
          axisLine: {
            lineStyle: {
              color: '#ddd',
            },
          },
        },
        yAxis: [
          {
            type: 'value',
            name: '温度(℃)/风速(m/s)',
            position: 'left',
          },
          {
            type: 'value',
            name: '湿度(%)/光照强度',
            position: 'right',
          },
        ],
        series: [
          {
            name: '温度',
            type: 'line',
            data: [15, 16, 22, 28, 24, 18, 16],
            smooth: true,
            lineStyle: {
              color: this.chartColors.temp,
            },
            itemStyle: {
              color: this.chartColors.temp,
            },
          },
          {
            name: '风速',
            type: 'line',
            data: [3.2, 4.5, 2.8, 3.5, 4.2, 3.8, 3.0],
            smooth: true,
            lineStyle: {
              color: this.chartColors.windSpeed,
            },
            itemStyle: {
              color: this.chartColors.windSpeed,
            },
          },
          {
            name: '湿度',
            type: 'line',
            yAxisIndex: 1,
            data: [65, 60, 55, 45, 50, 65, 70],
            smooth: true,
            lineStyle: {
              color: this.chartColors.humidity,
            },
            itemStyle: {
              color: this.chartColors.humidity,
            },
          },
          {
            name: '光照强度',
            type: 'line',
            yAxisIndex: 1,
            data: [0, 200, 600, 900, 600, 200, 0],
            smooth: true,
            lineStyle: {
              color: this.chartColors.light,
            },
            itemStyle: {
              color: this.chartColors.light,
            },
          },
        ],
      };
      this.weatherChart.setOption(option);
    },

    // 效能分析图表
    initEfficiencyChart() {
      this.efficiencyChart = echarts.init(this.$refs.efficiencyChart);
      const option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow',
          },
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: '10%',
          containLabel: true,
        },
        xAxis: {
          type: 'category',
          data: ['风电容量', '光伏容量', '总容量'],
          axisLine: {
            lineStyle: {
              color: '#ddd',
            },
          },
        },
        yAxis: {
          type: 'value',
          name: 'MW',
          axisLine: {
            lineStyle: {
              color: '#ddd',
            },
          },
          splitLine: {
            lineStyle: {
              color: '#f0f0f0',
            },
          },
        },
        series: [
          {
            name: '装机容量',
            type: 'bar',
            data: [
              { value: 2000, itemStyle: { color: this.chartColors.wind } },
              { value: 1500, itemStyle: { color: this.chartColors.solar } },
              { value: 3500, itemStyle: { color: this.chartColors.total } },
            ],
            barWidth: '40%',
          },
          {
            name: '实时功率',
            type: 'bar',
            data: [
              { value: 187.2, itemStyle: { color: this.chartColors.wind, opacity: 0.8 } },
              { value: 325.4, itemStyle: { color: this.chartColors.solar, opacity: 0.8 } },
              { value: 512.6, itemStyle: { color: this.chartColors.total, opacity: 0.8 } },
            ],
            barWidth: '40%',
          },
        ],
      };
      this.efficiencyChart.setOption(option);
    },

    handleResize() {
      if (this.powerChart) this.powerChart.resize();
      if (this.compositionChart) this.compositionChart.resize();
      if (this.weatherChart) this.weatherChart.resize();
      if (this.efficiencyChart) this.efficiencyChart.resize();
    },

    getErrorClass(error) {
      const errorValue = parseFloat(error);
      if (errorValue > 3) return 'error-high';
      if (errorValue > 2) return 'error-medium';
      return 'error-low';
    },

    getStatusClass(status) {
      return `status-${status === '正常' ? 'success' : 'warning'}`;
    },

    formatNumber(num) {
      return num.toFixed(1);
    },

    handleChartRangeChange(range) {
      console.log('切换时间范围:', range);
      // 这里可以调用API获取对应时间范围的数据
    },

    refreshEfficiencyData() {
      console.log('刷新效能数据');
      // 模拟数据刷新
      this.indicators.forEach(indicator => {
        indicator.trend = (Math.random() - 0.5) * 2;
        indicator.value = (parseFloat(indicator.value) + (Math.random() - 0.5) * 0.5).toFixed(1) + '%';
      });
    },

    showComparisonDetail() {
      console.log('查看详细对比数据');
    },

    // 模拟实时数据更新
    startRealTimeUpdates() {
      this.updateTimer = setInterval(() => {
        // 微调实时功率值
        this.solarPower = Math.max(0, this.solarPower + (Math.random() - 0.5) * 5);
        this.windPower = Math.max(0, this.windPower + (Math.random() - 0.5) * 3);

        // 更新功率构成图表 - 保持颜色不变
        if (this.compositionChart) {
          this.compositionChart.setOption({
            series: [{
              data: [
                { value: this.windPower, name: '风电' },
                { value: this.solarPower, name: '光伏' }
              ]
            }]
          });
        }

        // 更新效能图表
        if (this.efficiencyChart) {
          this.efficiencyChart.setOption({
            series: [{
              data: [
                { value: this.windPower, itemStyle: { color: this.chartColors.wind, opacity: 0.8 } },
                { value: this.solarPower, itemStyle: { color: this.chartColors.solar, opacity: 0.8 } },
                { value: this.windPower + this.solarPower, itemStyle: { color: this.chartColors.total, opacity: 0.8 } }
              ]
            }]
          });
        }
      }, 5000);
    },

    stopRealTimeUpdates() {
      if (this.updateTimer) {
        clearInterval(this.updateTimer);
      }
    },
  },
};
</script>

<style scoped>
.dashboard {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: calc(100vh - 40px);
}

/* 统计卡片样式 */
.stats-row {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  display: flex;
  align-items: center;
  transition: transform 0.3s;
}

.stat-card:hover {
  transform: translateY(-2px);
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.stat-icon i {
  font-size: 24px;
  color: white;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 4px;
}

.stat-trend {
  font-size: 12px;
  font-weight: 500;
}

.stat-trend.up {
  color: #67c23a;
}

.stat-trend.down {
  color: #f56c6c;
}

/* 图表区域样式 */
.chart-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
  margin-bottom: 20px;
}

.chart-container {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.chart-header h3 {
  margin: 0;
  font-size: 16px;
  color: #303133;
}

.chart-wrapper {
  width: 100%;
}

/* 数据对比表格样式 */
.data-row {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 20px;
  margin-bottom: 20px;
}

.data-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.data-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.data-header h4 {
  margin: 0;
  font-size: 15px;
  color: #303133;
}

.comparison-table {
  border-radius: 4px;
  overflow: hidden;
}

.comparison-row {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr 1fr 1fr;
  align-items: center;
  padding: 12px 15px;
  border-bottom: 1px solid #ebeef5;
}

.comparison-row.header {
  background-color: #fafafa;
  font-weight: 600;
  color: #303133;
}

.comparison-cell {
  text-align: center;
  font-size: 14px;
}

.error-high {
  color: #f56c6c;
  font-weight: 500;
}

.error-medium {
  color: #e6a23c;
  font-weight: 500;
}

.error-low {
  color: #67c23a;
  font-weight: 500;
}

.status-success {
  color: #67c23a;
  font-weight: 500;
}

.status-warning {
  color: #e6a23c;
  font-weight: 500;
}

/* 运行指标样式 */
.indicators-container {
  margin-top: 10px;
}

.indicator-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 15px;
}

.indicator-item {
  padding: 12px;
  background-color: #fafafa;
  border-radius: 6px;
}

.indicator-name {
  font-size: 12px;
  color: #909399;
  margin-bottom: 6px;
}

.indicator-value {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.indicator-trend {
  font-size: 11px;
  font-weight: 500;
}

.indicator-trend.up {
  color: #67c23a;
}

.indicator-trend.down {
  color: #f56c6c;
}

/* 状态和告警区域 */
.status-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.status-card, .alerts-card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.status-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.status-header h4 {
  margin: 0;
  font-size: 15px;
  color: #303133;
}

.status-items {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.status-item {
  text-align: center;
}

.status-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 6px;
}

.status-value {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  color: #303133;
}

.status-value i {
  margin-right: 5px;
}

/* 告警列表样式 */
.alerts-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.alerts-header h4 {
  margin: 0;
  font-size: 15px;
  color: #303133;
}

.alerts-count {
  background-color: #f56c6c;
  color: white;
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 10px;
}

.alerts-list {
  max-height: 300px;
  overflow-y: auto;
}

.alert-item {
  display: flex;
  align-items: center;
  padding: 10px 0;
  border-bottom: 1px solid #ebeef5;
}

.alert-item:last-child {
  border-bottom: none;
}

.alert-icon {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 10px;
}

.alert-icon.level-1 {
  background-color: rgba(230, 162, 60, 0.1);
  color: #e6a23c;
}

.alert-icon.level-2 {
  background-color: rgba(245, 108, 108, 0.1);
  color: #f56c6c;
}

.alert-icon.level-3 {
  background-color: rgba(103, 194, 58, 0.1);
  color: #67c23a;
}

.alert-title {
  font-size: 14px;
  color: #303133;
  margin-bottom: 2px;
}

.alert-time {
  font-size: 12px;
  color: #909399;
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .chart-row,
  .data-row,
  .status-row {
    grid-template-columns: 1fr;
  }

  .indicator-grid {
    grid-template-columns: repeat(3, 1fr);
  }
}

@media (max-width: 768px) {
  .stats-row {
    grid-template-columns: repeat(2, 1fr);
  }

  .indicator-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .status-items {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 480px) {
  .stats-row {
    grid-template-columns: 1fr;
  }

  .indicator-grid {
    grid-template-columns: 1fr;
  }

  .status-items {
    grid-template-columns: 1fr;
  }

  .comparison-row {
    grid-template-columns: 1fr 1fr;
    gap: 5px;
  }

  .comparison-cell {
    font-size: 12px;
  }
}
</style>
