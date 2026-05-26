<template>
  <div class="prediction-container">
    <!-- 预测控制面板 -->
    <div class="prediction-control-panel">
      <div class="panel-header">
        <div class="panel-title">
          <i class="el-icon-data-line"></i>
          <span>负荷预测分析</span>
        </div>
        <div class="panel-description">
          <span>选择日期和负荷类型进行预测分析</span>
        </div>
      </div>

      <div class="control-content">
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
              value-format="yyyy-MM-dd"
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
              <span>负荷类型</span>
            </div>
            <el-select
              v-model="selectedLoad"
              placeholder="请选择负荷类型"
              size="medium"
              class="control-input"
              filterable
            >
              <el-option-group
                v-for="group in loadOptions"
                :key="group.label"
                :label="group.label"
              >
                <el-option
                  v-for="item in group.options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                >
                  <div class="load-option">
                    <span class="load-name">{{ item.label }}</span>
                    <span class="load-id">{{ item.id }}</span>
                  </div>
                </el-option>
              </el-option-group>
            </el-select>
          </div>

          <div class="control-item">
            <div class="control-label">
              <i class="el-icon-setting"></i>
              <span>预测选项</span>
            </div>
            <div class="prediction-options">
              <el-checkbox-group v-model="selectedModels">
                <el-checkbox label="load0">真实值</el-checkbox>
                <el-checkbox label="load1">短期预测</el-checkbox>
                <el-checkbox label="load2">超短期预测</el-checkbox>
                <el-checkbox label="load3">对比分析</el-checkbox>
              </el-checkbox-group>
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

          <el-button
            type="success"
            icon="el-icon-download"
            @click="exportResults"
            size="medium"
            :disabled="!chartDataLoaded"
          >
            导出结果
          </el-button>

          <el-button
            type="info"
            icon="el-icon-refresh"
            @click="resetForm"
            size="medium"
          >
            重置
          </el-button>
        </div>
      </div>
    </div>

    <!-- 预测结果展示 -->
    <div class="prediction-results">
      <div class="results-header">
        <div class="results-title">
          <i class="el-icon-trend-charts"></i>
          <span>预测结果可视化</span>
          <el-tag v-if="selectedDate" size="small" type="primary">
            {{ selectedDate }}
          </el-tag>
          <el-tag v-if="selectedLoad" size="small" type="success">
            {{ getLoadLabel(selectedLoad) }}
          </el-tag>
        </div>

        <div class="results-actions">
          <el-button-group size="small">
            <el-button
              @click="toggleModel('load0')"
              :type="isModelActive('load0') ? 'primary' : ''"
            >
              真实值
            </el-button>
            <el-button
              @click="toggleModel('load1')"
              :type="isModelActive('load1') ? 'primary' : ''"
            >
              短期
            </el-button>
            <el-button
              @click="toggleModel('load2')"
              :type="isModelActive('load2') ? 'primary' : ''"
            >
              超短期
            </el-button>
            <el-button
              @click="toggleModel('load3')"
              :type="isModelActive('load3') ? 'primary' : ''"
            >
              对比
            </el-button>
          </el-button-group>

          <div class="chart-scale">
            <el-radio-group v-model="timeScale" size="small">
              <el-radio-button label="hour">按小时</el-radio-button>
              <el-radio-button label="15min">15分钟</el-radio-button>
            </el-radio-group>
          </div>
        </div>
      </div>

      <!-- 图表区域 -->
      <div class="chart-container">
        <div ref="chartRef" class="main-chart"></div>

        <!-- 数据统计 -->
        <div v-if="chartDataLoaded" class="chart-statistics">
          <div class="statistics-header">
            <h4><i class="el-icon-s-data"></i> 预测性能统计</h4>
          </div>
          <div class="statistics-grid">
            <div v-for="stat in performanceStats" :key="stat.label" class="stat-card">
              <div class="stat-label">
                <i :class="stat.icon" :style="{ color: stat.color }"></i>
                {{ stat.label }}
              </div>
              <div class="stat-value">{{ stat.value }}</div>
              <div class="stat-desc">{{ stat.desc }}</div>
            </div>
          </div>
        </div>
      </div>

      <!-- 误差分析 -->
      <div v-if="chartDataLoaded" class="error-analysis">
        <div class="error-header">
          <h4><i class="el-icon-warning-outline"></i> 误差分析</h4>
          <el-button type="text" @click="showErrorDetails">详细分析</el-button>
        </div>
        <div class="error-content">
          <div ref="errorChart" class="error-chart"></div>
          <div class="error-metrics">
            <div class="metric-item">
              <div class="metric-label">MAE</div>
              <div class="metric-value">{{ errorMetrics.mae }}</div>
              <div class="metric-bar">
                <div class="metric-progress" :style="{ width: errorMetrics.maePercent }"></div>
              </div>
            </div>
            <div class="metric-item">
              <div class="metric-label">RMSE</div>
              <div class="metric-value">{{ errorMetrics.rmse }}</div>
              <div class="metric-bar">
                <div class="metric-progress" :style="{ width: errorMetrics.rmsePercent }"></div>
              </div>
            </div>
            <div class="metric-item">
              <div class="metric-label">MAPE</div>
              <div class="metric-value">{{ errorMetrics.mape }}</div>
              <div class="metric-bar">
                <div class="metric-progress" :style="{ width: errorMetrics.mapePercent }"></div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfLoad_point } from "@/api/load";

