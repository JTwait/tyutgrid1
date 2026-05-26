<template>
  <div class="data-display-container">
    <!-- 查询控制区域 -->
    <div class="control-panel">
      <div class="control-title">
        <i class="el-icon-data-analysis"></i>
        <span>负荷数据查询</span>
      </div>
      <div class="control-content">
        <div class="date-picker-wrapper">
          <span class="picker-label">选择日期：</span>
          <el-date-picker
            v-model="selectedDate"
            type="date"
            placeholder="请选择日期"
            format="yyyy年MM月dd日"
            value-format="yyyy-MM-dd"
            :picker-options="dateOptions"
            size="medium"
          >
          </el-date-picker>
        </div>
        <el-button
          type="primary"
          icon="el-icon-search"
          @click="fetchData"
          size="medium"
          :loading="loading"
        >
          检索数据
        </el-button>
        <el-button
          type="info"
          icon="el-icon-refresh"
          @click="resetData"
          size="medium"
        >
          重置
        </el-button>
      </div>
    </div>

    <!-- 图表展示区域 -->
    <div class="chart-container">
      <div class="chart-header">
        <div class="chart-title">
          <i class="el-icon-trend-charts"></i>
          <span>负荷数据展示</span>
          <el-tag v-if="selectedDate" size="small" type="info">
            {{ selectedDate }}
          </el-tag>
        </div>
        <div class="chart-controls">
          <el-select
            v-model="selectedLoads"
            multiple
            placeholder="选择要显示的负荷"
            size="small"
            collapse-tags
            style="width: 300px;"
          >
            <el-option
              v-for="load in allLoadOptions"
              :key="load.value"
              :label="load.label"
              :value="load.value"
            >
            </el-option>
          </el-select>
          <el-button-group>
            <el-button
              size="small"
              icon="el-icon-download"
              @click="exportChart"
            >
              导出
            </el-button>
            <el-button
              size="small"
              icon="el-icon-full-screen"
              @click="toggleFullScreen"
            >
              全屏
            </el-button>
          </el-button-group>
        </div>
      </div>

      <div ref="chartRef" class="chart-wrapper"></div>

      <!-- 数据统计 -->
      <div class="chart-footer">
        <div class="stats-grid">
          <div class="stat-item">
            <div class="stat-label">数据点数</div>
            <div class="stat-value">{{ dataPoints || 0 }}</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">平均负荷</div>
            <div class="stat-value">{{ avgLoad ? avgLoad.toFixed(2) : '0' }} MW</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">峰值负荷</div>
            <div class="stat-value">{{ peakLoad ? peakLoad.toFixed(2) : '0' }} MW</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">谷值负荷</div>
            <div class="stat-value">{{ valleyLoad ? valleyLoad.toFixed(2) : '0' }} MW</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 数据详情表格 -->
    <div class="data-table-container" v-if="chartData.length > 0">
      <div class="table-header">
        <h3><i class="el-icon-document"></i> 详细数据表</h3>
        <el-button
          type="text"
          @click="exportTableData"
          size="small"
        >
          导出表格数据
        </el-button>
      </div>
      <el-table
        :data="tableData"
        border
        stripe
        height="300"
        style="width: 100%"
      >
        <el-table-column
          prop="hour"
          label="时刻"
          width="80"
          align="center"
        >
          <template slot-scope="scope">
            {{ scope.row.hour }}:00
          </template>
        </el-table-column>
        <el-table-column
          v-for="load in visibleLoads"
          :key="load.value"
          :prop="load.value"
          :label="load.label"
          align="center"
        >
          <template slot-scope="scope">
            {{ scope.row[load.value] ? scope.row[load.value].toFixed(2) : '-' }}
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfLoad } from "@/api/load";
import { saveAs } from 'file-saver';

