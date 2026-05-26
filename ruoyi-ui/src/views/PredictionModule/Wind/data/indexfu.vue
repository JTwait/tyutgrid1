<template>
  <div class="wind-data-monitor">
    <!-- 页面标题和控制面板 -->
    <div class="monitor-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-wind-power"></i>
          <h1>风力发电数据监控平台</h1>
          <span class="status-badge">
            <i class="el-icon-success"></i>
            实时运行中
          </span>
        </div>
        <div class="header-controls">
          <div class="refresh-control">
            <el-button
              type="primary"
              icon="el-icon-refresh"
              @click="refreshData"
              :loading="refreshing"
              size="medium"
            >
              刷新数据
            </el-button>
            <div class="last-update">
              <i class="el-icon-time"></i>
              最后更新: {{ lastUpdateTime }}
            </div>
          </div>
          <div class="time-range">
            <el-select
              v-model="timeRange"
              placeholder="时间范围"
              size="medium"
              @change="handleTimeRangeChange"
            >
              <el-option label="最近24小时" value="24h"></el-option>
              <el-option label="最近48小时" value="48h"></el-option>
              <el-option label="最近7天" value="7d"></el-option>
              <el-option label="最近30天" value="30d"></el-option>
            </el-select>
          </div>
        </div>
      </div>
    </div>

    <!-- 关键指标卡片 -->
    <div class="key-metrics">
      <div class="metric-card" style="border-left: 4px solid #409EFF;">
        <div class="metric-icon" style="background-color: rgba(64, 158, 255, 0.1);">
          <i class="el-icon-lightning" style="color: #409EFF;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.power.current }} MW</div>
          <div class="metric-label">实时功率</div>
          <div class="metric-trend">
            <span :class="metrics.power.trendClass">
              <i :class="metrics.power.trendIcon"></i>
              {{ metrics.power.trend }}
            </span>
          </div>
        </div>
      </div>

      <div class="metric-card" style="border-left: 4px solid #67C23A;">
        <div class="metric-icon" style="background-color: rgba(103, 194, 58, 0.1);">
          <i class="el-icon-sunny" style="color: #67C23A;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.windSpeed.avg }} m/s</div>
          <div class="metric-label">平均风速</div>
          <div class="metric-trend">
            <span :class="metrics.windSpeed.trendClass">
              <i :class="metrics.windSpeed.trendIcon"></i>
              10米: {{ metrics.windSpeed.ws10 }} m/s
            </span>
          </div>
        </div>
      </div>

      <div class="metric-card" style="border-left: 4px solid #E6A23C;">
        <div class="metric-icon" style="background-color: rgba(230, 162, 60, 0.1);">
          <i class="el-icon-position" style="color: #E6A23C;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.direction.avg }}°</div>
          <div class="metric-label">主导风向</div>
          <div class="metric-desc">{{ metrics.direction.desc }}</div>
        </div>
      </div>

      <div class="metric-card" style="border-left: 4px solid #909399;">
        <div class="metric-icon" style="background-color: rgba(144, 147, 153, 0.1);">
          <i class="el-icon-cloudy" style="color: #909399;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.weather.temp }}°C</div>
          <div class="metric-label">环境温度</div>
          <div class="metric-desc">湿度: {{ metrics.weather.humidity }}%</div>
        </div>
      </div>
    </div>

    <!-- 主数据监控区 -->
    <div class="monitor-content">
      <!-- 左侧控制面板 -->
      <div class="control-sidebar">
        <div class="sidebar-section">
          <div class="section-header">
            <h3><i class="el-icon-s-operation"></i> 数据系列控制</h3>
          </div>
          <div class="series-controls">
            <div class="series-group">
              <div class="group-title">功率数据</div>
              <el-switch
                v-model="seriesVisibility.power"
                active-text="功率"
                @change="updateChartSeries"
              ></el-switch>
            </div>

            <div class="series-group">
              <div class="group-title">风速数据</div>
              <el-checkbox-group v-model="selectedWindSpeeds" @change="updateChartSeries">
                <el-checkbox label="WS10">10米风速</el-checkbox>
                <el-checkbox label="WS30">30米风速</el-checkbox>
                <el-checkbox label="WS50">50米风速</el-checkbox>
                <el-checkbox label="WS70">70米风速</el-checkbox>
              </el-checkbox-group>
            </div>

            <div class="series-group">
              <div class="group-title">风向数据</div>
              <el-checkbox-group v-model="selectedDirections" @change="updateChartSeries">
                <el-checkbox label="DIR10">10米风向</el-checkbox>
                <el-checkbox label="DIR30">30米风向</el-checkbox>
                <el-checkbox label="DIR50">50米风向</el-checkbox>
                <el-checkbox label="DIR70">70米风向</el-checkbox>
              </el-checkbox-group>
            </div>

            <div class="series-group">
              <div class="group-title">气象数据</div>
              <el-checkbox-group v-model="selectedWeather" @change="updateChartSeries">
                <el-checkbox label="TEMP">温度</el-checkbox>
                <el-checkbox label="PRESSURE">气压</el-checkbox>
                <el-checkbox label="RH">相对湿度</el-checkbox>
              </el-checkbox-group>
            </div>
          </div>

          <div class="sidebar-section">
            <div class="section-header">
              <h3><i class="el-icon-s-tools"></i> 图表设置</h3>
            </div>
            <div class="chart-settings">
              <div class="setting-item">
                <span class="setting-label">平滑曲线</span>
                <el-switch v-model="chartSettings.smooth" @change="updateChartStyle"></el-switch>
              </div>
              <div class="setting-item">
                <span class="setting-label">显示数据点</span>
                <el-switch v-model="chartSettings.showSymbol" @change="updateChartStyle"></el-switch>
              </div>
              <div class="setting-item">
                <span class="setting-label">数据缩放</span>
                <el-switch v-model="chartSettings.dataZoom" @change="updateChartStyle"></el-switch>
              </div>
            </div>
          </div>

          <div class="sidebar-section">
            <div class="section-header">
              <h3><i class="el-icon-download"></i> 数据操作</h3>
            </div>
            <div class="data-actions">
              <el-button
                type="primary"
                icon="el-icon-download"
                @click="exportData"
                size="small"
                style="width: 100%; margin-bottom: 10px;"
              >
                导出数据
              </el-button>
              <el-button
                type="success"
                icon="el-icon-picture"
                @click="exportChart"
                size="small"
                style="width: 100%;"
              >
                导出图表
              </el-button>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧图表区 -->
      <div class="chart-container">
        <div class="chart-tabs">
          <el-tabs v-model="activeChartTab" type="card" @tab-click="handleTabClick">
            <el-tab-pane label="综合视图" name="combined">
              <div ref="combinedChart" class="chart-wrapper"></div>
            </el-tab-pane>
            <el-tab-pane label="功率分析" name="power">
              <div ref="powerChart" class="chart-wrapper"></div>
            </el-tab-pane>
            <el-tab-pane label="风速分析" name="wind">
              <div ref="windChart" class="chart-wrapper"></div>
            </el-tab-pane>
            <el-tab-pane label="气象分析" name="weather">
              <div ref="weatherChart" class="chart-wrapper"></div>
            </el-tab-pane>
          </el-tabs>
        </div>

        <!-- 数据统计 -->
        <div class="data-statistics">
          <div class="statistics-header">
            <h3><i class="el-icon-s-data"></i> 数据统计</h3>
          </div>
          <div class="statistics-grid">
            <div class="stat-item">
              <div class="stat-label">数据点数</div>
              <div class="stat-value">{{ statistics.dataPoints }}</div>
            </div>
            <div class="stat-item">
              <div class="stat-label">功率最大值</div>
              <div class="stat-value">{{ statistics.powerMax.toFixed(2) }} MW</div>
            </div>
            <div class="stat-item">
              <div class="stat-label">功率平均值</div>
              <div class="stat-value">{{ statistics.powerAvg.toFixed(2) }} MW</div>
            </div>
            <div class="stat-item">
              <div class="stat-label">数据时段</div>
              <div class="stat-value">{{ statistics.timeRange }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 详情面板 -->
    <div class="detail-panel">
      <div class="panel-header">
        <h3><i class="el-icon-s-order"></i> 详细数据</h3>
        <el-button
          type="text"
          @click="toggleDataTable"
          size="small"
        >
          {{ showDataTable ? '隐藏表格' : '显示表格' }}
        </el-button>
      </div>

      <div v-if="showDataTable" class="data-table-container">
        <el-table
          :data="tableData"
          border
          stripe
          height="300"
          style="width: 100%"
        >
          <el-table-column
            prop="time"
            label="时间"
            width="150"
            sortable
          ></el-table-column>
          <el-table-column
            prop="power"
            label="功率(MW)"
            width="120"
            sortable
          ></el-table-column>
          <el-table-column
            prop="ws10"
            label="10米风速"
            width="120"
          ></el-table-column>
          <el-table-column
            prop="ws50"
            label="50米风速"
            width="120"
          ></el-table-column>
          <el-table-column
            prop="dir10"
            label="10米风向"
            width="120"
          >
            <template slot-scope="scope">
              {{ scope.row.dir10 }}°
            </template>
          </el-table-column>
          <el-table-column
            prop="temp"
            label="温度(°C)"
            width="120"
          ></el-table-column>
          <el-table-column
            prop="pressure"
            label="气压(hPa)"
            width="120"
          ></el-table-column>
          <el-table-column
            prop="rh"
            label="湿度(%)"
            width="120"
          ></el-table-column>
        </el-table>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfWind } from "@/api/wind";

