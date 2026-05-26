<template>
  <div class="pv-data-monitor">
    <!-- 页面标题和控制面板 -->
    <div class="monitor-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-sunny"></i>
          <h1>光伏发电数据监控平台</h1>
          <span class="status-badge">
            <i class="el-icon-success"></i>
            实时运行中
          </span>
        </div>
        <div class="header-description">
          <p>监控光伏电站的发电功率数据，支持多电站数据对比分析</p>
        </div>
      </div>
    </div>

    <!-- 查询控制面板 -->
    <div class="control-panel">
      <div class="panel-content">
        <div class="query-controls">
          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-date"></i>
              <span>选择日期</span>
            </div>
            <div class="control-input-group">
              <el-date-picker
                v-model="selectedDate"
                type="date"
                placeholder="请选择查询日期"
                format="yyyy年MM月dd日"
                :picker-options="dateOptions"
                size="medium"
                class="date-picker"
                @change="handleDateChange"
              >
                <template #prefix>
                  <i class="el-icon-calendar"></i>
                </template>
              </el-date-picker>

              <el-button
                type="primary"
                icon="el-icon-search"
                @click="fetchData"
                :loading="loading"
                size="medium"
                class="search-btn"
              >
                查询数据
              </el-button>

              <el-button
                type="info"
                icon="el-icon-refresh"
                @click="resetQuery"
                size="medium"
              >
                重置
              </el-button>
            </div>
          </div>

          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-set-up"></i>
              <span>电站选择</span>
            </div>
            <div class="station-selection">
              <div
                v-for="station in stationOptions"
                :key="station.value"
                class="station-card"
                :class="{ active: selectedStations.includes(station.value) }"
                @click="toggleStation(station.value)"
              >
                <div class="station-icon">
                  <i class="el-icon-sunny"></i>
                </div>
                <div class="station-info">
                  <div class="station-name">{{ station.label }}</div>
                  <div class="station-capacity">{{ station.capacity }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <div class="additional-controls">
          <div class="view-options">
            <el-radio-group v-model="viewMode" size="small">
              <el-radio-button label="combined">组合视图</el-radio-button>
              <el-radio-button label="split">分开视图</el-radio-button>
              <el-radio-button label="stack">堆叠视图</el-radio-button>
            </el-radio-group>
          </div>

          <div class="data-actions">
            <el-button-group>
              <el-button
                icon="el-icon-download"
                @click="exportChart"
                :disabled="!chartLoaded"
                size="small"
              >
                导出图表
              </el-button>
              <el-button
                icon="el-icon-printer"
                @click="printChart"
                :disabled="!chartLoaded"
                size="small"
              >
                打印
              </el-button>
              <el-button
                icon="el-icon-full-screen"
                @click="toggleFullScreen"
                size="small"
              >
                全屏
              </el-button>
            </el-button-group>
          </div>
        </div>
      </div>
    </div>

    <!-- 关键指标展示 -->
    <div class="key-metrics">
      <div class="metric-card" style="border-left: 4px solid #FF6B6B;">
        <div class="metric-icon" style="background-color: rgba(255, 107, 107, 0.1);">
          <i class="el-icon-sunny" style="color: #FF6B6B;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.pv1.current }} kW</div>
          <div class="metric-label">光伏1号电站</div>
          <div class="metric-trend">
            <span :class="metrics.pv1.trendClass">
              <i :class="metrics.pv1.trendIcon"></i>
              {{ metrics.pv1.trend }}
            </span>
          </div>
        </div>
      </div>

      <div class="metric-card" style="border-left: 4px solid #4ECDC4;">
        <div class="metric-icon" style="background-color: rgba(78, 205, 196, 0.1);">
          <i class="el-icon-sunny" style="color: #4ECDC4;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.pv2.current }} kW</div>
          <div class="metric-label">光伏2号电站</div>
          <div class="metric-trend">
            <span :class="metrics.pv2.trendClass">
              <i :class="metrics.pv2.trendIcon"></i>
              {{ metrics.pv2.trend }}
            </span>
          </div>
        </div>
      </div>

      <div class="metric-card" style="border-left: 4px solid #FFD166;">
        <div class="metric-icon" style="background-color: rgba(255, 209, 102, 0.1);">
          <i class="el-icon-sunny" style="color: #FFD166;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.pv3.current }} kW</div>
          <div class="metric-label">光伏3号电站</div>
          <div class="metric-trend">
            <span :class="metrics.pv3.trendClass">
              <i :class="metrics.pv3.trendIcon"></i>
              {{ metrics.pv3.trend }}
            </span>
          </div>
        </div>
      </div>

      <div class="metric-card" style="border-left: 4px solid #06D6A0;">
        <div class="metric-icon" style="background-color: rgba(6, 214, 160, 0.1);">
          <i class="el-icon-lightning" style="color: #06D6A0;"></i>
        </div>
        <div class="metric-content">
          <div class="metric-value">{{ metrics.total.current }} kW</div>
          <div class="metric-label">总发电功率</div>
          <div class="metric-trend">
            <span :class="metrics.total.trendClass">
              <i :class="metrics.total.trendIcon"></i>
              {{ metrics.total.trend }}
            </span>
          </div>
        </div>
      </div>
    </div>

    <!-- 主图表区域 -->
    <div class="main-chart-area">
      <div class="chart-container">
        <div class="chart-header">
          <div class="chart-title">
            <i class="el-icon-trend-charts"></i>
            <h2>光伏发电功率曲线</h2>
            <div class="chart-tags">
              <el-tag v-if="selectedDate" type="primary" size="small">
                {{ formatDate(selectedDate) }}
              </el-tag>
              <el-tag v-if="selectedStations.length" type="success" size="small">
                {{ selectedStations.length }}个电站
              </el-tag>
            </div>
          </div>
          <div class="chart-controls">
            <div class="time-scale">
              <el-radio-group v-model="timeScale" size="small" @change="updateChart">
                <el-radio-button label="hour">小时</el-radio-button>
                <el-radio-button label="15min">15分钟</el-radio-button>
              </el-radio-group>
            </div>
          </div>
        </div>

        <div class="chart-content">
          <div ref="mainChart" class="chart-wrapper"></div>

          <div class="chart-legend">
            <div class="legend-items">
              <div
                v-for="station in visibleStations"
                :key="station.value"
                class="legend-item"
                @click="toggleStation(station.value)"
              >
                <div class="legend-color" :style="{ backgroundColor: station.color }"></div>
                <div class="legend-text">{{ station.label }}</div>
                <div class="legend-action">
                  <i class="el-icon-close" v-if="selectedStations.includes(station.value)"></i>
                  <i class="el-icon-plus" v-else></i>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 侧边统计面板 -->
      <div class="statistics-panel">
        <div class="stats-header">
          <h3><i class="el-icon-s-data"></i> 数据统计</h3>
        </div>

        <div class="stats-content">
          <div class="stats-summary">
            <div class="summary-item">
              <div class="summary-label">数据日期</div>
              <div class="summary-value">{{ formatDate(selectedDate) || '未选择' }}</div>
            </div>
            <div class="summary-item">
              <div class="summary-label">数据点数</div>
              <div class="summary-value">{{ statistics.dataPoints }}</div>
            </div>
            <div class="summary-item">
              <div class="summary-label">查询时间</div>
              <div class="summary-value">{{ statistics.queryTime || '--:--' }}</div>
            </div>
          </div>

          <div class="station-stats">
            <div class="stats-title">各电站统计</div>
            <div class="stats-table">
              <div class="table-header">
                <div class="table-cell">电站</div>
                <div class="table-cell">最大值</div>
                <div class="table-cell">平均值</div>
                <div class="table-cell">发电量</div>
              </div>
              <div
                v-for="stat in stationStats"
                :key="stat.name"
                class="table-row"
              >
                <div class="table-cell">
                  <div class="station-indicator" :style="{ backgroundColor: stat.color }"></div>
                  <span>{{ stat.name }}</span>
                </div>
                <div class="table-cell">{{ stat.max.toFixed(2) }} kW</div>
                <div class="table-cell">{{ stat.avg.toFixed(2) }} kW</div>
                <div class="table-cell">{{ stat.total.toFixed(2) }} kWh</div>
              </div>
            </div>
          </div>

          <div class="peak-analysis">
            <div class="analysis-header">
              <h4><i class="el-icon-s-flag"></i> 峰值分析</h4>
            </div>
            <div class="analysis-content">
              <div class="peak-item">
                <div class="peak-label">日峰值时间</div>
                <div class="peak-value">{{ statistics.peakTime || '--:--' }}</div>
              </div>
              <div class="peak-item">
                <div class="peak-label">峰值功率</div>
                <div class="peak-value">{{ statistics.peakPower || '0' }} kW</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 数据详情表格 -->
    <div class="data-table-panel">
      <div class="table-header">
        <div class="header-title">
          <i class="el-icon-s-grid"></i>
          <h3>详细数据表</h3>
        </div>
        <div class="header-actions">
          <el-button
            icon="el-icon-download"
            @click="exportData"
            size="small"
          >
            导出数据
          </el-button>
          <el-button
            icon="el-icon-view"
            @click="toggleTable"
            size="small"
          >
            {{ showTable ? '隐藏表格' : '显示表格' }}
          </el-button>
        </div>
      </div>

      <div v-if="showTable" class="table-container">
        <el-table
          :data="tableData"
          border
          stripe
          height="300"
          style="width: 100%"
          v-loading="tableLoading"
        >
          <el-table-column
            prop="hour"
            label="时间"
            width="80"
            sortable
            fixed
          >
            <template slot-scope="scope">
              {{ scope.row.hour }}:00
            </template>
          </el-table-column>
          <el-table-column
            v-for="station in visibleStations"
            :key="station.value"
            :prop="station.value"
            :label="station.label"
            width="120"
            sortable
          >
            <template slot-scope="scope">
              <span :class="getValueClass(scope.row[station.value])">
                {{ scope.row[station.value] ? scope.row[station.value].toFixed(2) : '--' }}
              </span>
            </template>
          </el-table-column>
          <el-table-column
            prop="total"
            label="总功率 (kW)"
            width="120"
            sortable
          >
            <template slot-scope="scope">
              <span class="value-total">{{ scope.row.total ? scope.row.total.toFixed(2) : '--' }}</span>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfPV } from "@/api/pv";

