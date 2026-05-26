<template>
  <div class="wind-point-prediction">
    <!-- 页面标题和控制面板 -->
    <div class="prediction-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-wind-power"></i>
          <h1>风电功率点预测平台</h1>
          <span class="status-badge">
            <i class="el-icon-s-opportunity"></i>
            预测分析
          </span>
        </div>
        <div class="header-description">
          <p>基于历史数据和机器学习模型的风电功率点预测分析系统</p>
        </div>
      </div>
    </div>

    <!-- 预测控制面板 -->
    <div class="control-panel">
      <div class="panel-content">
        <div class="control-row">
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
            >
              <template #prefix>
                <i class="el-icon-calendar"></i>
              </template>
            </el-date-picker>
          </div>

          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-set-up"></i>
              <span>风机选择</span>
            </div>
            <div class="turbine-selection">
              <div class="turbine-cards">
                <div
                  v-for="turbine in turbineOptions"
                  :key="turbine.value"
                  class="turbine-card"
                  :class="{ active: selectedTurbine === turbine.value }"
                  @click="selectTurbine(turbine.value)"
                >
                  <div class="turbine-icon">
                    <i class="el-icon-wind-power"></i>
                  </div>
                  <div class="turbine-info">
                    <div class="turbine-name">{{ turbine.label }}</div>
                    <div class="turbine-status">
                      <span class="status-indicator active"></span>
                      <span class="status-text">正常运行</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-magic-stick"></i>
              <span>预测选项</span>
            </div>
            <div class="prediction-options">
              <el-radio-group v-model="predictionMode" size="medium">
                <el-radio-button label="point">点预测</el-radio-button>
                <el-radio-button label="interval">区间预测</el-radio-button>
              </el-radio-group>
              <div class="additional-options">
                <el-checkbox v-model="showConfidence" @change="updateChart">显示置信区间</el-checkbox>
                <el-checkbox v-model="showHistorical" @change="updateChart">显示历史对比</el-checkbox>
              </div>
            </div>
          </div>
        </div>

        <div class="control-actions">
          <el-button
            type="primary"
            icon="el-icon-magic-stick"
            @click="runPrediction"
            :loading="loading"
            size="medium"
            class="predict-btn"
          >
            <span class="btn-text">开始预测</span>
          </el-button>

          <div class="action-buttons">
            <el-button-group>
              <el-button
                icon="el-icon-download"
                @click="exportChart"
                :disabled="!chartLoaded"
                size="medium"
              >
                导出图表
              </el-button>
              <el-button
                icon="el-icon-refresh"
                @click="resetControls"
                size="medium"
              >
                重置
              </el-button>
              <el-button
                icon="el-icon-full-screen"
                @click="toggleFullScreen"
                size="medium"
              >
                全屏
              </el-button>
            </el-button-group>
          </div>
        </div>
      </div>
    </div>

    <!-- 预测结果展示区 -->
    <div class="prediction-results">
      <div class="results-header">
        <div class="results-title-section">
          <div class="results-title">
            <i class="el-icon-trend-charts"></i>
            <h2>风电功率点预测结果</h2>
            <div class="results-tags">
              <el-tag v-if="selectedDate" type="primary" size="small">
                {{ formatDate(selectedDate) }}
              </el-tag>
              <el-tag v-if="selectedTurbine" type="success" size="small">
                {{ selectedTurbine }}
              </el-tag>
              <el-tag type="warning" size="small">
                {{ predictionMode === 'point' ? '点预测' : '区间预测' }}
              </el-tag>
            </div>
          </div>
          <div class="results-description">
            <p>预测结果展示，绿色曲线为预测值，蓝色曲线为实际值</p>
          </div>
        </div>

        <div class="results-controls">
          <el-select
            v-model="timeGranularity"
            placeholder="时间粒度"
            size="small"
            @change="updateChart"
          >
            <el-option label="15分钟" value="15min"></el-option>
            <el-option label="1小时" value="1hour"></el-option>
            <el-option label="4小时" value="4hour"></el-option>
          </el-select>

          <el-button-group class="view-controls">
            <el-button
              size="small"
              :type="viewMode === 'full' ? 'primary' : ''"
              @click="viewMode = 'full'"
            >
              完整视图
            </el-button>
            <el-button
              size="small"
              :type="viewMode === 'split' ? 'primary' : ''"
              @click="viewMode = 'split'"
            >
              对比视图
            </el-button>
            <el-button
              size="small"
              :type="viewMode === 'zoom' ? 'primary' : ''"
              @click="viewMode = 'zoom'"
            >
              缩放视图
            </el-button>
          </el-button-group>
        </div>
      </div>

      <!-- 主图表区域 -->
      <div class="main-chart-area">
        <div class="chart-container">
          <div ref="mainChart" class="main-chart"></div>

          <!-- 图表工具栏 -->
          <div class="chart-toolbar">
            <div class="toolbar-left">
              <el-button-group size="mini">
                <el-button @click="zoomChart('in')">
                  <i class="el-icon-zoom-in"></i>
                </el-button>
                <el-button @click="zoomChart('out')">
                  <i class="el-icon-zoom-out"></i>
                </el-button>
                <el-button @click="resetZoom">
                  <i class="el-icon-refresh"></i>
                </el-button>
              </el-button-group>
            </div>
            <div class="toolbar-right">
              <span class="chart-info">
                <i class="el-icon-info"></i>
                数据点数: {{ dataPoints }}
              </span>
            </div>
          </div>
        </div>

        <!-- 侧边统计面板 -->
        <div class="statistics-panel">
          <div class="stats-header">
            <h3><i class="el-icon-s-data"></i> 预测性能指标</h3>
          </div>

          <div class="performance-stats">
            <div class="stat-item">
              <div class="stat-icon" style="background-color: rgba(103, 194, 58, 0.1);">
                <i class="el-icon-success" style="color: #67C23A;"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ performance.accuracy }}%</div>
                <div class="stat-label">预测准确率</div>
                <div class="stat-trend up">+2.1%</div>
              </div>
            </div>

            <div class="stat-item">
              <div class="stat-icon" style="background-color: rgba(64, 158, 255, 0.1);">
                <i class="el-icon-s-flag" style="color: #409EFF;"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ performance.mae }} MW</div>
                <div class="stat-label">平均绝对误差</div>
                <div class="stat-trend down">-0.8%</div>
              </div>
            </div>

            <div class="stat-item">
              <div class="stat-icon" style="background-color: rgba(230, 162, 60, 0.1);">
                <i class="el-icon-warning" style="color: #E6A23C;"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ performance.rmse }} MW</div>
                <div class="stat-label">均方根误差</div>
                <div class="stat-trend neutral">±0.0%</div>
              </div>
            </div>

            <div class="stat-item">
              <div class="stat-icon" style="background-color: rgba(144, 147, 153, 0.1);">
                <i class="el-icon-time" style="color: #909399;"></i>
              </div>
              <div class="stat-content">
                <div class="stat-value">{{ performance.maxError }} MW</div>
                <div class="stat-label">最大误差</div>
                <div class="stat-time">{{ performance.maxErrorTime }}</div>
              </div>
            </div>
          </div>

          <!-- 误差分布 -->
          <div class="error-distribution">
            <div class="distribution-header">
              <h4><i class="el-icon-pie-chart"></i> 误差分布</h4>
            </div>
            <div class="distribution-bars">
              <div class="bar-item">
                <div class="bar-label">高误差</div>
                <div class="bar-container">
                  <div class="bar-fill high" :style="{ width: '15%' }"></div>
                </div>
                <div class="bar-value">15%</div>
              </div>
              <div class="bar-item">
                <div class="bar-label">中误差</div>
                <div class="bar-container">
                  <div class="bar-fill medium" :style="{ width: '35%' }"></div>
                </div>
                <div class="bar-value">35%</div>
              </div>
              <div class="bar-item">
                <div class="bar-label">低误差</div>
                <div class="bar-container">
                  <div class="bar-fill low" :style="{ width: '50%' }"></div>
                </div>
                <div class="bar-value">50%</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 时间轴控制 -->
      <div class="time-controls">
        <div class="time-slider">
          <div class="slider-label">时间范围</div>
          <div class="slider-container">
            <el-slider
              v-model="timeRange"
              :min="0"
              :max="100"
              :step="1"
              @input="updateTimeRange"
              show-stops
            ></el-slider>
          </div>
          <div class="slider-values">
            <span>{{ timeLabels[0] }}</span>
            <span>{{ timeLabels[Math.floor(timeLabels.length / 2)] }}</span>
            <span>{{ timeLabels[timeLabels.length - 1] }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 详细数据表格 -->
    <div class="data-table-panel">
      <div class="table-header">
        <h3><i class="el-icon-s-grid"></i> 预测详细数据</h3>
        <div class="table-controls">
          <el-button
            icon="el-icon-download"
            size="small"
            @click="exportData"
          >
            导出数据
          </el-button>
          <el-button
            icon="el-icon-printer"
            size="small"
            @click="printData"
          >
            打印
          </el-button>
        </div>
      </div>

      <div class="table-container">
        <el-table
          :data="tableData"
          border
          stripe
          height="300"
          style="width: 100%"
          v-loading="tableLoading"
        >
          <el-table-column
            prop="time"
            label="时间"
            width="120"
            sortable
            fixed
          ></el-table-column>
          <el-table-column
            prop="predicted"
            label="预测功率 (MW)"
            width="140"
            sortable
          >
            <template slot-scope="scope">
              <span :class="getValueClass(scope.row.predicted)">
                {{ scope.row.predicted.toFixed(2) }}
              </span>
            </template>
          </el-table-column>
          <el-table-column
            prop="actual"
            label="实际功率 (MW)"
            width="140"
            sortable
          >
            <template slot-scope="scope">
              <span :class="getValueClass(scope.row.actual)">
                {{ scope.row.actual.toFixed(2) }}
              </span>
            </template>
          </el-table-column>
          <el-table-column
            prop="error"
            label="误差 (MW)"
            width="120"
            sortable
          >
            <template slot-scope="scope">
              <span :class="getErrorClass(scope.row.error)">
                {{ scope.row.error.toFixed(2) }}
              </span>
            </template>
          </el-table-column>
          <el-table-column
            prop="errorPercent"
            label="误差率"
            width="100"
            sortable
          >
            <template slot-scope="scope">
              <span :class="getErrorClass(scope.row.errorPercent)">
                {{ (scope.row.errorPercent * 100).toFixed(1) }}%
              </span>
            </template>
          </el-table-column>
          <el-table-column
            prop="status"
            label="状态"
            width="100"
            sortable
          >
            <template slot-scope="scope">
              <el-tag :type="getStatusType(scope.row.status)" size="small">
                {{ scope.row.status }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfWindPoint } from "@/api/wind";

export default {
  name: 'WindPointPrediction',
  data() {
    return {
      selectedDate: new Date(),
      selectedTurbine: 'Wind 1',
      predictionMode: 'point',
      loading: false,
      chartLoaded: false,
      tableLoading: false,

      // 图表设置
      timeGranularity: '15min',
      viewMode: 'full',
      timeRange: [0, 100],

      // 显示选项
      showConfidence: false,
      showHistorical: false,

      // 图表实例
      chartInstance: null,

      // 数据存储
      chartData: {
        predicted: [],
        actual: [],
        wind1: [],
        wind2: [],
        wind3: [],
        wind4: [],
        wind5: [],
        wind6: []
      },

      // 性能指标
      performance: {
        accuracy: 94.2,
        mae: 8.5,
        rmse: 12.3,
        maxError: 25.8,
        maxErrorTime: '14:30'
      },

      // 表格数据
      tableData: [],
      dataPoints: 0,

      // 风机选项
      turbineOptions: [
        {
          value: 'Wind 1',
          label: '风机1号',
          capacity: '2.5MW',
          status: 'active'
        },
        {
          value: 'Wind 2',
          label: '风机2号',
          capacity: '2.5MW',
          status: 'active'
        }
      ],

      // 日期选项
      dateOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now() + 30 * 24 * 60 * 60 * 1000;
        }
      }
    };
  },

  computed: {
    timeLabels() {
      return this.generateTimeArray();
    }
  },

  methods: {
    formatDate(date) {
      if (!date) return '';
      const d = new Date(date);
      return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日`;
    },

    generateTimeArray() {
      const times = [];
      let hours = 0;
      let minutes = 0;

      while (hours < 24) {
        for (minutes = 0; minutes <= 45; minutes += 15) {
          const time = `${hours.toString().padStart(2, '0')}:${minutes.toString().padStart(2, '0')}`;
          times.push(time);
        }
        hours++;
      }

      return times;
    },

    selectTurbine(turbine) {
      this.selectedTurbine = turbine;
      if (this.chartLoaded) {
        this.runPrediction();
      }
    },

    async runPrediction() {
      if (!this.selectedDate) {
        this.$message.warning('请选择预测日期');
        return;
      }

      this.loading = true;
      this.chartLoaded = false;
      this.tableLoading = true;

      try {
        const response = await getDataOfWindPoint();
        this.processData(response);
        this.renderChart();
        this.updateTableData();
        this.calculatePerformance();
        this.chartLoaded = true;

        this.$message.success('预测完成');
      } catch (error) {
        console.error('预测失败:', error);
        this.$message.error('预测失败，请重试');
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

      let count = 0;

      // 根据选择的风机处理数据
      if (this.selectedTurbine === 'Wind 1') {
        data[2].forEach(element => {
          this.chartData.wind3[count] = element;
          count++;
        });

        count = 0;
        data[3].forEach(element => {
          this.chartData.wind4[count] = element;
          count++;
        });

        count = 0;
        data[0].forEach((element, index) => {
          this.chartData.wind1[count] = element - this.chartData.wind4[index];
          count++;
        });

        count = 0;
        data[1].forEach((element, index) => {
          this.chartData.wind2[count] = element - this.chartData.wind3[index];
          count++;
        });

        count = 0;
        data[4].forEach(element => {
          this.chartData.wind5[count] = element;
          count++;
        });

        count = 0;
        data[5].forEach(element => {
          this.chartData.wind6[count] = element;
          count++;
        });

        // 设置预测值和实际值
        this.chartData.predicted = this.chartData.wind5;
        this.chartData.actual = this.chartData.wind3;

      } else if (this.selectedTurbine === 'Wind 2') {
        data[0].forEach(element => {
          this.chartData.wind1[count] = element;
          count++;
        });

        count = 0;
        data[1].forEach(element => {
          this.chartData.wind2[count] = element;
          count++;
        });

        count = 0;
        data[2].forEach(element => {
          this.chartData.wind3[count] = element;
          count++;
        });

        count = 0;
        data[3].forEach(element => {
          this.chartData.wind4[count] = element;
          count++;
        });

        count = 0;
        data[4].forEach(element => {
          this.chartData.wind5[count] = element;
          count++;
        });

        // 设置预测值和实际值
        this.chartData.predicted = this.chartData.wind5;
        this.chartData.actual = this.chartData.wind3;
      }

      this.dataPoints = this.chartData.predicted.length;
    },

    renderChart() {
      if (this.chartInstance) {
        this.chartInstance.dispose();
      }

      this.chartInstance = echarts.init(this.$refs.mainChart);

      // 准备系列数据
      const series = [
        {
          name: '点预测',
          type: 'line',
          data: this.chartData.predicted,
          smooth: true,
          symbol: this.showConfidence ? 'circle' : 'none',
          symbolSize: 4,
          lineStyle: {
            width: 3,
            color: '#67C23A'
          },
          itemStyle: {
            color: '#67C23A'
          },
          areaStyle: this.showConfidence ? {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: 'rgba(103, 194, 58, 0.3)' },
              { offset: 1, color: 'rgba(103, 194, 58, 0.1)' }
            ])
          } : undefined
        },
        {
          name: '真实值',
          type: 'line',
          data: this.chartData.actual,
          smooth: true,
          symbol: this.showConfidence ? 'circle' : 'none',
          symbolSize: 4,
          lineStyle: {
            width: 3,
            color: '#409EFF'
          },
          itemStyle: {
            color: '#409EFF'
          },
          areaStyle: this.showConfidence ? {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
              { offset: 1, color: 'rgba(64, 158, 255, 0.1)' }
            ])
          } : undefined
        }
      ];

      // 如果显示置信区间，添加区间系列
      if (this.showConfidence) {
        const upperBound = this.chartData.predicted.map(value => value * 1.1);
        const lowerBound = this.chartData.predicted.map(value => value * 0.9);

        series.push({
          name: '置信区间',
          type: 'line',
          data: upperBound,
          lineStyle: {
            opacity: 0
          },
          stack: 'confidence',
          symbol: 'none',
          areaStyle: {
            color: 'rgba(103, 194, 58, 0.2)'
          }
        });

        series.push({
          name: '置信区间',
          type: 'line',
          data: lowerBound,
          lineStyle: {
            opacity: 0
          },
          stack: 'confidence',
          symbol: 'none',
          areaStyle: {
            color: 'rgba(103, 194, 58, 0.2)'
          }
        });
      }

      const option = {
        backgroundColor: '#fff',
        title: {
          text: '风电功率点预测结果',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          },
          subtext: `${this.selectedTurbine} - ${this.formatDate(this.selectedDate)}`,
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
            let html = `<div style="font-weight: bold; margin-bottom: 8px; color: #409EFF;">${params[0].axisValue}</div>`;
            params.forEach(item => {
              if (item.seriesName !== '置信区间') {
                const value = item.value !== undefined ? item.value.toFixed(2) : '--';
                html += `
                  <div style="display: flex; align-items: center; margin: 4px 0;">
                    <span style="display: inline-block; width: 10px; height: 10px; background: ${item.color}; margin-right: 5px; border-radius: 2px;"></span>
                    <span style="flex: 1;">${item.seriesName}:</span>
                    <span style="font-weight: bold;">${value} MW</span>
                  </div>
                `;
              }
            });
            return html;
          }
        },
        legend: {
          data: ['点预测', '真实值', ...(this.showConfidence ? ['置信区间'] : [])],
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
          name: '时间',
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
            start: this.timeRange[0],
            end: this.timeRange[1]
          },
          {
            show: true,
            type: 'slider',
            top: '90%',
            start: this.timeRange[0],
            end: this.timeRange[1],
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
      window.addEventListener('resize', this.handleResize);
    },

    updateTableData() {
      this.tableData = this.timeLabels.map((time, index) => {
        const predicted = this.chartData.predicted[index] || 0;
        const actual = this.chartData.actual[index] || 0;
        const error = predicted - actual;
        const errorPercent = actual !== 0 ? error / actual : 0;

        let status = '正常';
        if (Math.abs(errorPercent) > 0.2) {
          status = '高误差';
        } else if (Math.abs(errorPercent) > 0.1) {
          status = '中误差';
        }

        return {
          time,
          predicted,
          actual,
          error,
          errorPercent,
          status
        };
      });
    },

    calculatePerformance() {
      if (this.chartData.predicted.length === 0) return;

      // 计算平均绝对误差
      let totalError = 0;
      let totalSquaredError = 0;
      let maxError = 0;
      let maxErrorIndex = 0;

      this.tableData.forEach((row, index) => {
        const absError = Math.abs(row.error);
        totalError += absError;
        totalSquaredError += Math.pow(row.error, 2);

        if (absError > maxError) {
          maxError = absError;
          maxErrorIndex = index;
        }
      });

      this.performance.mae = (totalError / this.tableData.length).toFixed(1);
      this.performance.rmse = Math.sqrt(totalSquaredError / this.tableData.length).toFixed(1);
      this.performance.maxError = maxError.toFixed(1);
      this.performance.maxErrorTime = this.timeLabels[maxErrorIndex];
    },

    updateChart() {
      if (this.chartLoaded) {
        this.renderChart();
      }
    },

    updateTimeRange(value) {
      this.timeRange = value;
      if (this.chartInstance) {
        this.chartInstance.dispatchAction({
          type: 'dataZoom',
          start: value[0],
          end: value[1]
        });
      }
    },

    zoomChart(direction) {
      if (!this.chartInstance) return;

      const option = this.chartInstance.getOption();
      const dataZoom = option.dataZoom[1];
      let start = dataZoom.start || 0;
      let end = dataZoom.end || 100;
      const range = end - start;

      if (direction === 'in') {
        // 缩小范围
        const zoomFactor = 0.2;
        const newRange = range * (1 - zoomFactor);
        const center = (start + end) / 2;
        start = Math.max(0, center - newRange / 2);
        end = Math.min(100, center + newRange / 2);
      } else {
        // 放大范围
        const zoomFactor = 0.2;
        const newRange = Math.min(100, range * (1 + zoomFactor));
        const center = (start + end) / 2;
        start = Math.max(0, center - newRange / 2);
        end = Math.min(100, center + newRange / 2);
      }

      this.timeRange = [start, end];
      this.chartInstance.dispatchAction({
        type: 'dataZoom',
        start: start,
        end: end
      });
    },

    resetZoom() {
      this.timeRange = [0, 100];
      if (this.chartInstance) {
        this.chartInstance.dispatchAction({
          type: 'dataZoom',
          start: 0,
          end: 100
        });
      }
    },

    getValueClass(value) {
      if (value > 200) return 'value-high';
      if (value > 100) return 'value-medium';
      return 'value-low';
    },

    getErrorClass(error) {
      const absError = Math.abs(error);
      if (absError > 20) return 'error-high';
      if (absError > 10) return 'error-medium';
      return 'error-low';
    },

    getStatusType(status) {
      switch (status) {
        case '正常': return 'success';
        case '中误差': return 'warning';
        case '高误差': return 'danger';
        default: return 'info';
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
      link.download = `风电功率预测_${this.selectedTurbine}_${this.formatDate(this.selectedDate)}.png`;
      link.click();
    },

    exportData() {
      // 导出数据逻辑
      this.$message.success('数据导出功能开发中...');
    },

    printData() {
      // 打印功能
      window.print();
    },

    toggleFullScreen() {
      // 全屏功能
      this.$message.info('全屏功能开发中...');
    },

    resetControls() {
      this.selectedDate = new Date();
      this.selectedTurbine = 'Wind 1';
      this.predictionMode = 'point';
      this.showConfidence = false;
      this.showHistorical = false;
      this.timeRange = [0, 100];
      this.chartLoaded = false;
      this.tableData = [];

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
    // 页面加载时自动运行预测
    this.runPrediction();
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
.wind-point-prediction {
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
  min-height: 100vh;
}

/* 页面头部 */
.prediction-header {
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
  color: #409EFF;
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
  background-color: rgba(103, 194, 58, 0.1);
  color: #67C23A;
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

.control-row {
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
  color: #409EFF;
}

.control-input {
  width: 100%;
}

.turbine-selection {
  padding: 12px;
  background: #f5f7fa;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
}

.turbine-cards {
  display: flex;
  gap: 12px;
}

.turbine-card {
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

.turbine-card:hover {
  border-color: #409EFF;
  transform: translateY(-2px);
}

.turbine-card.active {
  border-color: #409EFF;
  background-color: rgba(64, 158, 255, 0.05);
}

.turbine-icon {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  background: linear-gradient(135deg, #409EFF 0%, #66b1ff 100%);
  display: flex;
  align-items: center;
  justify-content: center;
}

.turbine-icon i {
  font-size: 20px;
  color: white;
}

.turbine-info {
  flex: 1;
}

.turbine-name {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.turbine-status {
  display: flex;
  align-items: center;
  gap: 6px;
}

.status-indicator {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background-color: #67C23A;
}

.status-indicator.active {
  background-color: #67C23A;
}

.status-text {
  font-size: 12px;
  color: #909399;
}

.prediction-options {
  padding: 12px;
  background: #f5f7fa;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
}

.additional-options {
  margin-top: 12px;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.control-actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 20px;
  border-top: 1px solid #e4e7ed;
}

.predict-btn {
  padding: 12px 32px;
  font-size: 16px;
  background: linear-gradient(90deg, #67C23A 0%, #85ce61 100%);
  border: none;
  transition: all 0.3s ease;
}

.predict-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(103, 194, 58, 0.3);
}

.btn-text {
  margin-left: 8px;
  font-weight: 500;
}

.action-buttons {
  display: flex;
  gap: 8px;
}

/* 预测结果区域 */
.prediction-results {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  overflow: hidden;
}

.results-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e4e7ed;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.results-title-section {
  flex: 1;
}

.results-title {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.results-title i {
  font-size: 24px;
  color: #409EFF;
}

.results-title h2 {
  margin: 0;
  font-size: 18px;
  color: #303133;
  font-weight: 600;
}

.results-tags {
  display: flex;
  gap: 8px;
  margin-left: 12px;
}

.results-description p {
  margin: 0;
  color: #606266;
  font-size: 14px;
}

.results-controls {
  display: flex;
  align-items: center;
  gap: 16px;
}

.view-controls {
  margin-left: 16px;
}

/* 主图表区域 */
.main-chart-area {
  padding: 24px;
  display: grid;
  grid-template-columns: 3fr 1fr;
  gap: 24px;
}

.chart-container {
  background: #fff;
  border-radius: 12px;
  border: 1px solid #e4e7ed;
  overflow: hidden;
  position: relative;
}

.main-chart {
  width: 100%;
  height: 500px;
  padding: 16px;
}

.chart-toolbar {
  padding: 12px 16px;
  background: #fafafa;
  border-top: 1px solid #e4e7ed;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chart-info {
  display: flex;
  align-items: center;
  gap: 6px;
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
  color: #409EFF;
}

.performance-stats {
  display: flex;
  flex-direction: column;
  gap: 16px;
  margin-bottom: 24px;
}

.stat-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 4px;
}

.stat-trend {
  font-size: 11px;
  font-weight: 500;
}

.stat-trend.up {
  color: #67C23A;
  display: flex;
  align-items: center;
  gap: 4px;
}

.stat-trend.down {
  color: #F56C6C;
  display: flex;
  align-items: center;
  gap: 4px;
}

.stat-trend.neutral {
  color: #909399;
  display: flex;
  align-items: center;
  gap: 4px;
}

.stat-time {
  font-size: 11px;
  color: #909399;
}

/* 误差分布 */
.error-distribution {
  padding-top: 20px;
  border-top: 1px solid #dee2e6;
}

.distribution-header {
  margin-bottom: 16px;
}

.distribution-header h4 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #495057;
  font-size: 15px;
}

.distribution-header i {
  color: #E6A23C;
}

.distribution-bars {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.bar-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.bar-label {
  font-size: 12px;
  color: #606266;
  min-width: 50px;
}

.bar-container {
  flex: 1;
  height: 8px;
  background: #e4e7ed;
  border-radius: 4px;
  overflow: hidden;
}

.bar-fill {
  height: 100%;
  border-radius: 4px;
  transition: width 0.5s ease;
}

.bar-fill.high {
  background: linear-gradient(90deg, #F56C6C 0%, #f89f9f 100%);
}

.bar-fill.medium {
  background: linear-gradient(90deg, #E6A23C 0%, #f0c78a 100%);
}

.bar-fill.low {
  background: linear-gradient(90deg, #67C23A 0%, #95d475 100%);
}

.bar-value {
  font-size: 12px;
  font-weight: 500;
  color: #303133;
  min-width: 30px;
}

/* 时间控制 */
.time-controls {
  padding: 16px 24px;
  border-top: 1px solid #e4e7ed;
  background: #fafafa;
}

.time-slider {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.slider-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.slider-values {
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
}

.slider-values span {
  font-size: 11px;
  color: #909399;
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

.table-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
}

.table-header i {
  color: #409EFF;
}

.table-controls {
  display: flex;
  gap: 8px;
}

.table-container {
  padding: 24px;
}

/* 数值样式 */
.value-high {
  color: #F56C6C;
  font-weight: 500;
}

.value-medium {
  color: #E6A23C;
  font-weight: 500;
}

.value-low {
  color: #67C23A;
  font-weight: 500;
}

.error-high {
  color: #F56C6C;
  font-weight: 500;
}

.error-medium {
  color: #E6A23C;
  font-weight: 500;
}

.error-low {
  color: #67C23A;
  font-weight: 500;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .main-chart-area {
    grid-template-columns: 1fr;
  }

  .results-header {
    flex-direction: column;
    gap: 16px;
  }
}

@media (max-width: 768px) {
  .control-row {
    grid-template-columns: 1fr;
  }

  .turbine-cards {
    flex-direction: column;
  }

  .control-actions {
    flex-direction: column;
    gap: 16px;
    align-items: stretch;
  }

  .action-buttons {
    justify-content: center;
  }
}
</style>