export default {
  name: 'WindDataMonitor',
  data() {
    return {
      refreshing: false,
      lastUpdateTime: '--:--',
      timeRange: '24h',

      // 图表实例
      combinedChartInstance: null,
      powerChartInstance: null,
      windChartInstance: null,
      weatherChartInstance: null,

      // 数据存储
      windData: [],
      chartData: {
        time: [],
        power: [],
        ws10: [], ws30: [], ws50: [], ws70: [],
        dir10: [], dir30: [], dir50: [], dir70: [],
        temp: [], pressure: [], rh: []
      },

      // 系列可见性控制
      seriesVisibility: {
        power: true,
        ws10: true, ws30: false, ws50: true, ws70: false,
        dir10: false, dir30: false, dir50: false, dir70: false,
        temp: true, pressure: false, rh: true
      },

      selectedWindSpeeds: ['WS10', 'WS50'],
      selectedDirections: [],
      selectedWeather: ['TEMP', 'RH'],

      // 图表设置
      chartSettings: {
        smooth: true,
        showSymbol: false,
        dataZoom: true
      },

      // 活动图表标签
      activeChartTab: 'combined',

      // 关键指标
      metrics: {
        power: {
          current: 0,
          trend: '0%',
          trendIcon: 'el-icon-right',
          trendClass: 'trend-neutral'
        },
        windSpeed: {
          avg: 0,
          ws10: 0,
          trend: '',
          trendIcon: 'el-icon-top',
          trendClass: 'trend-up'
        },
        direction: {
          avg: 0,
          desc: '--'
        },
        weather: {
          temp: 0,
          humidity: 0
        }
      },

      // 统计信息
      statistics: {
        dataPoints: 0,
        powerMax: 0,
        powerAvg: 0,
        timeRange: '--'
      },

      // 表格数据
      showDataTable: false,
      tableData: []
    };
  },

  mounted() {
    this.initCharts();
    this.loadWindData();
    this.startAutoRefresh();
  },

  beforeDestroy() {
    this.stopAutoRefresh();
    this.disposeCharts();
  },

  methods: {
    async loadWindData() {
      this.refreshing = true;
      try {
        const data = await getDataOfWind();
        this.processWindData(data);
        this.renderCharts();
        this.updateMetrics();
        this.updateStatistics();
        this.updateTableData();
        this.updateLastUpdateTime();
      } catch (error) {
        console.error('加载风力数据失败:', error);
        // this.$message.error('数据加载失败');
      } finally {
        this.refreshing = false;
      }
    },

    processWindData(data) {
      // 清空数据
      Object.keys(this.chartData).forEach(key => {
        this.chartData[key] = [];
      });

      // 处理原始数据
      data.forEach((item, index) => {
        this.chartData.time.push(item.time);
        this.chartData.power.push(item.power);
        this.chartData.ws10.push(item.ws10);
        this.chartData.ws30.push(item.ws30);
        this.chartData.ws50.push(item.ws50);
        this.chartData.ws70.push(item.ws70);
        this.chartData.dir10.push(item.dir10);
        this.chartData.dir30.push(item.dir30);
        this.chartData.dir50.push(item.dir50);
        this.chartData.dir70.push(item.dir70);
        this.chartData.temp.push(item.temp);
        this.chartData.pressure.push(item.pressure);
        this.chartData.rh.push(item.rh);
      });

      this.windData = data;
    },

    initCharts() {
      this.combinedChartInstance = echarts.init(this.$refs.combinedChart);
      this.powerChartInstance = echarts.init(this.$refs.powerChart);
      this.windChartInstance = echarts.init(this.$refs.windChart);
      this.weatherChartInstance = echarts.init(this.$refs.weatherChart);

      // 监听窗口变化
      window.addEventListener('resize', this.handleResize);
    },

    renderCharts() {
      this.renderCombinedChart();
      this.renderPowerChart();
      this.renderWindChart();
      this.renderWeatherChart();
    },

    renderCombinedChart() {
      if (!this.combinedChartInstance) return;

      const series = [];
      const legendData = [];

      // 添加功率数据
      if (this.seriesVisibility.power) {
        series.push({
          name: '功率',
          type: 'line',
          data: this.chartData.power,
          smooth: this.chartSettings.smooth,
          showSymbol: this.chartSettings.showSymbol,
          symbolSize: 4,
          lineStyle: {
            width: 3,
            color: '#5470c6'
          },
          itemStyle: {
            color: '#5470c6'
          },
          yAxisIndex: 0
        });
        legendData.push('功率');
      }

      // 添加风速数据
      const windSpeedColors = {
        'WS10': '#91cc75',
        'WS30': '#fac858',
        'WS50': '#ee6666',
        'WS70': '#73c0de'
      };

      ['ws10', 'ws30', 'ws50', 'ws70'].forEach((key, index) => {
        const seriesKey = key.toUpperCase();
        if (this.selectedWindSpeeds.includes(seriesKey)) {
          series.push({
            name: seriesKey,
            type: 'line',
            data: this.chartData[key],
            smooth: this.chartSettings.smooth,
            showSymbol: this.chartSettings.showSymbol,
            symbolSize: 4,
            lineStyle: {
              width: 2,
              color: windSpeedColors[seriesKey]
            },
            itemStyle: {
              color: windSpeedColors[seriesKey]
            },
            yAxisIndex: 1
          });
          legendData.push(seriesKey);
        }
      });

      // 添加气象数据
      const weatherColors = {
        'TEMP': '#f5b482',
        'PRESSURE': '#3ba272',
        'RH': '#60c0dd'
      };

      ['temp', 'pressure', 'rh'].forEach((key, index) => {
        const seriesKey = key.toUpperCase();
        if (this.selectedWeather.includes(seriesKey)) {
          series.push({
            name: seriesKey,
            type: 'line',
            data: this.chartData[key],
            smooth: this.chartSettings.smooth,
            showSymbol: this.chartSettings.showSymbol,
            symbolSize: 4,
            lineStyle: {
              width: 2,
              color: weatherColors[seriesKey]
            },
            itemStyle: {
              color: weatherColors[seriesKey]
            },
            yAxisIndex: 2
          });
          legendData.push(seriesKey);
        }
      });

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '风力发电综合数据监控',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          }
        },
        tooltip: {
          trigger: 'axis',
          backgroundColor: 'rgba(255, 255, 255, 0.95)',
          borderColor: '#ddd',
          borderWidth: 1,
          textStyle: {
            color: '#333'
          },
          axisPointer: {
            type: 'cross',
            label: {
              backgroundColor: '#6a7985'
            }
          }
        },
        legend: {
          data: legendData,
          top: 40,
          type: 'scroll',
          textStyle: {
            fontSize: 12
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '12%',
          top: '20%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: this.chartData.time,
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            fontSize: 12,
            rotate: 45
          },
          splitLine: {
            show: true,
            lineStyle: {
              type: 'dashed',
              color: '#eee'
            }
          }
        },
        yAxis: [
          {
            type: 'value',
            name: '功率 (MW)',
            position: 'left',
            axisLine: {
              lineStyle: {
                color: '#5470c6'
              }
            },
            axisLabel: {
              color: '#666',
              formatter: '{value}'
            }
          },
          {
            type: 'value',
            name: '风速 (m/s)',
            position: 'right',
            offset: 0,
            axisLine: {
              lineStyle: {
                color: '#91cc75'
              }
            },
            axisLabel: {
              color: '#666',
              formatter: '{value}'
            }
          },
          {
            type: 'value',
            name: '气象',
            position: 'right',
            offset: 60,
            axisLine: {
              lineStyle: {
                color: '#f5b482'
              }
            },
            axisLabel: {
              color: '#666',
              formatter: '{value}'
            }
          }
        ],
        series,
        dataZoom: this.chartSettings.dataZoom ? [
          {
            type: 'inside',
            start: 0,
            end: 100
          },
          {
            show: true,
            type: 'slider',
            top: '90%',
            start: 0,
            end: 100,
            height: 20
          }
        ] : []
      };

      this.combinedChartInstance.setOption(option, true);
    },

    renderPowerChart() {
      if (!this.powerChartInstance) return;

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '风力发电功率分析',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          }
        },
        tooltip: {
          trigger: 'axis'
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '10%',
          top: '15%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: this.chartData.time,
          axisLabel: {
            rotate: 45,
            fontSize: 12
          }
        },
        yAxis: {
          type: 'value',
          name: '功率 (MW)'
        },
        series: [
          {
            name: '发电功率',
            type: 'line',
            data: this.chartData.power,
            smooth: this.chartSettings.smooth,
            lineStyle: {
              width: 3,
              color: '#5470c6'
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(84, 112, 198, 0.3)' },
                { offset: 1, color: 'rgba(84, 112, 198, 0.1)' }
              ])
            }
          }
        ],
        dataZoom: this.chartSettings.dataZoom ? [
          {
            type: 'inside'
          }
        ] : []
      };

      this.powerChartInstance.setOption(option, true);
    },

    renderWindChart() {
      if (!this.windChartInstance) return;

      const series = [];
      const legendData = [];

      // 风速数据
      const windSpeedSeries = {
        'WS10': { data: this.chartData.ws10, color: '#91cc75' },
        'WS30': { data: this.chartData.ws30, color: '#fac858' },
        'WS50': { data: this.chartData.ws50, color: '#ee6666' },
        'WS70': { data: this.chartData.ws70, color: '#73c0de' }
      };

      this.selectedWindSpeeds.forEach(key => {
        if (windSpeedSeries[key]) {
          series.push({
            name: key,
            type: 'line',
            data: windSpeedSeries[key].data,
            smooth: this.chartSettings.smooth,
            lineStyle: {
              width: 2,
              color: windSpeedSeries[key].color
            }
          });
          legendData.push(key);
        }
      });

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '风速分析',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: legendData,
          top: 10
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '10%',
          top: '20%'
        },
        xAxis: {
          type: 'category',
          data: this.chartData.time,
          axisLabel: {
            rotate: 45
          }
        },
        yAxis: {
          type: 'value',
          name: '风速 (m/s)'
        },
        series,
        dataZoom: this.chartSettings.dataZoom ? [
          {
            type: 'inside'
          }
        ] : []
      };

      this.windChartInstance.setOption(option, true);
    },

    renderWeatherChart() {
      if (!this.weatherChartInstance) return;

      const series = [];
      const legendData = [];

      // 气象数据
      const weatherSeries = {
        'TEMP': { data: this.chartData.temp, color: '#f5b482', yAxisIndex: 0 },
        'PRESSURE': { data: this.chartData.pressure, color: '#3ba272', yAxisIndex: 1 },
        'RH': { data: this.chartData.rh, color: '#60c0dd', yAxisIndex: 0 }
      };

      this.selectedWeather.forEach(key => {
        if (weatherSeries[key]) {
          series.push({
            name: key,
            type: 'line',
            data: weatherSeries[key].data,
            smooth: this.chartSettings.smooth,
            lineStyle: {
              width: 2,
              color: weatherSeries[key].color
            },
            yAxisIndex: weatherSeries[key].yAxisIndex
          });
          legendData.push(key);
        }
      });

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '气象数据分析',
          left: 'center'
        },
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: legendData,
          top: 10
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '10%',
          top: '20%'
        },
        xAxis: {
          type: 'category',
          data: this.chartData.time,
          axisLabel: {
            rotate: 45
          }
        },
        yAxis: [
          {
            type: 'value',
            name: '温度/湿度',
            position: 'left'
          },
          {
            type: 'value',
            name: '气压 (hPa)',
            position: 'right'
          }
        ],
        series,
        dataZoom: this.chartSettings.dataZoom ? [
          {
            type: 'inside'
          }
        ] : []
      };

      this.weatherChartInstance.setOption(option, true);
    },

    updateChartSeries() {
      // 更新系列可见性状态
      this.seriesVisibility.ws10 = this.selectedWindSpeeds.includes('WS10');
      this.seriesVisibility.ws30 = this.selectedWindSpeeds.includes('WS30');
      this.seriesVisibility.ws50 = this.selectedWindSpeeds.includes('WS50');
      this.seriesVisibility.ws70 = this.selectedWindSpeeds.includes('WS70');

      this.seriesVisibility.dir10 = this.selectedDirections.includes('DIR10');
      this.seriesVisibility.dir30 = this.selectedDirections.includes('DIR30');
      this.seriesVisibility.dir50 = this.selectedDirections.includes('DIR50');
      this.seriesVisibility.dir70 = this.selectedDirections.includes('DIR70');

      this.seriesVisibility.temp = this.selectedWeather.includes('TEMP');
      this.seriesVisibility.pressure = this.selectedWeather.includes('PRESSURE');
      this.seriesVisibility.rh = this.selectedWeather.includes('RH');

      // 重新渲染图表
      this.renderCharts();
    },

    updateChartStyle() {
      this.renderCharts();
    },

    updateMetrics() {
      if (this.chartData.power.length === 0) return;

      // 更新功率指标
      const currentPower = this.chartData.power[this.chartData.power.length - 1] || 0;
      const prevPower = this.chartData.power[this.chartData.power.length - 2] || currentPower;
      const powerTrend = ((currentPower - prevPower) / prevPower * 100).toFixed(1);

      this.metrics.power.current = currentPower.toFixed(2);
      this.metrics.power.trend = `${powerTrend}%`;

      if (parseFloat(powerTrend) > 0) {
        this.metrics.power.trendIcon = 'el-icon-top';
        this.metrics.power.trendClass = 'trend-up';
      } else if (parseFloat(powerTrend) < 0) {
        this.metrics.power.trendIcon = 'el-icon-bottom';
        this.metrics.power.trendClass = 'trend-down';
      } else {
        this.metrics.power.trendIcon = 'el-icon-right';
        this.metrics.power.trendClass = 'trend-neutral';
      }

      // 更新风速指标
      const ws10Avg = this.chartData.ws10.reduce((a, b) => a + b, 0) / this.chartData.ws10.length;
      const ws50Avg = this.chartData.ws50.reduce((a, b) => a + b, 0) / this.chartData.ws50.length;

      this.metrics.windSpeed.avg = ws50Avg.toFixed(1);
      this.metrics.windSpeed.ws10 = ws10Avg.toFixed(1);

      // 更新风向指标
      if (this.chartData.dir10.length > 0) {
        const dirAvg = this.chartData.dir10.reduce((a, b) => a + b, 0) / this.chartData.dir10.length;
        this.metrics.direction.avg = dirAvg.toFixed(0);
        this.metrics.direction.desc = this.getWindDirectionDesc(dirAvg);
      }

      // 更新气象指标
      if (this.chartData.temp.length > 0) {
        const lastIndex = this.chartData.temp.length - 1;
        this.metrics.weather.temp = this.chartData.temp[lastIndex].toFixed(1);
        this.metrics.weather.humidity = this.chartData.rh[lastIndex].toFixed(0);
      }
    },

    getWindDirectionDesc(degrees) {
      if (degrees >= 337.5 || degrees < 22.5) return '北风';
      if (degrees >= 22.5 && degrees < 67.5) return '东北风';
      if (degrees >= 67.5 && degrees < 112.5) return '东风';
      if (degrees >= 112.5 && degrees < 157.5) return '东南风';
      if (degrees >= 157.5 && degrees < 202.5) return '南风';
      if (degrees >= 202.5 && degrees < 247.5) return '西南风';
      if (degrees >= 247.5 && degrees < 292.5) return '西风';
      if (degrees >= 292.5 && degrees < 337.5) return '西北风';
      return '未知';
    },

    updateStatistics() {
      if (this.chartData.power.length === 0) return;

      this.statistics.dataPoints = this.chartData.time.length;
      this.statistics.powerMax = Math.max(...this.chartData.power);
      this.statistics.powerAvg = this.chartData.power.reduce((a, b) => a + b, 0) / this.chartData.power.length;

      if (this.chartData.time.length > 0) {
        const firstTime = this.chartData.time[0];
        const lastTime = this.chartData.time[this.chartData.time.length - 1];
        this.statistics.timeRange = `${firstTime} - ${lastTime}`;
      }
    },

    updateTableData() {
      this.tableData = this.chartData.time.map((time, index) => ({
        time,
        power: this.chartData.power[index]?.toFixed(2) || 0,
        ws10: this.chartData.ws10[index]?.toFixed(1) || 0,
        ws50: this.chartData.ws50[index]?.toFixed(1) || 0,
        dir10: this.chartData.dir10[index]?.toFixed(0) || 0,
        temp: this.chartData.temp[index]?.toFixed(1) || 0,
        pressure: this.chartData.pressure[index]?.toFixed(1) || 0,
        rh: this.chartData.rh[index]?.toFixed(0) || 0
      }));
    },

    updateLastUpdateTime() {
      const now = new Date();
      this.lastUpdateTime = `${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`;
    },

    refreshData() {
      this.loadWindData();
    },

    handleTimeRangeChange(value) {
      console.log('时间范围改变:', value);
      // 这里可以根据选择的时间范围重新加载数据
    },

    handleTabClick(tab) {
      // 确保切换标签时图表重新渲染
      this.$nextTick(() => {
        if (tab.name === 'combined' && this.combinedChartInstance) {
          this.combinedChartInstance.resize();
        } else if (tab.name === 'power' && this.powerChartInstance) {
          this.powerChartInstance.resize();
        } else if (tab.name === 'wind' && this.windChartInstance) {
          this.windChartInstance.resize();
        } else if (tab.name === 'weather' && this.weatherChartInstance) {
          this.weatherChartInstance.resize();
        }
      });
    },

    exportData() {
      // 导出数据逻辑
      this.$message.success('数据导出功能开发中...');
    },

    exportChart() {
      // 导出图表逻辑
      let chartInstance = null;
      let fileName = '';

      switch (this.activeChartTab) {
        case 'combined':
          chartInstance = this.combinedChartInstance;
          fileName = '风力发电综合数据图表';
          break;
        case 'power':
          chartInstance = this.powerChartInstance;
          fileName = '风力发电功率分析图表';
          break;
        case 'wind':
          chartInstance = this.windChartInstance;
          fileName = '风速分析图表';
          break;
        case 'weather':
          chartInstance = this.weatherChartInstance;
          fileName = '气象分析图表';
          break;
      }

      if (chartInstance) {
        const dataURL = chartInstance.getDataURL({
          type: 'png',
          pixelRatio: 2,
          backgroundColor: '#fff'
        });

        const link = document.createElement('a');
        link.href = dataURL;
        link.download = `${fileName}_${new Date().toISOString().split('T')[0]}.png`;
        link.click();
      }
    },

    toggleDataTable() {
      this.showDataTable = !this.showDataTable;
    },

    startAutoRefresh() {
      // 每5分钟自动刷新一次
      this.refreshInterval = setInterval(() => {
        this.loadWindData();
      }, 5 * 60 * 1000);
    },

    stopAutoRefresh() {
      if (this.refreshInterval) {
        clearInterval(this.refreshInterval);
      }
    },

    handleResize() {
      if (this.combinedChartInstance) this.combinedChartInstance.resize();
      if (this.powerChartInstance) this.powerChartInstance.resize();
      if (this.windChartInstance) this.windChartInstance.resize();
      if (this.weatherChartInstance) this.weatherChartInstance.resize();
    },

    disposeCharts() {
      window.removeEventListener('resize', this.handleResize);

      if (this.combinedChartInstance) {
        this.combinedChartInstance.dispose();
      }
      if (this.powerChartInstance) {
        this.powerChartInstance.dispose();
      }
      if (this.windChartInstance) {
        this.windChartInstance.dispose();
      }
      if (this.weatherChartInstance) {
        this.weatherChartInstance.dispose();
      }
    }
  }
};
</script>