export default {
  name: 'LoadPrediction',
  data() {
    return {
      selectedDate: this.formatDate(new Date()),
      selectedLoad: 'Load 0',
      selectedModels: ['load0', 'load1', 'load2', 'load3'],
      timeScale: 'hour',
      loading: false,
      chartDataLoaded: false,

      chartInstance: null,
      errorChartInstance: null,

      // 图表数据
      chartData: {},

      // 性能统计
      performanceStats: [],

      // 误差指标
      errorMetrics: {
        mae: '--',
        rmse: '--',
        mape: '--',
        maePercent: '0%',
        rmsePercent: '0%',
        mapePercent: '0%'
      },

      // 日期选择限制
      dateOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now() + 30 * 24 * 60 * 60 * 1000;
        }
      },

      // 负荷选项
      loadOptions: [
        {
          label: '主要负荷',
          options: [
            { value: 'Load 0', label: '负荷0', id: 'L-001' },
            { value: 'Load 2', label: '负荷2', id: 'L-002' },
            { value: 'Load 3', label: '负荷3', id: 'L-003' },
            { value: 'Load 6', label: '负荷6', id: 'L-004' },
            { value: 'Load 7', label: '负荷7', id: 'L-005' }
          ]
        },
        {
          label: '次要负荷',
          options: [
            { value: 'Load 8', label: '负荷8', id: 'L-006' },
            { value: 'Load 11', label: '负荷11', id: 'L-007' },
            { value: 'Load 14', label: '负荷14', id: 'L-008' },
            { value: 'Load 15', label: '负荷15', id: 'L-009' },
            { value: 'Load 17', label: '负荷17', id: 'L-010' }
          ]
        },
        {
          label: '其他负荷',
          options: [
            { value: 'Load 19', label: '负荷19', id: 'L-011' },
            { value: 'Load 20', label: '负荷20', id: 'L-012' },
            { value: 'Load 22', label: '负荷22', id: 'L-013' },
            { value: 'Load 23', label: '负荷23', id: 'L-014' },
            { value: 'Load 24', label: '负荷24', id: 'L-015' }
          ]
        }
      ]
    };
  },

  computed: {
    loadList() {
      const allLoads = [];
      this.loadOptions.forEach(group => {
        allLoads.push(...group.options);
      });
      return allLoads;
    },

    timeLabels() {
      if (this.timeScale === '15min') {
        return this.generate15MinTimeArray();
      } else {
        return Array.from({ length: 24 }, (_, i) => `${i.toString().padStart(2, '0')}:00`);
      }
    }
  },

  methods: {
    formatDate(date) {
      const year = date.getFullYear();
      const month = (date.getMonth() + 1).toString().padStart(2, '0');
      const day = date.getDate().toString().padStart(2, '0');
      return `${year}-${month}-${day}`;
    },

    generate15MinTimeArray() {
      const times = [];
      for (let hour = 0; hour < 24; hour++) {
        for (let minute = 0; minute < 60; minute += 15) {
          const time = `${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}`;
          times.push(time);
        }
      }
      return times;
    },

    getLoadLabel(value) {
      const load = this.loadList.find(item => item.value === value);
      return load ? load.label : value;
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
      this.chartDataLoaded = false;

      try {
        const response = await getDataOfLoad_point(this.selectedDate, this.selectedLoad);
        this.processPredictionData(response);
        this.renderChart();
        this.calculatePerformanceMetrics();
        this.chartDataLoaded = true;

        this.$message.success('预测完成');
      } catch (error) {
        console.error('预测失败:', error);
        this.$message.error('预测失败，请重试');
      } finally {
        this.loading = false;
      }
    },

    processPredictionData(rawData) {
      // 清空旧数据
      this.chartData = {};

      // 处理原始数据，假设rawData是数组，包含多个模型的结果
      const modelNames = ['load0', 'load1', 'load2', 'load3'];
      const modelLabels = ['真实值', '短期预测', '超短期预测', '对比分析'];
      const colors = ['#5470c6', '#91cc75', '#fac858', '#ee6666'];

      modelNames.forEach((model, index) => {
        if (rawData[index] && Array.isArray(rawData[index])) {
          this.chartData[model] = {
            name: modelLabels[index],
            data: rawData[index],
            type: 'line',
            smooth: true,
            showSymbol: this.timeScale === 'hour',
            symbolSize: 4,
            lineStyle: {
              width: 3,
              color: colors[index]
            },
            itemStyle: {
              color: colors[index]
            },
            areaStyle: model === 'load0' ? undefined : {
              opacity: 0.1,
              color: colors[index]
            }
          };
        }
      });
    },

    renderChart() {
      // 销毁旧的图表实例
      if (this.chartInstance) {
        this.chartInstance.dispose();
      }

      // 创建新的图表实例
      this.chartInstance = echarts.init(this.$refs.chartRef);

      // 准备系列数据
      const series = [];
      const legendData = [];

      this.selectedModels.forEach(model => {
        if (this.chartData[model]) {
          series.push(this.chartData[model]);
          legendData.push(this.chartData[model].name);
        }
      });

      const option = {
        backgroundColor: '#fff',
        title: {
          text: `${this.getLoadLabel(this.selectedLoad)} - 负荷预测曲线`,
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
              backgroundColor: '#6a7985'
            }
          },
          formatter: params => {
            let html = `<div style="font-weight: bold; margin-bottom: 5px;">${params[0].axisValue}</div>`;
            params.forEach(item => {
              const value = item.value !== undefined ? item.value.toFixed(2) : '--';
              html += `
                <div style="display: flex; align-items: center; margin: 2px 0;">
                  <span style="display: inline-block; width: 10px; height: 10px; background: ${item.color}; margin-right: 5px; border-radius: 2px;"></span>
                  <span style="flex: 1;">${item.seriesName}:</span>
                  <span style="font-weight: bold;">${value} MW</span>
                </div>
              `;
            });
            return html;
          }
        },
        legend: {
          data: legendData,
          top: 50,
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
          boundaryGap: false,
          data: this.timeLabels,
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            fontSize: 12,
            rotate: this.timeScale === '15min' ? 45 : 0,
            interval: this.timeScale === '15min' ? 3 : 0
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
          name: '负荷 (MW)',
          nameTextStyle: {
            fontSize: 14,
            padding: [0, 0, 0, 10]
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
            end: 100,
            minValueSpan: 12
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
            borderColor: '#e4e7ed'
          }
        ]
      };

      this.chartInstance.setOption(option, true);

      // 监听窗口变化
      window.addEventListener('resize', this.handleChartResize);
    },

    renderErrorChart() {
      if (this.errorChartInstance) {
        this.errorChartInstance.dispose();
      }

      this.errorChartInstance = echarts.init(this.$refs.errorChart);

      const option = {
        backgroundColor: '#fff',
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: '10%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: ['短期预测', '超短期预测'],
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666'
          }
        },
        yAxis: {
          type: 'value',
          name: '误差 (MW)',
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666'
          },
          splitLine: {
            lineStyle: {
              type: 'dashed',
              color: '#eee'
            }
          }
        },
        series: [
          {
            name: '平均误差',
            type: 'bar',
            barWidth: '40%',
            data: [
              { value: 8.5, itemStyle: { color: '#91cc75' } },
              { value: 5.2, itemStyle: { color: '#fac858' } }
            ]
          }
        ]
      };

      this.errorChartInstance.setOption(option);
    },

    calculatePerformanceMetrics() {
      // 模拟计算性能指标
      this.performanceStats = [
        {
          label: '预测准确率',
          value: '94.2%',
          desc: '较昨日 +0.8%',
          icon: 'el-icon-success',
          color: '#67C23A'
        },
        {
          label: '平均绝对误差',
          value: '8.5 MW',
          desc: '行业平均 12.3 MW',
          icon: 'el-icon-s-flag',
          color: '#409EFF'
        },
        {
          label: '最大误差',
          value: '25.3 MW',
          desc: '发生在 14:30',
          icon: 'el-icon-warning',
          color: '#E6A23C'
        },
        {
          label: '计算时间',
          value: '2.3秒',
          desc: '模型响应速度',
          icon: 'el-icon-time',
          color: '#909399'
        }
      ];

      // 误差指标
      this.errorMetrics = {
        mae: '8.5 MW',
        rmse: '12.1 MW',
        mape: '2.3%',
        maePercent: '70%',
        rmsePercent: '85%',
        mapePercent: '90%'
      };

      // 渲染误差图表
      this.$nextTick(() => {
        this.renderErrorChart();
      });
    },

    toggleModel(model) {
      const index = this.selectedModels.indexOf(model);
      if (index > -1) {
        this.selectedModels.splice(index, 1);
      } else {
        this.selectedModels.push(model);
      }

      if (this.chartDataLoaded) {
        this.renderChart();
      }
    },

    isModelActive(model) {
      return this.selectedModels.includes(model);
    },

    exportResults() {
      if (!this.chartDataLoaded) {
        this.$message.warning('没有可导出的数据');
        return;
      }

      // 这里实现导出逻辑
      this.$message.success('导出功能开发中...');
    },

    resetForm() {
      this.selectedDate = this.formatDate(new Date());
      this.selectedLoad = 'Load 0';
      this.selectedModels = ['load0', 'load1', 'load2', 'load3'];
      this.timeScale = 'hour';
      this.chartDataLoaded = false;

      if (this.chartInstance) {
        this.chartInstance.dispose();
        this.chartInstance = null;
      }

      if (this.errorChartInstance) {
        this.errorChartInstance.dispose();
        this.errorChartInstance = null;
      }
    },

    showErrorDetails() {
      // 显示详细误差分析
      this.$message.info('详细误差分析功能开发中...');
    },

    handleChartResize() {
      if (this.chartInstance) {
        this.chartInstance.resize();
      }
      if (this.errorChartInstance) {
        this.errorChartInstance.resize();
      }
    }
  },

  mounted() {
    // 初始化时自动运行一次预测
    // this.runPrediction();
  },

  beforeDestroy() {
    window.removeEventListener('resize', this.handleChartResize);

    if (this.chartInstance) {
      this.chartInstance.dispose();
    }

    if (this.errorChartInstance) {
      this.errorChartInstance.dispose();
    }
  }
};
</script>