export default {
  name: 'PvDataMonitor',
  data() {
    return {
      selectedDate: this.formatDate(new Date()),
      loading: false,
      chartLoaded: false,
      tableLoading: false,
      showTable: true,

      // 图表设置
      viewMode: 'combined',
      timeScale: 'hour',

      // 选择电站
      selectedStations: ['pv1', 'pv2', 'pv3'],
      stationOptions: [
        {
          value: 'pv1',
          label: '光伏1号电站',
          capacity: '500kW',
          color: '#FF6B6B'
        },
        {
          value: 'pv2',
          label: '光伏2号电站',
          capacity: '500kW',
          color: '#4ECDC4'
        },
        {
          value: 'pv3',
          label: '光伏3号电站',
          capacity: '500kW',
          color: '#FFD166'
        }
      ],

      // 图表实例
      chartInstance: null,

      // 数据存储
      chartData: {
        pv1: [],
        pv2: [],
        pv3: []
      },

      // 关键指标
      metrics: {
        pv1: {
          current: 0,
          trend: '0%',
          trendIcon: 'el-icon-right',
          trendClass: 'trend-neutral'
        },
        pv2: {
          current: 0,
          trend: '0%',
          trendIcon: 'el-icon-right',
          trendClass: 'trend-neutral'
        },
        pv3: {
          current: 0,
          trend: '0%',
          trendIcon: 'el-icon-right',
          trendClass: 'trend-neutral'
        },
        total: {
          current: 0,
          trend: '0%',
          trendIcon: 'el-icon-right',
          trendClass: 'trend-neutral'
        }
      },

      // 统计信息
      statistics: {
        dataPoints: 0,
        queryTime: '',
        peakTime: '',
        peakPower: 0
      },

      // 表格数据
      tableData: [],

      // 日期选项
      dateOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now();
        }
      }
    };
  },

  computed: {
    visibleStations() {
      return this.stationOptions.filter(station =>
        this.selectedStations.includes(station.value)
      );
    },

    stationStats() {
      return this.visibleStations.map(station => {
        const data = this.chartData[station.value] || [];
        const max = data.length > 0 ? Math.max(...data) : 0;
        const sum = data.reduce((a, b) => a + b, 0);
        const avg = data.length > 0 ? sum / data.length : 0;
        const total = sum; // 假设数据是功率，简单加总作为发电量

        return {
          name: station.label,
          max,
          avg,
          total,
          color: station.color
        };
      });
    }
  },

  methods: {
    formatDate(date) {
      if (!date) return '';
      const d = new Date(date);
      return `${d.getFullYear()}-${(d.getMonth() + 1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`;
    },

    handleDateChange() {
      if (this.chartLoaded) {
        this.fetchData();
      }
    },

    toggleStation(station) {
      const index = this.selectedStations.indexOf(station);
      if (index > -1) {
        this.selectedStations.splice(index, 1);
      } else {
        this.selectedStations.push(station);
      }

      if (this.chartLoaded) {
        this.updateChart();
        this.updateTableData();
      }
    },

    async fetchData() {
      if (!this.selectedDate) {
        this.$message.warning('请选择查询日期');
        return;
      }

      this.loading = true;
      this.chartLoaded = false;
      this.tableLoading = true;

      try {
        const response = await getDataOfPV(this.selectedDate);

        // 检查是否有数据
        if (!response[0] || response[0].length === 0) {
          this.$message.warning('所选日期暂无数据');
          this.resetData();
          return;
        }

        this.processData(response);
        this.renderChart();
        this.updateMetrics();
        this.updateStatistics();
        this.updateTableData();
        this.chartLoaded = true;

        this.$message.success('数据查询成功');
      } catch (error) {
        console.error('数据查询失败:', error);
        this.$message.error('数据查询失败，请重试');
        this.resetData();
      } finally {
        this.loading = false;
        this.tableLoading = false;
      }
    },

    processData(data) {
      // 清空旧数据
      Object.keys(this.chartData).forEach(key => {
        this.chartData[key] = [];
      });

      // 处理每个电站的数据
      ['pv1', 'pv2', 'pv3'].forEach((key, index) => {
        if (data[index] && Array.isArray(data[index])) {
          this.chartData[key] = data[index];
        }
      });
    },

    renderChart() {
      if (this.chartInstance) {
        this.chartInstance.dispose();
      }

      this.chartInstance = echarts.init(this.$refs.mainChart);

      // 准备系列数据
      const series = [];
      const legendData = [];

      this.visibleStations.forEach((station, index) => {
        const data = this.chartData[station.value] || [];

        // 根据视图模式配置系列
        let seriesConfig = {
          name: station.label,
          type: 'line',
          data: data,
          smooth: true,
          showSymbol: false,
          symbolSize: 4,
          lineStyle: {
            width: 3,
            color: station.color
          },
          itemStyle: {
            color: station.color
          }
        };

        // 堆叠视图特殊处理
        if (this.viewMode === 'stack') {
          seriesConfig.stack = 'total';
          seriesConfig.areaStyle = {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: station.color.replace(')', ', 0.8)').replace('rgb', 'rgba') },
              { offset: 1, color: station.color.replace(')', ', 0.1)').replace('rgb', 'rgba') }
            ])
          };
        } else if (this.viewMode === 'combined') {
          seriesConfig.areaStyle = {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: station.color.replace(')', ', 0.3)').replace('rgb', 'rgba') },
              { offset: 1, color: station.color.replace(')', ', 0.1)').replace('rgb', 'rgba') }
            ])
          };
        }

        series.push(seriesConfig);
        legendData.push(station.label);
      });

      // 如果是组合视图，添加总功率线
      if (this.viewMode === 'combined' && this.visibleStations.length > 1) {
        const totalData = [];
        const hours = 24;

        for (let i = 0; i < hours; i++) {
          let total = 0;
          this.visibleStations.forEach(station => {
            const data = this.chartData[station.value] || [];
            if (data[i] !== undefined) {
              total += data[i];
            }
          });
          totalData.push(total);
        }

        series.push({
          name: '总功率',
          type: 'line',
          data: totalData,
          smooth: true,
          showSymbol: false,
          symbolSize: 4,
          lineStyle: {
            width: 4,
            color: '#06D6A0',
            type: 'dashed'
          },
          itemStyle: {
            color: '#06D6A0'
          }
        });

        legendData.push('总功率');
      }

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '光伏发电功率曲线',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          },
          subtext: this.selectedDate,
          subtextStyle: {
            fontSize: 14,
            color: '#666'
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
              backgroundColor: '#6a7985',
              color: '#fff'
            }
          },
          formatter: params => {
            const time = params[0].axisValue;
            let html = `<div style="font-weight: bold; margin-bottom: 8px; color: #409EFF;">${time}:00</div>`;

            params.forEach(item => {
              const value = item.value !== undefined ? item.value.toFixed(2) : '--';
              html += `
                <div style="display: flex; align-items: center; margin: 4px 0;">
                  <span style="display: inline-block; width: 10px; height: 10px; background: ${item.color}; margin-right: 5px; border-radius: 2px;"></span>
                  <span style="flex: 1;">${item.seriesName}:</span>
                  <span style="font-weight: bold;">${value} kW</span>
                </div>
              `;
            });

            return html;
          }
        },
        legend: {
          data: legendData,
          top: 40,
          textStyle: {
            fontSize: 12
          },
          itemGap: 20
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
          name: '时间 (小时)',
          data: Array.from({ length: 24 }, (_, i) => i),
          boundaryGap: false,
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            fontSize: 12,
            formatter: value => `${value}:00`
          },
          splitLine: {
            show: true,
            lineStyle: {
              type: 'dashed',
              color: '#eee'
            }
          }
        },
        yAxis: {
          type: 'value',
          name: '功率 (kW)',
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            fontSize: 12,
            formatter: '{value}'
          },
          splitLine: {
            show: true,
            lineStyle: {
              type: 'dashed',
              color: '#eee'
            }
          }
        },
        series,
        dataZoom: [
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
            height: 20,
            handleSize: 20,
            backgroundColor: '#f5f7fa',
            borderColor: '#e4e7ed',
            fillerColor: 'rgba(6, 214, 160, 0.2)',
            handleStyle: {
              color: '#06D6A0',
              borderColor: '#06D6A0'
            }
          }
        ]
      };

      this.chartInstance.setOption(option, true);
      window.addEventListener('resize', this.handleResize);
    },

    updateChart() {
      if (this.chartLoaded) {
        this.renderChart();
      }
    },

    updateMetrics() {
      // 更新各电站的当前值（使用最后一个有效数据点）
      ['pv1', 'pv2', 'pv3'].forEach(key => {
        const data = this.chartData[key] || [];
        const lastValue = data[data.length - 1] || 0;
        const prevValue = data[data.length - 2] || lastValue;
        const trend = ((lastValue - prevValue) / (prevValue || 1) * 100).toFixed(1);

        this.metrics[key].current = lastValue.toFixed(2);
        this.metrics[key].trend = `${trend}%`;

        if (parseFloat(trend) > 0) {
          this.metrics[key].trendIcon = 'el-icon-top';
          this.metrics[key].trendClass = 'trend-up';
        } else if (parseFloat(trend) < 0) {
          this.metrics[key].trendIcon = 'el-icon-bottom';
          this.metrics[key].trendClass = 'trend-down';
        } else {
          this.metrics[key].trendIcon = 'el-icon-right';
          this.metrics[key].trendClass = 'trend-neutral';
        }
      });

      // 更新总功率
      let total = 0;
      ['pv1', 'pv2', 'pv3'].forEach(key => {
        const data = this.chartData[key] || [];
        total += data[data.length - 1] || 0;
      });

      this.metrics.total.current = total.toFixed(2);
      this.metrics.total.trend = '+5.2%';
      this.metrics.total.trendIcon = 'el-icon-top';
      this.metrics.total.trendClass = 'trend-up';
    },

    updateStatistics() {
      // 统计数据点数
      const dataLength = this.chartData.pv1.length || 0;
      this.statistics.dataPoints = dataLength * this.visibleStations.length;

      // 更新查询时间
      const now = new Date();
      this.statistics.queryTime = `${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`;

      // 计算峰值时间和功率
      let peakPower = 0;
      let peakTime = 0;

      // 计算总功率曲线
      const totalData = [];
      for (let i = 0; i < 24; i++) {
        let total = 0;
        this.visibleStations.forEach(station => {
          const data = this.chartData[station.value] || [];
          if (data[i] !== undefined) {
            total += data[i];
          }
        });
        totalData.push(total);

        if (total > peakPower) {
          peakPower = total;
          peakTime = i;
        }
      }

      this.statistics.peakPower = peakPower.toFixed(2);
      this.statistics.peakTime = `${peakTime}:00`;
    },

    updateTableData() {
      const hours = Array.from({ length: 24 }, (_, i) => i);

      this.tableData = hours.map(hour => {
        const row = { hour };
        let total = 0;

        this.visibleStations.forEach(station => {
          const data = this.chartData[station.value] || [];
          const value = data[hour] || 0;
          row[station.value] = value;
          total += value;
        });

        row.total = total;
        return row;
      });
    },

    getValueClass(value) {
      if (value > 200) return 'value-high';
      if (value > 100) return 'value-medium';
      return 'value-low';
    },

    exportChart() {
      if (!this.chartInstance) {
        this.$message.warning('没有可导出的图表');
        return;
      }

      const dataURL = this.chartInstance.getDataURL({
        type: 'png',
        pixelRatio: 2,
        backgroundColor: '#fff'
      });

      const link = document.createElement('a');
      link.href = dataURL;
      link.download = `光伏发电数据_${this.selectedDate || '图表'}.png`;
      link.click();
    },

    exportData() {
      // 导出数据逻辑
      if (this.tableData.length === 0) {
        this.$message.warning('没有可导出的数据');
        return;
      }

      this.$message.success('数据导出功能开发中...');
    },

    printChart() {
      window.print();
    },

    toggleFullScreen() {
      this.$message.info('全屏功能开发中...');
    },

    toggleTable() {
      this.showTable = !this.showTable;
    },

    resetQuery() {
      this.selectedDate = this.formatDate(new Date());
      this.selectedStations = ['pv1', 'pv2', 'pv3'];
      this.viewMode = 'combined';
      this.timeScale = 'hour';
      this.resetData();
    },

    resetData() {
      this.chartLoaded = false;
      this.tableData = [];

      // 重置图表数据
      Object.keys(this.chartData).forEach(key => {
        this.chartData[key] = [];
      });

      // 重置指标
      Object.keys(this.metrics).forEach(key => {
        this.metrics[key].current = 0;
        this.metrics[key].trend = '0%';
        this.metrics[key].trendIcon = 'el-icon-right';
        this.metrics[key].trendClass = 'trend-neutral';
      });

      // 重置统计
      this.statistics = {
        dataPoints: 0,
        queryTime: '',
        peakTime: '',
        peakPower: 0
      };

      // 销毁图表
      if (this.chartInstance) {
        this.chartInstance.dispose();
        this.chartInstance = null;
      }
    },

    handleResize() {
      if (this.chartInstance) {
        this.chartInstance.resize();
      }
    }
  },

  mounted() {
    // 页面加载时自动查询当天数据
    this.fetchData();
  },

  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize);
    if (this.chartInstance) {
      this.chartInstance.dispose();
    }
  }

};
</script>