<style scoped>
.wind-data-monitor {
  padding: 20px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
  min-height: 100vh;
}

/* 头部样式 */
.monitor-header {
  background: white;
  border-radius: 16px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  padding: 20px;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-title {
  display: flex;
  align-items: center;
  gap: 16px;
}

.header-title i {
  font-size: 36px;
  color: #409EFF;
}

.header-title h1 {
  margin: 0;
  font-size: 24px;
  color: #303133;
  font-weight: 600;
}

.status-badge {
  display: flex;
  align-items: center;
  gap: 6px;
  background-color: rgba(103, 194, 58, 0.1);
  color: #67C23A;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 14px;
}

.header-controls {
  display: flex;
  align-items: center;
  gap: 24px;
}

.refresh-control {
  display: flex;
  align-items: center;
  gap: 12px;
}

.last-update {
  display: flex;
  align-items: center;
  gap: 6px;
  color: #909399;
  font-size: 14px;
}

/* 关键指标卡片 */
.key-metrics {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}

.metric-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  gap: 16px;
  transition: transform 0.3s ease;
}

.metric-card:hover {
  transform: translateY(-4px);
}

.metric-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.metric-icon i {
  font-size: 28px;
}

.metric-content {
  flex: 1;
}

.metric-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.metric-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 4px;
}