<style scoped>
.prediction-container {
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
  min-height: 100vh;
}

/* 预测控制面板 */
.prediction-control-panel {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  overflow: hidden;
  border: 1px solid #e4e7ed;
}

.panel-header {
  padding: 20px 24px;
  background: linear-gradient(90deg, #409EFF 0%, #66b1ff 100%);
  color: white;
}

.panel-title {
  display: flex;
  align-items: center;
  margin-bottom: 8px;
}

.panel-title i {
  font-size: 28px;
  margin-right: 12px;
}

.panel-title span {
  font-size: 22px;
  font-weight: 600;
}

.panel-description {
  font-size: 14px;
  opacity: 0.9;
}

.control-content {
  padding: 24px;
}

.control-row {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  margin-bottom: 32px;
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

.load-option {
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

.prediction-options {
  padding: 12px;
  background: #f5f7fa;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
}

.control-actions {
  display: flex;
  gap: 16px;
  padding-top: 16px;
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

/* 预测结果区域 */
.prediction-results {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  border: 1px solid #e4e7ed;
}

.results-header {
  padding: 20px 24px;
  border-bottom: 1px solid #e4e7ed;
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
}

.results-title {
  display: flex;
  align-items: center;
  gap: 12px;
}

.results-title i {
  font-size: 24px;
  color: #E6A23C;
}

.results-title span {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.results-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.chart-scale {
  margin-left: 16px;
}

.chart-container {
  padding: 24px;
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 24px;
}

.main-chart {
  width: 100%;
  height: 500px;
  background: #fff;
  border-radius: 12px;
  border: 1px solid #e4e7ed;
  padding: 16px;
}

.chart-statistics {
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
  color: #409EFF;
}

.statistics-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 16px;
}

.stat-card {
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  transition: transform 0.2s ease;
  border-left: 4px solid #409EFF;
}

.stat-card:hover {
  transform: translateY(-2px);
}

.stat-label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #6c757d;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.stat-desc {
  font-size: 12px;
  color: #909399;
}

/* 误差分析 */
.error-analysis {
  padding: 24px;
  border-top: 1px solid #e4e7ed;
}

.error-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.error-header h4 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #495057;
}

.error-header i {
  color: #F56C6C;
}

.error-content {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 24px;
}

.error-chart {
  width: 100%;
  height: 200px;
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
  padding: 16px;
}

.error-metrics {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e4e7ed;
}

.metric-item {
  margin-bottom: 20px;
}

.metric-item:last-child {
  margin-bottom: 0;
}

.metric-label {
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
  font-weight: 500;
}

.metric-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 8px;
}

.metric-bar {
  width: 100%;
  height: 8px;
  background: #e4e7ed;
  border-radius: 4px;
  overflow: hidden;
}

.metric-progress {
  height: 100%;
  background: linear-gradient(90deg, #409EFF 0%, #66b1ff 100%);
  border-radius: 4px;
  transition: width 0.5s ease;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .chart-container {
    grid-template-columns: 1fr;
  }

  .error-content {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .control-row {
    grid-template-columns: 1fr;
  }

  .results-header {
    flex-direction: column;
    gap: 16px;
    align-items: flex-start;
  }

  .results-actions {
    flex-wrap: wrap;
  }
}
</style>