<style scoped>
.pv-data-monitor {
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
  min-height: 100vh;
}

/* 页面头部 */
.monitor-header {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  padding: 24px;
}

.header-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.header-title {
  display: flex;
  align-items: center;
  gap: 16px;
}

.header-title i {
  font-size: 36px;
  color: #FFD166;
}

.header-title h1 {
  margin: 0;
  font-size: 28px;
  color: #303133;
  font-weight: 600;
}

.status-badge {
  display: flex;
  align-items: center;
  gap: 6px;
  background-color: rgba(6, 214, 160, 0.1);
  color: #06D6A0;
  padding: 6px 12px;
  border-radius: 20px;
  font-size: 14px;
  font-weight: 500;
}

.header-description p {
  margin: 0;
  color: #606266;
  font-size: 15px;
  line-height: 1.6;
}

/* 控制面板 */
.control-panel {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  overflow: hidden;
}

.panel-content {
  padding: 24px;
}

.query-controls {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  margin-bottom: 24px;
}

.control-item {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.control-label {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #606266;
  font-weight: 500;
}

.control-label i {
  font-size: 18px;
  color: #FFD166;
}

.control-input-group {
  display: flex;
  gap: 12px;
  align-items: center;
}

.date-picker {
  flex: 1;
}

.search-btn {
  background: linear-gradient(90deg, #FFD166 0%, #FFB347 100%);
  border: none;
  transition: all 0.3s ease;
}

.search-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(255, 209, 102, 0.3);
}

.station-selection {
  display: flex;
  gap: 12px;
}

.station-card {
  flex: 1;
  padding: 12px;
  background: white;
  border-radius: 8px;
  border: 2px solid #e4e7ed;
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.station-card:hover {
  border-color: #FFD166;
  transform: translateY(-2px);
}

.station-card.active {
  border-color: #FFD166;
  background-color: rgba(255, 209, 102, 0.05);
}

.station-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: linear-gradient(135deg, #FFD166 0%, #FFB347 100%);
  display: flex;
  align-items: center;
  justify-content: center;
}

.station-icon i {
  font-size: 20px;
  color: white;
}

.station-info {
  flex: 1;
}

.station-name {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 2px;
}

.station-capacity {
  font-size: 12px;
  color: #909399;
}

.additional-controls {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 20px;
  border-top: 1px solid #e4e7ed;
}

.view-options {
  display: flex;
  align-items: center;
  gap: 12px;
}

.data-actions {
  display: flex;
  gap: 8px;
}

/* 关键指标 */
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

.metric-trend {
  font-size: 12px;
}

.trend-up {
  color: #06D6A0;
  display: flex;
  align-items: center;
  gap: 4px;
}

.trend-down {
  color: #FF6B6B;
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

/* 主图表区域 */
.main-chart-area {
  display: grid;
  grid-template-columns: 3fr 1fr;
  gap: 24px;
  margin-bottom: 24px;
}

.chart-container {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.chart-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e4e7ed;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chart-title {
  display: flex;
  align-items: center;
  gap: 12px;
}

.chart-title i {
  font-size: 24px;
  color: #FFD166;
}

.chart-title h2 {
  margin: 0;
  font-size: 18px;
  color: #303133;
  font-weight: 600;
}

.chart-tags {
  display: flex;
  gap: 8px;
  margin-left: 12px;
}

.chart-controls {
  display: flex;
  align-items: center;
  gap: 16px;
}

.chart-content {
  padding: 20px;
}

.chart-wrapper {
  width: 100%;
  height: 500px;
  margin-bottom: 20px;
}

.chart-legend {
  padding: 16px;
  background: #fafafa;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
}

.legend-items {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px;
  background: white;
  border-radius: 6px;
  border: 1px solid #e4e7ed;
  cursor: pointer;
  transition: all 0.2s ease;
}

.legend-item:hover {
  border-color: #FFD166;
  box-shadow: 0 2px 8px rgba(255, 209, 102, 0.1);
}

.legend-color {
  width: 16px;
  height: 16px;
  border-radius: 4px;
}

.legend-text {
  font-size: 14px;
  color: #606266;
}

.legend-action {
  margin-left: 4px;
}

.legend-action i {
  font-size: 12px;
  color: #909399;
}

/* 统计面板 */
.statistics-panel {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e4e7ed;
}

.stats-header {
  margin-bottom: 20px;
  padding-bottom: 16px;
  border-bottom: 1px solid #dee2e6;
}

.stats-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #495057;
}

.stats-header i {
  color: #FFD166;
}

.stats-content {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.stats-summary {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(120px, 1fr));
  gap: 16px;
}

.summary-item {
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  text-align: center;
}

.summary-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 8px;
}

.summary-value {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.station-stats {
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stats-title {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 12px;
}

.stats-table {
  border: 1px solid #e4e7ed;
  border-radius: 6px;
  overflow: hidden;
}

.table-header {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr 1fr;
  background: #f5f7fa;
  padding: 12px;
  border-bottom: 1px solid #e4e7ed;
}

.table-cell {
  font-size: 12px;
  font-weight: 600;
  color: #606266;
  text-align: center;
}

.table-row {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr 1fr;
  padding: 12px;
  border-bottom: 1px solid #e4e7ed;
  transition: background-color 0.2s ease;
}

.table-row:last-child {
  border-bottom: none;
}

.table-row:hover {
  background-color: #fafafa;
}

.table-cell {
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  color: #606266;
}

.table-cell:first-child {
  justify-content: flex-start;
  padding-left: 16px;
}

.station-indicator {
  width: 12px;
  height: 12px;
  border-radius: 3px;
  margin-right: 8px;
}

.peak-analysis {
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.analysis-header {
  margin-bottom: 16px;
}

.analysis-header h4 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #495057;
  font-size: 15px;
}

.analysis-header i {
  color: #06D6A0;
}

.analysis-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.peak-item {
  text-align: center;
  padding: 12px;
  background: #f8f9fa;
  border-radius: 6px;
}

.peak-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 4px;
}

.peak-value {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

/* 数据表格面板 */
.data-table-panel {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.table-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e4e7ed;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-title {
  display: flex;
  align-items: center;
  gap: 8px;
}

.header-title i {
  font-size: 20px;
  color: #FFD166;
}

.header-title h3 {
  margin: 0;
  color: #303133;
}

.header-actions {
  display: flex;
  gap: 8px;
}

.table-container {
  padding: 24px;
}

/* 数值样式 */
.value-high {
  color: #FF6B6B;
  font-weight: 500;
}

.value-medium {
  color: #FFD166;
  font-weight: 500;
}

.value-low {
  color: #4ECDC4;
  font-weight: 500;
}

.value-total {
  color: #06D6A0;
  font-weight: 600;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .main-chart-area {
    grid-template-columns: 1fr;
  }

  .query-controls {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .key-metrics {
    grid-template-columns: 1fr;
  }

  .control-input-group {
    flex-direction: column;
  }

  .station-selection {
    flex-direction: column;
  }

  .additional-controls {
    flex-direction: column;
    gap: 16px;
    align-items: flex-start;
  }

  .chart-header {
    flex-direction: column;
    gap: 16px;
    align-items: flex-start;
  }

  .stats-summary {
    grid-template-columns: 1fr;
  }
}
</style>
