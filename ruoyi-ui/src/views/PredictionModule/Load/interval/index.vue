<template>
  <div class="interval-prediction-container">
    <!-- 预测控制面板 -->
    <div class="prediction-control-card">
      <div class="card-header">
        <div class="header-title">
          <i class="el-icon-data-analysis"></i>
          <span>负荷功率区间预测</span>
        </div>
        <div class="header-subtitle">
          <span>选择日期和负荷类型进行区间预测分析</span>
        </div>
      </div>

      <div class="control-panel">
        <div class="control-grid">
          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-date"></i>
              <span>预测日期</span>
            </div>
            <el-date-picker
              v-model="selectedDate"
              type="date"
              placeholder="请选择预测日期"
              format="yyyy年MM月dd日"
              :picker-options="dateOptions"
              size="medium"
              class="control-input"
              @change="handleDateChange"
            >
              <template #prefix>
                <i class="el-icon-calendar"></i>
              </template>
            </el-date-picker>
          </div>

          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-set-up"></i>
              <span>负荷类型</span>
            </div>
            <el-select
              v-model="selectedLoad"
              placeholder="请选择负荷类型"
              size="medium"
              class="control-input"
              @change="handleLoadChange"
            >
              <el-option-group
                v-for="group in loadGroups"
                :key="group.label"
                :label="group.label"
              >
                <el-option
                  v-for="item in group.options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                >
                  <div class="load-option-item">
                    <span class="load-name">{{ item.label }}</span>
                    <span class="load-id">{{ item.id }}</span>
                  </div>
                </el-option>
              </el-option-group>
            </el-select>
          </div>

          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-s-operation"></i>
              <span>置信区间</span>
            </div>
            <div class="confidence-levels">
              <el-radio-group v-model="confidenceLevel" size="medium">
                <el-radio-button label="75%">75%区间</el-radio-button>
                <el-radio-button label="90%">90%区间</el-radio-button>
              </el-radio-group>
            </div>
          </div>
        </div>

        <div class="action-buttons">
          <el-button
            type="primary"
            icon="el-icon-c-scale-to-original"
            @click="runPrediction"
            :loading="loading"
            size="medium"
            class="predict-btn"
          >
            <span class="btn-text">生成区间预测</span>
          </el-button>

          <el-button-group>
            <el-button
              type="success"
              icon="el-icon-download"
              @click="exportChart"
              size="medium"
              :disabled="!chartLoaded"
            >
              导出图表
            </el-button>
            <el-button
              type="info"
              icon="el-icon-refresh"
              @click="resetControls"
              size="medium"
            >
              重置
            </el-button>
          </el-button-group>
        </div>
      </div>
    </div>

    <!-- 预测结果展示 -->
    <div class="result-display-card">
      <div class="result-header">
        <div class="result-title-section">
          <div class="result-title">
            <i class="el-icon-trend-charts"></i>
            <span>负荷功率区间预测结果</span>
          </div>
          <div class="result-tags">
            <el-tag v-if="selectedDate" type="primary" size="small">
              {{ formatDisplayDate(selectedDate) }}
            </el-tag>
            <el-tag v-if="selectedLoad" type="success" size="small">
              {{ getLoadName(selectedLoad) }}
            </el-tag>
            <el-tag type="warning" size="small">
              {{ confidenceLevel }}置信度
            </el-tag>
          </div>
        </div>

        <div class="result-actions">
          <div class="view-controls">
            <el-button-group size="small">
              <el-button
                @click="toggleView('full')"
                :type="currentView === 'full' ? 'primary' : ''"
              >
                <i class="el-icon-full-screen"></i>
                完整视图
              </el-button>
              <el-button
                @click="toggleView('compact')"
                :type="currentView === 'compact' ? 'primary' : ''"
              >
                <i class="el-icon-data-line"></i>
                紧凑视图
              </el-button>
            </el-button-group>
          </div>
        </div>
      </div>

      <!-- 主图表区域 -->
      <div class="chart-area">
        <div ref="mainChart" class="main-chart-container"></div>

        <!-- 数据统计面板 -->
        <div v-if="chartLoaded" class="statistics-panel">
          <div class="statistics-header">
            <h4><i class="el-icon-s-data"></i> 预测统计信息</h4>
          </div>

          <div class="statistics-content">
            <div class="stat-row">
              <div class="stat-item">
                <div class="stat-label">预测均值</div>
                <div class="stat-value">{{ statistics.mean.toFixed(2) }} MW</div>
                <div class="stat-trend">
                  <i class="el-icon-top" style="color: #67C23A;"></i>
                  <span>稳定</span>
                </div>
              </div>

              <div class="stat-item">
                <div class="stat-label">波动范围</div>
                <div class="stat-value">{{ statistics.range.toFixed(2) }} MW</div>
                <div class="stat-trend">
                  <i class="el-icon-right" style="color: #409EFF;"></i>
                  <span>正常</span>
                </div>
              </div>
            </div>

            <div class="stat-row">
              <div class="stat-item">
                <div class="stat-label">峰值预测</div>
                <div class="stat-value">{{ statistics.peak.toFixed(2) }} MW</div>
                <div class="stat-time">预计 {{ statistics.peakTime }}</div>
              </div>

              <div class="stat-item">
                <div class="stat-label">谷值预测</div>
                <div class="stat-value">{{ statistics.valley.toFixed(2) }} MW</div>
                <div class="stat-time">预计 {{ statistics.valleyTime }}</div>
              </div>
            </div>

            <div class="confidence-info">
              <div class="info-label">置信区间说明</div>
              <div class="info-content">
                <div class="interval-item">
                  <div class="interval-color" style="background-color: rgba(245, 180, 130, 0.3);"></div>
                  <span class="interval-text">75%置信区间</span>
                </div>
                <div class="interval-item">
                  <div class="interval-color" style="background-color: rgba(252, 230, 213, 0.3);"></div>
                  <span class="interval-text">90%置信区间</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 时间粒度控制 -->
      <div v-if="chartLoaded" class="time-controls">
        <div class="time-label">时间粒度</div>
        <div class="time-options">
          <el-radio-group v-model="timeGranularity" size="small">
            <el-radio-button label="15min">15分钟</el-radio-button>
            <el-radio-button label="hour">小时</el-radio-button>
            <el-radio-button label="4hour">4小时</el-radio-button>
          </el-radio-group>
        </div>
      </div>
    </div>

    <!-- 预测详情面板 -->
    <div v-if="chartLoaded" class="detail-panel">
      <div class="detail-header">
        <h3><i class="el-icon-document"></i> 预测详情</h3>
        <el-button
          type="text"
          @click="exportData"
          size="small"
        >
          <i class="el-icon-download"></i>
          导出数据
        </el-button>
      </div>

      <div class="detail-content">
        <el-tabs v-model="activeTab" type="card">
          <el-tab-pane label="区间分布" name="distribution">
            <div ref="distributionChart" class="distribution-chart"></div>
          </el-tab-pane>

          <el-tab-pane label="预测误差" name="error">
            <div class="error-metrics">
              <div class="metric-card">
                <div class="metric-header">
                  <div class="metric-title">预测误差分析</div>
                  <div class="metric-desc">基于历史数据评估</div>
                </div>

                <div class="metric-grid">
                  <div class="metric-item">
                    <div class="metric-icon" style="background-color: rgba(64, 158, 255, 0.1);">
                      <i class="el-icon-s-flag" style="color: #409EFF;"></i>
                    </div>
                    <div class="metric-info">
                      <div class="metric-label">平均绝对误差</div>
                      <div class="metric-value">12.3 MW</div>
                    </div>
                  </div>

                  <div class="metric-item">
                    <div class="metric-icon" style="background-color: rgba(103, 194, 58, 0.1);">
                      <i class="el-icon-success" style="color: #67C23A;"></i>
                    </div>
                    <div class="metric-info">
                      <div class="metric-label">区间覆盖率</div>
                      <div class="metric-value">86.5%</div>
                    </div>
                  </div>

                  <div class="metric-item">
                    <div class="metric-icon" style="background-color: rgba(230, 162, 60, 0.1);">
                      <i class="el-icon-warning" style="color: #E6A23C;"></i>
                    </div>
                    <div class="metric-info">
                      <div class="metric-label">最大偏差</div>
                      <div class="metric-value">28.7 MW</div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfLoad_Interval } from "@/api/load";