.metric-trend, .metric-desc {
  font-size: 12px;
}

.trend-up {
  color: #67C23A;
  display: flex;
  align-items: center;
  gap: 4px;
}

.trend-down {
  color: #F56C6C;
  display: flex;
  align-items: center;
  gap: 4px;
}

.trend-neutral {
  color: #909399;
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 主要内容区 */
.monitor-content {
  display: grid;
  grid-template-columns: 280px 1fr;
  gap: 24px;
  margin-bottom: 24px;
}

/* 左侧控制面板 */
.control-sidebar {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  padding: 20px;
}

.sidebar-section {
  margin-bottom: 24px;
  padding-bottom: 20px;
  border-bottom: 1px solid #ebeef5;
}

.sidebar-section:last-child {
  margin-bottom: 0;
  padding-bottom: 0;
  border-bottom: none;
}

.section-header {
  margin-bottom: 16px;
}

.section-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  font-size: 16px;
  color: #303133;
}

.section-header i {
  color: #409EFF;
}

.series-controls {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.series-group {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.group-title {
  font-size: 14px;
  font-weight: 500;
  color: #606266;
}

.chart-settings {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.setting-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.setting-label {
  font-size: 14px;
  color: #606266;
}

.data-actions {
  display: flex;
  flex-direction: column;
}

/* 右侧图表区 */
.chart-container {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  padding: 20px;
}

.chart-tabs {
  margin-bottom: 20px;
}

.chart-wrapper {
  width: 100%;
  height: 400px;
}

.data-statistics {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

.statistics-header {
  margin-bottom: 16px;
}

.statistics-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  font-size: 16px;
  color: #303133;
}

.statistics-header i {
  color: #409EFF;
}

.statistics-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 16px;
}

.stat-item {
  background: #f5f7fa;
  border-radius: 8px;
  padding: 16px;
  text-align: center;
}

.stat-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
}

/* 详情面板 */
.detail-panel {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  padding: 20px;
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.panel-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
}

.panel-header i {
  color: #409EFF;
}

.data-table-container {
  border-radius: 8px;
  overflow: hidden;
  border: 1px solid #ebeef5;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .monitor-content {
    grid-template-columns: 1fr;
  }

  .control-sidebar {
    order: 2;
  }

  .chart-container {
    order: 1;
  }
}

@media (max-width: 768px) {
  .header-content {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }

  .header-controls {
    flex-direction: column;
    align-items: flex-start;
    width: 100%;
  }

  .key-metrics {
    grid-template-columns: 1fr;
  }

  .statistics-grid {
    grid-template-columns: 1fr 1fr;
  }
}
</style>