export default {
  name: 'LoadDataDisplay',
  data() {
    return {
      selectedDate: this.getDefaultDate(),
      loading: false,
      chartInstance: null,
      chartData: [],
      selectedLoads: ['load27', 'load28', 'load38'],
      allLoadOptions: [
        { label: '负荷0', value: 'load0' },
        { label: '负荷2', value: 'load2' },
        { label: '负荷3', value: 'load3' },
        { label: '负荷6', value: 'load6' },
        { label: '负荷7', value: 'load7' },
        { label: '负荷8', value: 'load8' },
        { label: '负荷11', value: 'load11' },
        { label: '负荷14', value: 'load14' },
        { label: '负荷15', value: 'load15' },
        { label: '负荷17', value: 'load17' },
        { label: '负荷19', value: 'load19' },
        { label: '负荷20', value: 'load20' },
        { label: '负荷22', value: 'load22' },
        { label: '负荷23', value: 'load23' },
        { label: '负荷24', value: 'load24' },
        { label: '负荷25', value: 'load25' },
        { label: '负荷26', value: 'load26' },
        { label: '负荷27', value: 'load27' },
        { label: '负荷28', value: 'load28' },
        { label: '负荷30', value: 'load30' },
        { label: '负荷38', value: 'load38' }
      ],
      dateOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now();
        }
      },
      dataPoints: 0,
      avgLoad: 0,
      peakLoad: 0,
      valleyLoad: 0
    };
  },

  computed: {
    visibleLoads() {
      return this.allLoadOptions.filter(load =>
        this.selectedLoads.includes(load.value)
      );
    },

    tableData() {
      if (this.chartData.length === 0) return [];

      const hours = Array.from({ length: 24 }, (_, i) => i);
      return hours.map(hour => {
        const row = { hour };
        this.selectedLoads.forEach(loadName => {
          const loadData = this.chartData.find(d => d.name === loadName);
          if (loadData && loadData.data[hour] !== undefined) {
            row[loadName] = loadData.data[hour];
          }
        });
        return row;
      });
    }
  },

  methods: {
    getDefaultDate() {
      const today = new Date();
      return today.toISOString().split('T')[0];
    },

    async fetchData() {
      if (!this.selectedDate) {
        this.$message.warning('请先选择日期');
        return;
      }

      this.loading = true;
      try {
        const response = await getDataOfLoad(this.selectedDate);
        this.processChartData(response);
        this.renderChart();
        this.calculateStatistics();
      } catch (error) {
        console.error('数据获取失败:', error);
        this.$message.error('数据获取失败，请重试');
      } finally {
        this.loading = false;
      }
    },

    processChartData(rawData) {
      // 清空旧数据
      this.chartData = [];

      // 处理每个负荷的数据
      const loadNames = [
        'load0', 'load2', 'load3', 'load6', 'load7', 'load8',
        'load11', 'load14', 'load15', 'load17', 'load19', 'load20',
        'load22', 'load23', 'load24', 'load25', 'load26', 'load27',
        'load28', 'load30', 'load38'
      ];

      loadNames.forEach((name, index) => {
        if (rawData[index] && Array.isArray(rawData[index])) {
          this.chartData.push({
            name,
            data: rawData[index],
            type: 'line',
            smooth: true,
            showSymbol: false,
            lineStyle: {
              width: 2
            }
          });
        }
      });
    },

    renderChart() {
      if (!this.chartInstance) {
        this.chartInstance = echarts.init(this.$refs.chartRef);
      }

      // 准备图表数据
      const series = this.chartData.filter(data =>
        this.selectedLoads.includes(data.name)
      );

      // 设置颜色
      const colors = [
        '#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de',
        '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc', '#60c0dd',
        '#d7504b', '#c6e579', '#f4e001', '#f0805a', '#26c0c0'
      ];

      // 更新图表配置
      const option = {
        backgroundColor: '#fff',
        title: {
          text: '负荷数据曲线图',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          }
        },
        tooltip: {
          trigger: 'axis',
          backgroundColor: 'rgba(255, 255, 255, 0.9)',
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
          type: 'scroll',
          orient: 'horizontal',
          top: 40,
          textStyle: {
            fontSize: 12
          },
          pageTextStyle: {
            color: '#666'
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '15%',
          top: '20%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: Array.from({ length: 24 }, (_, i) => `${i}:00`),
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            fontSize: 12,
            interval: 1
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
            fontSize: 12
          },
          splitLine: {
            lineStyle: {
              type: 'dashed',
              color: '#eee'
            }
          }
        },
        series: series.map((seriesItem, index) => ({
          ...seriesItem,
          itemStyle: {
            color: colors[index % colors.length]
          },
          lineStyle: {
            width: 2,
            color: colors[index % colors.length]
          }
        })),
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
            handleSize: 20
          }
        ]
      };

      this.chartInstance.setOption(option, true);

      // 监听窗口变化，自适应图表
      window.addEventListener('resize', this.handleResize);
    },

    calculateStatistics() {
      if (this.chartData.length === 0) return;

      const visibleData = this.chartData.filter(data =>
        this.selectedLoads.includes(data.name)
      );

      if (visibleData.length === 0) return;

      // 计算平均值
      let sum = 0;
      let count = 0;
      let max = -Infinity;
      let min = Infinity;

      visibleData.forEach(data => {
        data.data.forEach(value => {
          if (value !== null && !isNaN(value)) {
            sum += value;
            count++;
            max = Math.max(max, value);
            min = Math.min(min, value);
          }
        });
      });

      this.dataPoints = count;
      this.avgLoad = count > 0 ? sum / count : 0;
      this.peakLoad = max !== -Infinity ? max : 0;
      this.valleyLoad = min !== Infinity ? min : 0;
    },

    resetData() {
      this.selectedDate = this.getDefaultDate();
      this.selectedLoads = ['load27', 'load28', 'load38'];
      this.chartData = [];
      this.dataPoints = 0;
      this.avgLoad = 0;
      this.peakLoad = 0;
      this.valleyLoad = 0;

      if (this.chartInstance) {
        this.chartInstance.clear();
      }
    },

    exportChart() {
      if (!this.chartInstance) {
        this.$message.warning('没有可导出的图表数据');
        return;
      }

      const dataURL = this.chartInstance.getDataURL({
        type: 'png',
        pixelRatio: 2,
        backgroundColor: '#fff'
      });

      const link = document.createElement('a');
      link.href = dataURL;
      link.download = `负荷数据_${this.selectedDate || '图表'}.png`;
      link.click();
    },

    exportTableData() {
      if (this.tableData.length === 0) {
        this.$message.warning('没有可导出的表格数据');
        return;
      }

      // 创建CSV内容
      const headers = ['时刻', ...this.visibleLoads.map(load => load.label)];
      const rows = this.tableData.map(row => {
        const values = [row.hour];
        this.visibleLoads.forEach(load => {
          values.push(row[load.value] || '');
        });
        return values.join(',');
      });

      const csvContent = [headers.join(','), ...rows].join('\n');
      const blob = new Blob(['\ufeff' + csvContent], { type: 'text/csv;charset=utf-8' });
      saveAs(blob, `负荷数据表格_${this.selectedDate || '数据'}.csv`);
    },

    toggleFullScreen() {
      if (!this.chartInstance) return;

      // 这里可以添加全屏功能
      // 可以使用screenfull库或者Element UI的全屏组件
      this.$message.info('全屏功能开发中...');
    },

    handleResize() {
      if (this.chartInstance) {
        this.chartInstance.resize();
      }
    }
  },

  watch: {
    selectedLoads() {
      if (this.chartData.length > 0) {
        this.renderChart();
        this.calculateStatistics();
      }
    }
  },

  mounted() {
    // 初始化时加载默认数据
    // this.fetchData();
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
.data-display-container {
  padding: 20px;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  min-height: 100vh;
}

.control-panel {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  border: 1px solid #e4e7ed;
}

.control-title {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #f0f0f0;
}

.control-title i {
  font-size: 24px;
  color: #409EFF;
  margin-right: 10px;
}

.control-title span {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.control-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.date-picker-wrapper {
  display: flex;
  align-items: center;
  flex: 1;
}

.picker-label {
  font-size: 14px;
  color: #606266;
  margin-right: 10px;
  white-space: nowrap;
}

.chart-container {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  border: 1px solid #e4e7ed;
  margin-bottom: 20px;
}

.chart-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #f0f0f0;
}

.chart-title {
  display: flex;
  align-items: center;
  gap: 10px;
}

.chart-title i {
  font-size: 24px;
  color: #67C23A;
}

.chart-title span {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
}

.chart-controls {
  display: flex;
  align-items: center;
  gap: 15px;
}

.chart-wrapper {
  width: 100%;
  height: 500px;
  margin-bottom: 20px;
}

.chart-footer {
  padding-top: 15px;
  border-top: 1px solid #f0f0f0;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 15px;
}

.stat-item {
  text-align: center;
  padding: 15px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  border-radius: 8px;
  border: 1px solid #dee2e6;
}

.stat-label {
  font-size: 14px;
  color: #6c757d;
  margin-bottom: 8px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #495057;
}

.data-table-container {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  border: 1px solid #e4e7ed;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.table-header h3 {
  display: flex;
  align-items: center;
  gap: 10px;
  margin: 0;
  color: #303133;
}

.table-header i {
  color: #E6A23C;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .control-content {
    flex-direction: column;
    align-items: stretch;
  }

  .date-picker-wrapper {
    flex-direction: column;
    align-items: flex-start;
  }

  .picker-label {
    margin-bottom: 10px;
  }

  .chart-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }

  .chart-controls {
    width: 100%;
    flex-direction: column;
  }

  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