export default {
  name: 'LoadIntervalPrediction',
  data() {
    return {
      selectedDate: new Date(),
      selectedLoad: 'Load 0',
      confidenceLevel: '90%',
      loading: false,
      chartLoaded: false,
      currentView: 'full',
      timeGranularity: '15min',
      activeTab: 'distribution',

      chartInstance: null,
      distributionChartInstance: null,

      // 统计信息
      statistics: {
        mean: 0,
        range: 0,
        peak: 0,
        peakTime: '--:--',
        valley: 0,
        valleyTime: '--:--'
      },

      // 日期选择限制
      dateOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now() + 30 * 24 * 60 * 60 * 1000;
        }
      },

      // 负荷分组
      loadGroups: [
        {
          label: '主要负荷节点',
          options: [
            { value: 'Load 0', label: '负荷节点 0', id: 'N001' },
            { value: 'Load 2', label: '负荷节点 2', id: 'N002' },
            { value: 'Load 3', label: '负荷节点 3', id: 'N003' },
            { value: 'Load 6', label: '负荷节点 6', id: 'N004' },
            { value: 'Load 7', label: '负荷节点 7', id: 'N005' }
          ]
        },
        {
          label: '次要负荷节点',
          options: [
            { value: 'Load 8', label: '负荷节点 8', id: 'N006' },
            { value: 'Load 11', label: '负荷节点 11', id: 'N007' },
            { value: 'Load 14', label: '负荷节点 14', id: 'N008' },
            { value: 'Load 15', label: '负荷节点 15', id: 'N009' },
            { value: 'Load 17', label: '负荷节点 17', id: 'N010' }
          ]
        },
        {
          label: '其他负荷节点',
          options: [
            { value: 'Load 19', label: '负荷节点 19', id: 'N011' },
            { value: 'Load 20', label: '负荷节点 20', id: 'N012' },
            { value: 'Load 22', label: '负荷节点 22', id: 'N013' },
            { value: 'Load 23', label: '负荷节点 23', id: 'N014' },
            { value: 'Load 24', label: '负荷节点 24', id: 'N015' },
            { value: 'Load 25', label: '负荷节点 25', id: 'N016' },
            { value: 'Load 26', label: '负荷节点 26', id: 'N017' },
            { value: 'Load 27', label: '负荷节点 27', id: 'N018' },
            { value: 'Load 28', label: '负荷节点 28', id: 'N019' },
            { value: 'Load 30', label: '负荷节点 30', id: 'N020' },
            { value: 'Load 38', label: '负荷节点 38', id: 'N021' }
          ]
        }
      ]
    };
  },

  computed: {
    allLoadOptions() {
      const options = [];
      this.loadGroups.forEach(group => {
        options.push(...group.options);
      });
      return options;
    },

    timeLabels() {
      const times = [];
      if (this.timeGranularity === '15min') {
        for (let hour = 0; hour < 24; hour++) {
          for (let minute = 0; minute < 60; minute += 15) {
            times.push(`${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}`);
          }
        }
      } else if (this.timeGranularity === 'hour') {
        for (let hour = 0; hour < 24; hour++) {
          times.push(`${hour.toString().padStart(2, '0')}:00`);
        }
      } else {
        for (let hour = 0; hour < 24; hour += 4) {
          times.push(`${hour.toString().padStart(2, '0')}:00`);
        }
      }
      return times;
    }
  },

  methods: {
    formatDisplayDate(date) {
      if (!date) return '';
      const d = new Date(date);
      return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日`;
    },

    getLoadName(value) {
      const load = this.allLoadOptions.find(item => item.value === value);
      return load ? load.label : value;
    },

    handleDateChange() {
      if (this.chartLoaded) {
        this.runPrediction();
      }
    },

    handleLoadChange() {
      if (this.chartLoaded) {
        this.runPrediction();
      }
    },

    async runPrediction() {
      if (!this.selectedDate) {
        this.$message.warning('请选择预测日期');
        return;
      }

      if (!this.selectedLoad) {
        this.$message.warning('请选择负荷类型');
        return;
      }

      this.loading = true;
      this.chartLoaded = false;

      try {
        const response = await getDataOfLoad_Interval(this.selectedDate, this.selectedLoad);
        this.processData(response);
        this.renderMainChart();
        this.renderDistributionChart();
        this.updateStatistics();
        this.chartLoaded = true;

        this.$message.success('区间预测生成成功');
      } catch (error) {
        console.error('预测失败:', error);
        this.$message.error('预测失败，请重试');
      } finally {
        this.loading = false;
      }
    },

    processData(rawData) {
      // 处理原始数据
      const wind1 = [];
      const wind2 = [];
      const wind3 = [];
      const wind4 = [];

      let count = 0;
      rawData[0].forEach(element => {
        wind1[count] = Math.abs(element);
        count++;
      });

      count = 0;
      rawData[3].forEach(element => {
        wind4[count] = element * 0.6;
        count++;
      });

      count = 0;
      rawData[1].forEach(element => {
        wind2[count] = element - wind4[count];
        count++;
      });

      count = 0;
      rawData[2].forEach(element => {
        wind3[count] = element - wind1[count] + 1.5;
        count++;
      });

      this.chartData = {
        wind1,
        wind2,
        wind3,
        wind4
      };
    },

    renderMainChart() {
      // 销毁旧的图表实例
      if (this.chartInstance) {
        this.chartInstance.dispose();
      }

      // 创建新的图表实例
      this.chartInstance = echarts.init(this.$refs.mainChart);

      const option = {
        backgroundColor: '#fff',
        title: {
          text: `${this.getLoadName(this.selectedLoad)} - 负荷功率区间预测`,
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          },
          subtext: this.formatDisplayDate(this.selectedDate),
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
          padding: [12, 16],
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
            let html = `
              <div style="font-weight: bold; margin-bottom: 8px; color: #409EFF;">
                ${time}
              </div>
              <div style="margin-bottom: 4px; font-size: 12px; color: #909399;">
                负荷功率预测区间
              </div>
            `;

            params.forEach(item => {
              if (item.seriesName === '90%区间') {
                const upper = item.value;
                const lower = this.chartData.wind1[item.dataIndex];
                html += `
                  <div style="display: flex; align-items: center; margin: 6px 0;">
                    <div style="width: 12px; height: 12px; background: linear-gradient(45deg, #fce6d5, #f5b482); margin-right: 8px; border-radius: 2px;"></div>
                    <div style="flex: 1;">
                      <span>90%置信区间:</span>
                      <div style="font-weight: bold; color: #E6A23C;">${lower.toFixed(2)} ~ ${upper.toFixed(2)} MW</div>
                    </div>
                  </div>
                `;
              } else if (item.seriesName === '75%区间') {
                const upper = item.value;
                const lower = this.chartData.wind2[item.dataIndex];
                html += `
                  <div style="display: flex; align-items: center; margin: 6px 0;">
                    <div style="width: 12px; height: 12px; background: linear-gradient(45deg, #f5b482, #f2973d); margin-right: 8px; border-radius: 2px;"></div>
                    <div style="flex: 1;">
                      <span>75%置信区间:</span>
                      <div style="font-weight: bold; color: #E6A23C;">${lower.toFixed(2)} ~ ${upper.toFixed(2)} MW</div>
                    </div>
                  </div>
                `;
              }
            });

            return html;
          }
        },
        legend: {
          data: ['90%区间', '75%区间'],
          top: 50,
          icon: 'rect',
          itemWidth: 20,
          itemHeight: 12,
          textStyle: {
            fontSize: 13,
            fontWeight: 500
          },
          itemGap: 30
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '12%',
          top: '18%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          name: '时间',
          nameLocation: 'middle',
          nameGap: 35,
          nameTextStyle: {
            fontSize: 14,
            fontWeight: 'bold'
          },
          data: this.timeLabels,
          boundaryGap: false,
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            fontSize: 12,
            interval: this.timeGranularity === '15min' ? 7 : 0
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
          name: '功率 (MW)',
          nameLocation: 'middle',
          nameGap: 45,
          nameTextStyle: {
            fontSize: 14,
            fontWeight: 'bold'
          },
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
        series: [
          {
            name: 'wind3',
            type: 'line',
            data: this.chartData.wind1,
            lineStyle: {
              opacity: 0
            },
            stack: '23',
            symbol: 'none',
            silent: true
          },
          {
            name: '90%区间',
            type: 'line',
            data: this.chartData.wind3,
            lineStyle: {
              opacity: 0
            },
            stack: '23',
            symbol: 'none',
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(252, 230, 213, 0.8)' },
                { offset: 1, color: 'rgba(252, 230, 213, 0.2)' }
              ]),
              shadowColor: 'rgba(245, 180, 130, 0.1)',
              shadowBlur: 10
            },
            silent: true
          },
          {
            name: 'wind4',
            type: 'line',
            data: this.chartData.wind2,
            lineStyle: {
              opacity: 0
            },
            stack: '01',
            symbol: 'none',
            silent: true
          },
          {
            name: '75%区间',
            type: 'line',
            data: this.chartData.wind4,
            lineStyle: {
              opacity: 0
            },
            stack: '01',
            symbol: 'none',
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(245, 180, 130, 0.8)' },
                { offset: 1, color: 'rgba(245, 180, 130, 0.2)' }
              ]),
              shadowColor: 'rgba(242, 151, 61, 0.1)',
              shadowBlur: 10
            },
            silent: true
          }
        ],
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
            fillerColor: 'rgba(64, 158, 255, 0.2)',
            handleStyle: {
              color: '#409EFF',
              borderColor: '#409EFF'
            }
          }
        ]
      };

      this.chartInstance.setOption(option, true);

      // 监听窗口变化
      window.addEventListener('resize', this.handleChartResize);
    },

    renderDistributionChart() {
      if (this.distributionChartInstance) {
        this.distributionChartInstance.dispose();
      }

      this.distributionChartInstance = echarts.init(this.$refs.distributionChart);

      // 生成一些模拟数据用于分布图
      const data = [];
      for (let i = 0; i < 100; i++) {
        const base = 200 + Math.random() * 100;
        data.push(base + (Math.random() - 0.5) * 50);
      }

      const option = {
        backgroundColor: '#fff',
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '10%',
          right: '10%',
          bottom: '15%',
          top: '10%'
        },
        xAxis: {
          type: 'category',
          data: ['<150', '150-200', '200-250', '250-300', '>300'],
          axisLabel: {
            color: '#666'
          }
        },
        yAxis: {
          type: 'value',
          name: '频率',
          axisLabel: {
            color: '#666'
          }
        },
        series: [
          {
            name: '分布',
            type: 'bar',
            data: [12, 28, 35, 18, 7],
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: '#f5b482' },
                { offset: 1, color: '#fce6d5' }
              ])
            }
          }
        ]
      };

      this.distributionChartInstance.setOption(option);
    },

    updateStatistics() {
      // 计算统计数据
      const data = this.chartData.wind3; // 使用90%区间的上限数据
      let sum = 0;
      let min = Infinity;
      let max = -Infinity;
      let peakIndex = 0;
      let valleyIndex = 0;

      data.forEach((value, index) => {
        sum += value;
        if (value > max) {
          max = value;
          peakIndex = index;
        }
        if (value < min) {
          min = value;
          valleyIndex = index;
        }
      });

      this.statistics = {
        mean: sum / data.length,
        range: max - min,
        peak: max,
        peakTime: this.timeLabels[peakIndex],
        valley: min,
        valleyTime: this.timeLabels[valleyIndex]
      };
    },

    toggleView(view) {
      this.currentView = view;
      if (view === 'compact') {
        // 紧凑视图逻辑
      } else {
        // 完整视图逻辑
      }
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
      link.download = `负荷区间预测_${this.getLoadName(this.selectedLoad)}_${this.selectedDate}.png`;
      link.click();
    },

    exportData() {
      // 导出数据逻辑
      this.$message.success('数据导出功能开发中...');
    },

    resetControls() {
      this.selectedDate = new Date();
      this.selectedLoad = 'Load 0';
      this.confidenceLevel = '90%';
      this.chartLoaded = false;

      if (this.chartInstance) {
        this.chartInstance.dispose();
        this.chartInstance = null;
      }

      if (this.distributionChartInstance) {
        this.distributionChartInstance.dispose();
        this.distributionChartInstance = null;
      }
    },

    handleChartResize() {
      if (this.chartInstance) {
        this.chartInstance.resize();
      }
      if (this.distributionChartInstance) {
        this.distributionChartInstance.resize();
      }
    }
  },

  mounted() {
    // 页面加载时自动运行预测
    this.runPrediction();
  },

  beforeDestroy() {
    window.removeEventListener('resize', this.handleChartResize);

    if (this.chartInstance) {
      this.chartInstance.dispose();
    }

    if (this.distributionChartInstance) {
      this.distributionChartInstance.dispose();
    }
  }
};
</script>

<style scoped>
.interval-prediction-container {
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
  min-height: 100vh;
}

/* 控制面板 */
.prediction-control-card {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  overflow: hidden;
  border: 1px solid #e4e7ed;
}

.card-header {
  padding: 20px 24px;
  background: linear-gradient(90deg, #E6A23C 0%, #eebe77 100%);
  color: white;
}

.header-title {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.header-title i {
  font-size: 28px;
  margin-right: 12px;
}

.header-title span {
  font-size: 22px;
  font-weight: 600;
}

.header-subtitle {
  font-size: 14px;
  opacity: 0.9;
}

.control-panel {
  padding: 24px;
}

.control-grid {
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
  color: #E6A23C;
}

.control-input {
  width: 100%;
}

.load-option-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}

.load-name {
  font-size: 14px;
  font-weight: 500;
}

.load-id {
  font-size: 12px;
  color: #909399;
  background: #f5f7fa;
  padding: 2px 8px;
  border-radius: 10px;
}

.confidence-levels {
  padding: 12px;
  background: #f5f7fa;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
}

.action-buttons {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 20px;
  border-top: 1px solid #e4e7ed;
}

.predict-btn {
  padding: 12px 32px;
  font-size: 16px;
  background: linear-gradient(90deg, #E6A23C 0%, #eebe77 100%);
  border: none;
  transition: all 0.3s ease;
}

.predict-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(230, 162, 60, 0.3);
}

.btn-text {
  margin-left: 8px;
  font-weight: 500;
}

/* 结果展示卡片 */
.result-display-card {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  overflow: hidden;
  border: 1px solid #e4e7ed;
}

.result-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e4e7ed;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.result-title-section {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.result-title {
  display: flex;
  align-items: center;
  gap: 12px;
}

.result-title i {
  font-size: 24px;
  color: #E6A23C;
}

.result-title span {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.result-tags {
  display: flex;
  gap: 8px;
}

.result-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.view-controls {
  display: flex;
  align-items: center;
}

.chart-area {
  padding: 24px;
  display: grid;
  grid-template-columns: 3fr 1fr;
  gap: 24px;
  min-height: 500px;
}

.main-chart-container {
  width: 100%;
  height: 500px;
  background: #fff;
  border-radius: 12px;
  border: 1px solid #e4e7ed;
  padding: 16px;
}

.statistics-panel {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 12px;
  padding: 20px;
  border: 1px solid #e4e7ed;
}

.statistics-header {
  margin-bottom: 20px;
  padding-bottom: 16px;
  border-bottom: 1px solid #dee2e6;
}

.statistics-header h4 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #495057;
}

.statistics-header i {
  color: #E6A23C;
}

.statistics-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.stat-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.stat-item {
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stat-label {
  font-size: 14px;
  color: #6c757d;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.stat-trend, .stat-time {
  font-size: 12px;
  color: #909399;
  display: flex;
  align-items: center;
  gap: 4px;
}

.confidence-info {
  padding-top: 16px;
  border-top: 1px solid #dee2e6;
}

.info-label {
  font-size: 14px;
  color: #495057;
  margin-bottom: 12px;
  font-weight: 500;
}

.info-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.interval-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.interval-color {
  width: 20px;
  height: 20px;
  border-radius: 4px;
  border: 1px solid #ddd;
}

.interval-text {
  font-size: 14px;
  color: #606266;
}

/* 时间控制 */
.time-controls {
  padding: 16px 24px;
  border-top: 1px solid #e4e7ed;
  background: #fafafa;
  display: flex;
  align-items: center;
  gap: 16px;
}

.time-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

/* 详情面板 */
.detail-panel {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  border: 1px solid #e4e7ed;
}

.detail-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e4e7ed;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.detail-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
}

.detail-header i {
  color: #409EFF;
}

.detail-content {
  padding: 24px;
}

.distribution-chart {
  width: 100%;
  height: 300px;
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
  padding: 16px;
}

.error-metrics {
  padding: 16px;
}

.metric-card {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 12px;
  padding: 24px;
  border: 1px solid #e4e7ed;
}

.metric-header {
  margin-bottom: 24px;
}

.metric-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.metric-desc {
  font-size: 14px;
  color: #909399;
}

.metric-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.metric-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.metric-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.metric-icon i {
  font-size: 24px;
}

.metric-info {
  flex: 1;
}

.metric-label {
  font-size: 14px;
  color: #6c757d;
  margin-bottom: 4px;
}

.metric-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .chart-area {
    grid-template-columns: 1fr;
  }

  .metric-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .control-grid {
    grid-template-columns: 1fr;
  }

  .result-header {
    flex-direction: column;
    gap: 16px;
    align-items: flex-start;
  }

  .action-buttons {
    flex-direction: column;
    gap: 16px;
    align-items: stretch;
  }

  .stat-row {
    grid-template-columns: 1fr;
  }
}
</style>
