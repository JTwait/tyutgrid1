<template>
  <div class="pv-data-analysis-container">
    <!-- 页面标题和说明 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-sunny"></i>
          <h1>光伏发电数据展示</h1>
          <el-tag type="success" size="medium">实时监测</el-tag>
        </div>
        <div class="header-description">
          <p>展示光伏发电系统实时发电数据与预测分析结果</p>
        </div>
      </div>
    </div>

    <!-- 数据查询面板 -->
    <div class="query-panel">
      <div class="panel-card">
        <div class="panel-header">
          <h3><i class="el-icon-search"></i> 数据查询</h3>
          <div class="time-info">
            <i class="el-icon-time"></i>
            <span>当前时间: {{ currentTime }}</span>
          </div>
        </div>
        <div class="panel-content">
          <div class="query-form">
            <div class="form-group">
              <div class="form-label">
                <i class="el-icon-date"></i>
                <span>选择日期</span>
              </div>
              <el-date-picker
                v-model="selectedDate"
                type="date"
                placeholder="请选择日期"
                size="large"
                :picker-options="pickerOptions"
                style="width: 220px;"
              />
            </div>

            <div class="form-group">
              <div class="form-label">
                <i class="el-icon-s-home"></i>
                <span>选择光伏站</span>
              </div>
              <el-select
                v-model="selectedPV"
                placeholder="请选择光伏站"
                size="large"
                style="width: 220px;"
              >
                <el-option
                  v-for="item in pvOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                  :disabled="item.disabled"
                >
                  <div class="pv-option">
                    <i :class="item.icon"></i>
                    <span>{{ item.label }}</span>
                    <span class="pv-desc">{{ item.desc }}</span>
                  </div>
                </el-option>
              </el-select>
            </div>

            <div class="form-group">
              <el-button
                type="primary"
                size="large"
                @click="fetchData"
                :loading="loading"
                icon="el-icon-search"
                round
              >
                查询数据
              </el-button>
              <el-button
                type="success"
                size="large"
                @click="exportData"
                icon="el-icon-download"
                round
              >
                导出数据
              </el-button>
            </div>
          </div>

          <div class="station-info">
            <div class="info-card">
              <div class="info-icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
                <i class="el-icon-s-data"></i>
              </div>
              <div class="info-content">
                <div class="info-label">光伏站信息</div>
                <div class="info-value">{{ currentStationInfo.name }}</div>
                <div class="info-desc">功率系数: {{ currentStationInfo.coefficient }} W/m²</div>
              </div>
            </div>

            <div class="info-card">
              <div class="info-icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
                <i class="el-icon-s-flag"></i>
              </div>
              <div class="info-content">
                <div class="info-label">状态</div>
                <div class="info-value" :class="{'status-active': hasData}">
                  {{ hasData ? '数据正常' : '等待查询' }}
                </div>
                <div class="info-desc">{{ hasData ? '数据已加载' : '请选择日期和站点' }}</div>
              </div>
            </div>

            <div class="info-card">
              <div class="info-icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
                <i class="el-icon-s-marketing"></i>
              </div>
              <div class="info-content">
                <div class="info-label">数据点</div>
                <div class="info-value">{{ dataCount }}</div>
                <div class="info-desc">24小时数据</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 数据展示图表 -->
    <div class="chart-panel">
      <div class="panel-card">
        <div class="chart-header">
          <div class="chart-title">
            <i class="el-icon-s-data"></i>
            <h2>光伏发电数据展示</h2>
          </div>
          <div class="chart-subtitle">
            <span>{{ chartTitle }}</span>
            <el-tag size="small" type="info">单位: 瓦特(W)</el-tag>
          </div>
          <div class="chart-controls">
            <el-button-group>
              <el-button
                size="small"
                :type="viewMode === 'compare' ? 'primary' : ''"
                @click="changeViewMode('compare')"
                icon="el-icon-s-operation"
              >
                对比视图
              </el-button>
              <el-button
                size="small"
                :type="viewMode === 'single' ? 'primary' : ''"
                @click="changeViewMode('single')"
                icon="el-icon-s-data"
              >
                单图模式
              </el-button>
            </el-button-group>
            <el-switch
              v-model="showSmoothLines"
              active-text="平滑曲线"
              inactive-text="折线"
              size="small"
              style="margin-left: 12px;"
              @change="toggleSmoothLines"
            />
          </div>
        </div>

        <div class="chart-content">
          <div v-if="loading" class="chart-loading">
            <div class="loading-content">
              <i class="el-icon-loading"></i>
              <p>数据加载中...</p>
              <div class="loading-progress">
                <el-progress
                  :percentage="safeLoadingProgress"
                  :show-text="false"
                  :stroke-width="6"
                  color="#409EFF"
                />
                <span class="progress-text">{{ safeLoadingProgress }}%</span>
              </div>
            </div>
          </div>
          <div v-else-if="!hasData" class="chart-empty">
            <div class="empty-content">
              <i class="el-icon-s-promotion"></i>
              <h3>暂无数据</h3>
              <p>请选择日期和光伏站进行数据查询</p>
              <el-button type="primary" @click="fetchData" icon="el-icon-search">
                开始查询
              </el-button>
            </div>
          </div>
          <div v-else ref="chartContainer" class="chart-wrapper"></div>
        </div>

        <div class="chart-footer">
          <div class="data-summary">
            <div class="summary-item">
              <div class="summary-label">最大发电量</div>
              <div class="summary-value">{{ maxPower }} W</div>
              <div class="summary-time">时间: {{ maxPowerTime }}</div>
            </div>
            <div class="summary-item">
              <div class="summary-label">平均发电量</div>
              <div class="summary-value">{{ avgPower }} W</div>
              <div class="summary-time">24小时平均值</div>
            </div>
            <div class="summary-item">
              <div class="summary-label">预测准确率</div>
              <div class="summary-value">{{ predictionAccuracy }}%</div>
              <div class="summary-time">误差: ±{{ predictionError }} W</div>
            </div>
            <div class="summary-item">
              <div class="summary-label">总发电量</div>
              <div class="summary-value">{{ totalPower }} kWh</div>
              <div class="summary-time">24小时累计</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 数据详情表格 -->
    <div class="data-table-panel">
      <div class="panel-card">
        <div class="table-header">
          <h3><i class="el-icon-s-order"></i> 详细数据</h3>
          <el-input
            v-model="tableSearch"
            placeholder="搜索时间或功率..."
            size="small"
            style="width: 200px;"
            prefix-icon="el-icon-search"
          />
        </div>
        <div class="table-content">
          <el-table
            :data="filteredTableData"
            stripe
            style="width: 100%"
            height="300"
            v-loading="loading"
          >
            <el-table-column prop="time" label="时间" width="100" sortable>
              <template slot-scope="scope">
                <div class="time-cell">
                  <i class="el-icon-time"></i>
                  <span>{{ scope.row.time }}</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="realPower" label="实际发电量" width="150" sortable>
              <template slot-scope="scope">
                <div class="power-cell">
                  <span class="power-value">{{ scope.row.realPower }}</span>
                  <span class="power-unit">W</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="predictedPower" label="预测发电量" width="150" sortable>
              <template slot-scope="scope">
                <div class="power-cell">
                  <span class="power-value">{{ scope.row.predictedPower }}</span>
                  <span class="power-unit">W</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="difference" label="差值" width="120" sortable>
              <template slot-scope="scope">
                <el-tag
                  :type="scope.row.difference >= 0 ? 'success' : 'danger'"
                  size="small"
                >
                  {{ scope.row.difference >= 0 ? '+' : '' }}{{ scope.row.difference }} W
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="accuracy" label="准确率" width="120">
              <template slot-scope="scope">
                <el-progress
                  :percentage="parseFloat(scope.row.accuracy) || 0"
                  :color="getAccuracyColor(parseFloat(scope.row.accuracy) || 0)"
                  :show-text="false"
                />
                <span class="accuracy-text">{{ (parseFloat(scope.row.accuracy) || 0).toFixed(1) }}%</span>
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="120">
              <template slot-scope="scope">
                <div class="status-cell">
                  <div class="status-dot" :class="{
                    'status-excellent': (parseFloat(scope.row.accuracy) || 0) >= 95,
                    'status-good': (parseFloat(scope.row.accuracy) || 0) >= 85 && (parseFloat(scope.row.accuracy) || 0) < 95,
                    'status-fair': (parseFloat(scope.row.accuracy) || 0) >= 75 && (parseFloat(scope.row.accuracy) || 0) < 85,
                    'status-poor': (parseFloat(scope.row.accuracy) || 0) < 75
                  }"></div>
                  <span>{{ getStatusText(parseFloat(scope.row.accuracy) || 0) }}</span>
                </div>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </div>

    <!-- 调试按钮（开发时可显示） -->
    <div v-if="debugMode" style="margin: 10px; text-align: center;">
      <el-button @click="testChart" type="warning" size="small">
        测试图表渲染
      </el-button>
      <el-button @click="logChartData" type="info" size="small">
        打印图表数据
      </el-button>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfPV_point } from "@/api/pv";

export default {
  name: "PvDataAnalysis",
  data() {
    return {
      // 当前时间
      currentTime: '',
      currentTimeInterval: null,

      // 查询参数
      selectedDate: new Date(),
      selectedPV: 'PV 1',
      loading: false,
      loadingProgress: 0,

      // 视图模式
      viewMode: 'compare',
      showSmoothLines: true,

      // 数据
      chartData: null,
      chartInstance: null,
      tableData: [],
      tableSearch: '',

      // 调试模式
      debugMode: process.env.NODE_ENV === 'development',

      // 光伏站选项
      pvOptions: [
        {
          value: 'PV 1',
          label: 'PV 1',
          desc: '290 W/m²',
          coefficient: 290,
          icon: 'el-icon-s-home'
        },
        {
          value: 'PV 2',
          label: 'PV 2',
          desc: '340 W/m²',
          coefficient: 340,
          icon: 'el-icon-office-building'
        },
        {
          value: 'PV 3',
          label: 'PV 3',
          desc: '310 W/m²',
          coefficient: 310,
          icon: 'el-icon-school'
        }
      ],

      // 日期选择器选项
      pickerOptions: {
        disabledDate(time) {
          // 只能选择今天及之前的日期
          return time.getTime() > Date.now();
        }
      }
    };
  },

  computed: {
    currentStationInfo() {
      const station = this.pvOptions.find(item => item.value === this.selectedPV);
      return station || this.pvOptions[0];
    },

    hasData() {
      return this.chartData !== null &&
        this.chartData.real &&
        this.chartData.real.length > 0 &&
        this.chartData.predicted &&
        this.chartData.predicted.length > 0;
    },

    dataCount() {
      return this.hasData ? 24 : 0;
    },

    chartTitle() {
      if (!this.hasData) return '光伏发电数据展示';
      const dateStr = this.selectedDate ? this.formatDate(this.selectedDate) : '当前日期';
      return `${dateStr} - ${this.selectedPV} 发电数据`;
    },

    filteredTableData() {
      if (!this.tableSearch) return this.tableData;
      const search = this.tableSearch.toLowerCase();
      return this.tableData.filter(item =>
        item.time.includes(search) ||
        item.realPower.toString().includes(search) ||
        item.predictedPower.toString().includes(search)
      );
    },

    // 安全的进度值，确保在0-100之间
    safeLoadingProgress() {
      return Math.max(0, Math.min(this.loadingProgress, 100));
    },

    // 统计数据
    maxPower() {
      if (!this.chartData?.real || this.chartData.real.length === 0) return '0';
      const max = Math.max(...this.chartData.real);
      return isNaN(max) ? '0' : max.toFixed(0);
    },

    maxPowerTime() {
      if (!this.chartData?.real || this.chartData.real.length === 0) return '--:--';
      const max = Math.max(...this.chartData.real);
      const maxIndex = this.chartData.real.indexOf(max);
      return this.formatHour(maxIndex);
    },

    avgPower() {
      if (!this.chartData?.real || this.chartData.real.length === 0) return '0';
      const sum = this.chartData.real.reduce((a, b) => a + b, 0);
      const avg = sum / this.chartData.real.length;
      return isNaN(avg) ? '0' : avg.toFixed(0);
    },

    predictionAccuracy() {
      if (!this.chartData?.real || !this.chartData?.predicted ||
        this.chartData.real.length === 0 || this.chartData.predicted.length === 0) return '0';

      let accurateCount = 0;
      for (let i = 0; i < this.chartData.real.length; i++) {
        const real = this.chartData.real[i] || 0;
        const predicted = this.chartData.predicted[i] || 0;
        if (real > 0) {
          const diff = Math.abs(real - predicted);
          if (diff <= real * 0.1) { // 误差在10%以内算准确
            accurateCount++;
          }
        }
      }
      const accuracy = (accurateCount / this.chartData.real.length) * 100;
      return isNaN(accuracy) ? '0' : accuracy.toFixed(1);
    },

    predictionError() {
      if (!this.chartData?.real || !this.chartData?.predicted ||
        this.chartData.real.length === 0 || this.chartData.predicted.length === 0) return '0';

      let totalError = 0;
      for (let i = 0; i < this.chartData.real.length; i++) {
        const real = this.chartData.real[i] || 0;
        const predicted = this.chartData.predicted[i] || 0;
        totalError += Math.abs(real - predicted);
      }
      const avgError = totalError / this.chartData.real.length;
      return isNaN(avgError) ? '0' : avgError.toFixed(0);
    },

    totalPower() {
      if (!this.chartData?.real || this.chartData.real.length === 0) return '0';
      const sum = this.chartData.real.reduce((a, b) => a + b, 0);
      const kwh = sum / 1000; // 转换为kWh
      return isNaN(kwh) ? '0' : kwh.toFixed(2);
    }
  },

  mounted() {
    this.updateCurrentTime();
    this.currentTimeInterval = setInterval(this.updateCurrentTime, 1000);

    // 默认加载今天的数据
    this.fetchData();
  },

  beforeDestroy() {
    if (this.currentTimeInterval) {
      clearInterval(this.currentTimeInterval);
    }

    if (this.chartInstance) {
      this.chartInstance.dispose();
      this.chartInstance = null;
    }
  },

  methods: {
    updateCurrentTime() {
      const now = new Date();
      this.currentTime = `${now.getFullYear()}-${(now.getMonth() + 1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}:${now.getSeconds().toString().padStart(2, '0')}`;
    },

    formatDate(date) {
      if (!date) return '';
      const d = new Date(date);
      return `${d.getFullYear()}-${(d.getMonth() + 1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`;
    },

    formatHour(hourIndex) {
      const hour = hourIndex % 24;
      return `${hour.toString().padStart(2, '0')}:00`;
    },

    async fetchData() {
      if (!this.selectedDate) {
        this.$message.warning('请先选择日期');
        return;
      }

      this.loading = true;
      this.loadingProgress = 0;

      // 模拟加载进度
      const progressInterval = setInterval(() => {
        if (this.loadingProgress < 90) {
          this.loadingProgress += 10;
        } else {
          clearInterval(progressInterval);
        }
      }, 100);

      try {
        const formattedDate = this.formatDate(this.selectedDate);
        console.log('请求参数:', { date: formattedDate, pv: this.selectedPV });

        const response = await getDataOfPV_point(formattedDate, this.selectedPV);
        console.log('API响应:', response);

        // 处理数据
        this.processData(response);

        // 等待DOM更新
        await this.$nextTick();

        // 渲染图表
        this.renderChart();

        // 生成表格数据
        this.generateTableData();

        this.loadingProgress = 100;
        this.$message.success('数据加载成功');
      } catch (error) {
        console.error('加载数据失败:', error);
        this.$message.error('数据加载失败: ' + (error.message || '未知错误'));

        // 使用示例数据
        this.useSampleData();
      } finally {
        setTimeout(() => {
          this.loading = false;
          this.loadingProgress = 0;
          clearInterval(progressInterval);
        }, 500);
      }
    },

    processData(data) {
      console.log('开始处理数据:', data);

      if (!data) {
        console.warn('数据为空，使用示例数据');
        throw new Error('数据为空');
      }

      const coefficient = this.currentStationInfo.coefficient;
      console.log('功率系数:', coefficient);

      let realData = [];
      let predictedData = [];

      // 尝试多种数据格式处理
      if (Array.isArray(data)) {
        console.log('数据是数组，长度:', data.length);

        // 尝试不同的索引位置
        if (data.length > 7 && Array.isArray(data[7])) {
          realData = data[7];
        } else if (data.length > 0 && Array.isArray(data[0])) {
          realData = data[0];
        }

        if (data.length > 4 && Array.isArray(data[4])) {
          predictedData = data[4];
        } else if (data.length > 1 && Array.isArray(data[1])) {
          predictedData = data[1];
        }
      } else if (typeof data === 'object') {
        console.log('数据是对象:', data);
        // 尝试从对象属性中获取数据
        realData = data.real || data.actual || data.data || [];
        predictedData = data.predicted || data.forecast || data.predict || [];
      }

      console.log('提取的原始数据 - real:', realData, 'predicted:', predictedData);

      // 应用功率系数并确保是数字
      const processedReal = realData.map(item => {
        const value = parseFloat(item) * coefficient;
        return isNaN(value) ? 0 : value;
      });

      const processedPredicted = predictedData.map(item => {
        const value = parseFloat(item) * coefficient;
        return isNaN(value) ? 0 : value;
      });

      console.log('处理后的数据 - real:', processedReal, 'predicted:', processedPredicted);

      // 确保数据长度为24
      while (processedReal.length < 24) processedReal.push(0);
      while (processedPredicted.length < 24) processedPredicted.push(0);

      this.chartData = {
        real: processedReal.slice(0, 24),
        predicted: processedPredicted.slice(0, 24)
      };

      console.log('最终chartData:', this.chartData);
    },

    useSampleData() {
      console.log('使用示例数据');

      const coefficient = this.currentStationInfo.coefficient;
      const real = [];
      const predicted = [];

      // 生成示例数据
      for (let i = 0; i < 24; i++) {
        let hourFactor;
        if (i >= 6 && i <= 18) {
          // 白天：正弦曲线
          const normalizedHour = (i - 6) / 12 * Math.PI;
          hourFactor = Math.sin(normalizedHour) * 0.8 + 0.2;
        } else {
          // 夜晚：基础值
          hourFactor = 0.1;
        }

        const baseValue = Math.random() * 100 + 50;
        const realValue = baseValue * hourFactor * coefficient / 100;
        const predictedValue = realValue * (0.9 + Math.random() * 0.2);

        real.push(parseFloat(realValue.toFixed(2)));
        predicted.push(parseFloat(predictedValue.toFixed(2)));
      }

      this.chartData = { real, predicted };
      console.log('示例数据:', this.chartData);

      // 等待DOM更新
      this.$nextTick(() => {
        this.renderChart();
        this.generateTableData();
      });
    },

    generateTableData() {
      if (!this.chartData) {
        console.warn('没有图表数据，无法生成表格数据');
        return;
      }

      const tableData = [];
      for (let i = 0; i < 24; i++) {
        const realPower = this.chartData.real[i] || 0;
        const predictedPower = this.chartData.predicted[i] || 0;
        const difference = predictedPower - realPower;

        // 计算准确率，确保在0-100之间
        let accuracy = 100;
        if (realPower > 0) {
          accuracy = Math.max(0, 100 - Math.abs(difference) / realPower * 100);
        }

        tableData.push({
          time: this.formatHour(i),
          realPower: parseFloat(realPower.toFixed(2)),
          predictedPower: parseFloat(predictedPower.toFixed(2)),
          difference: parseFloat(difference.toFixed(2)),
          accuracy: parseFloat(accuracy.toFixed(1))
        });
      }

      this.tableData = tableData;
      console.log('表格数据生成完成:', this.tableData);
    },

    renderChart() {
      // 确保DOM元素存在
      if (!this.$refs.chartContainer) {
        console.error('图表容器不存在');
        this.$nextTick(() => {
          setTimeout(() => this.renderChart(), 100);
        });
        return;
      }

      if (!this.chartData) {
        console.error('图表数据为空');
        return;
      }

      console.log('开始渲染图表，数据:', this.chartData);

      // 销毁旧实例
      if (this.chartInstance) {
        this.chartInstance.dispose();
        this.chartInstance = null;
      }

      // 确保容器有尺寸
      const container = this.$refs.chartContainer;
      if (container.offsetWidth === 0 || container.offsetHeight === 0) {
        console.warn('图表容器尺寸为0，等待布局完成');
        setTimeout(() => this.renderChart(), 100);
        return;
      }

      try {
        // 初始化ECharts
        this.chartInstance = echarts.init(container);

        // 生成时间标签
        const hours = [];
        for (let i = 0; i < 24; i++) {
          hours.push(`${i.toString().padStart(2, '0')}:00`);
        }

        // 准备数据，确保是有效的数字
        const realData = this.chartData.real.map(val => isNaN(val) ? 0 : val);
        const predictedData = this.chartData.predicted.map(val => isNaN(val) ? 0 : val);

        const option = {
          backgroundColor: 'transparent',
          tooltip: {
            trigger: 'axis',
            backgroundColor: 'rgba(255, 255, 255, 0.95)',
            borderColor: '#ddd',
            borderWidth: 1,
            textStyle: {
              color: '#333'
            },
            formatter: params => {
              const time = params[0].axisValue;
              let html = `<div style="font-weight: bold; margin-bottom: 8px;">时间: ${time}</div>`;

              params.forEach(item => {
                const color = item.color;
                const value = item.value;
                const seriesName = item.seriesName;

                html += `
                  <div style="display: flex; align-items: center; margin-bottom: 4px;">
                    <div style="width: 12px; height: 12px; border-radius: 50%; background: ${color}; margin-right: 8px;"></div>
                    <span>${seriesName}: </span>
                    <span style="font-weight: bold; margin-left: 8px;">${value} W</span>
                  </div>
                `;
              });

              return html;
            }
          },
          legend: {
            data: ['实际发电量', '预测发电量'],
            bottom: 10,
            textStyle: {
              fontSize: 14,
              color: '#606266'
            },
            itemWidth: 20,
            itemHeight: 12,
            icon: 'rect'
          },
          grid: {
            left: '3%',
            right: '4%',
            bottom: '15%',
            top: '10%',
            containLabel: true
          },
          xAxis: {
            type: 'category',
            data: hours,
            boundaryGap: false,
            axisLine: {
              lineStyle: {
                color: '#ddd'
              }
            },
            axisLabel: {
              color: '#606266',
              fontSize: 12,
              rotate: 45
            },
            axisTick: {
              show: false
            },
            splitLine: {
              lineStyle: {
                type: 'dashed',
                color: '#eee'
              }
            }
          },
          yAxis: {
            type: 'value',
            name: '发电功率 (W)',
            nameTextStyle: {
              color: '#606266',
              fontSize: 14
            },
            axisLine: {
              lineStyle: {
                color: '#ddd'
              }
            },
            axisLabel: {
              color: '#606266',
              fontSize: 12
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
              name: '实际发电量',
              type: 'line',
              data: realData,
              smooth: this.showSmoothLines,
              lineStyle: {
                width: 3,
                color: '#409EFF'
              },
              itemStyle: {
                color: '#409EFF'
              },
              areaStyle: {
                color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                  { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
                  { offset: 1, color: 'rgba(64, 158, 255, 0.05)' }
                ])
              },
              symbol: 'circle',
              symbolSize: 6
            },
            {
              name: '预测发电量',
              type: 'line',
              data: predictedData,
              smooth: this.showSmoothLines,
              lineStyle: {
                width: 3,
                type: 'dashed',
                color: '#E6A23C'
              },
              itemStyle: {
                color: '#E6A23C'
              },
              symbol: 'diamond',
              symbolSize: 8
            }
          ]
        };

        this.chartInstance.setOption(option, true);

        // 监听窗口大小变化
        const resizeHandler = () => {
          if (this.chartInstance) {
            this.chartInstance.resize();
          }
        };

        window.addEventListener('resize', resizeHandler);

        // 保存引用以便清理
        this._resizeHandler = resizeHandler;

        console.log('图表渲染完成');

      } catch (error) {
        console.error('ECharts初始化错误:', error);
        this.$message.error('图表渲染失败: ' + error.message);
      }
    },

    changeViewMode(mode) {
      this.viewMode = mode;
      // 这里可以添加切换视图的逻辑
      this.$message.info(`已切换到${mode === 'compare' ? '对比视图' : '单图模式'}`);
    },

    toggleSmoothLines() {
      if (this.chartInstance && this.chartData) {
        this.renderChart();
      }
    },

    exportData() {
      if (!this.hasData) {
        this.$message.warning('暂无数据可导出');
        return;
      }

      // 模拟导出数据
      const dataStr = JSON.stringify(this.tableData, null, 2);
      const dataUri = 'data:application/json;charset=utf-8,'+ encodeURIComponent(dataStr);

      const exportFileDefaultName = `${this.formatDate(this.selectedDate)}_${this.selectedPV}_数据.json`;

      const linkElement = document.createElement('a');
      linkElement.setAttribute('href', dataUri);
      linkElement.setAttribute('download', exportFileDefaultName);
      linkElement.click();

      this.$message.success('数据导出成功');
    },

    getStatusText(accuracy) {
      if (accuracy >= 95) return '优秀';
      if (accuracy >= 85) return '良好';
      if (accuracy >= 75) return '一般';
      return '较差';
    },

    getAccuracyColor(accuracy) {
      if (accuracy >= 90) return '#67C23A';
      if (accuracy >= 80) return '#E6A23C';
      return '#F56C6C';
    },

    // 调试方法
    testChart() {
      console.log('=== 测试图表渲染 ===');
      console.log('chartContainer ref:', this.$refs.chartContainer);
      console.log('chartInstance:', this.chartInstance);
      console.log('chartData:', this.chartData);
      console.log('hasData:', this.hasData);

      // 强制使用示例数据测试
      this.useSampleData();
    },

    logChartData() {
      console.log('当前图表数据:', this.chartData);
      if (this.chartData) {
        console.log('实际数据:', this.chartData.real);
        console.log('预测数据:', this.chartData.predicted);
      }
    }
  }
};
</script>

<style scoped>
.pv-data-analysis-container {
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
  min-height: 100vh;
}

/* 页面头部 */
.page-header {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  padding: 24px;
  border-left: 6px solid #409EFF;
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
  color: #FFB74D;
}

.header-title h1 {
  margin: 0;
  font-size: 28px;
  color: #303133;
  font-weight: 600;
}

.header-description p {
  margin: 0;
  color: #606266;
  font-size: 15px;
  line-height: 1.6;
}

/* 面板卡片通用样式 */
.panel-card {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  margin-bottom: 24px;
}

.panel-header {
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.panel-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
  font-size: 18px;
  font-weight: 600;
}

.panel-header i {
  color: #409EFF;
}

.time-info {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #909399;
  font-size: 14px;
}

/* 查询面板 */
.query-panel .panel-content {
  padding: 24px;
}

.query-form {
  display: flex;
  flex-wrap: wrap;
  gap: 24px;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 24px;
  border-bottom: 1px solid #ebeef5;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.form-label i {
  color: #409EFF;
}

/* 光伏站选项样式 */
.pv-option {
  display: flex;
  align-items: center;
  gap: 12px;
}

.pv-desc {
  margin-left: auto;
  font-size: 12px;
  color: #909399;
  background: #f5f7fa;
  padding: 2px 8px;
  border-radius: 10px;
}

/* 电站信息卡片 */
.station-info {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 20px;
}

.info-card {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 20px;
  background: #f8f9fa;
  border-radius: 12px;
  border: 1px solid #e4e7ed;
  transition: all 0.3s ease;
}

.info-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.info-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.info-icon i {
  font-size: 28px;
  color: white;
}

.info-content {
  flex: 1;
}

.info-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 4px;
}

.info-value {
  font-size: 24px;
  font-weight: 700;
  color: #303133;
  margin-bottom: 4px;
}

.info-value.status-active {
  color: #67C23A;
}

.info-desc {
  font-size: 13px;
  color: #606266;
}

/* 图表面板 */
.chart-header {
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
}

.chart-title {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-right: auto;
}

.chart-title i {
  font-size: 24px;
  color: #E6A23C;
}

.chart-title h2 {
  margin: 0;
  font-size: 18px;
  color: #303133;
  font-weight: 600;
}

.chart-subtitle {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 14px;
  color: #606266;
}

.chart-controls {
  display: flex;
  align-items: center;
  gap: 8px;
}

.chart-content {
  padding: 24px;
  min-height: 500px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.chart-wrapper {
  width: 100%;
  height: 400px;
  border: 1px solid #e4e7ed; /* 添加边框以便调试 */
  border-radius: 8px;
}

/* 加载状态 */
.chart-loading {
  width: 100%;
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.loading-content {
  text-align: center;
}

.loading-content i {
  font-size: 48px;
  color: #409EFF;
  margin-bottom: 16px;
}

.loading-content p {
  color: #606266;
  font-size: 16px;
  margin-bottom: 16px;
}

.loading-progress {
  width: 300px;
  margin: 0 auto;
}

.progress-text {
  display: block;
  text-align: center;
  margin-top: 8px;
  color: #409EFF;
  font-weight: 500;
}

/* 空状态 */
.chart-empty {
  width: 100%;
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.empty-content {
  text-align: center;
}

.empty-content i {
  font-size: 64px;
  color: #C0C4CC;
  margin-bottom: 16px;
}

.empty-content h3 {
  margin: 0 0 8px 0;
  color: #303133;
  font-size: 20px;
}

.empty-content p {
  margin: 0 0 16px 0;
  color: #606266;
  font-size: 14px;
}

/* 图表底部统计 */
.chart-footer {
  padding: 20px 24px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
}

.data-summary {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.summary-item {
  text-align: center;
  padding: 16px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.summary-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.summary-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.summary-time {
  font-size: 12px;
  color: #909399;
}

/* 数据表格面板 */
.table-header {
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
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
  font-size: 18px;
  font-weight: 600;
}

.table-content {
  padding: 24px;
}

/* 表格单元格样式 */
.time-cell {
  display: flex;
  align-items: center;
  gap: 8px;
}

.time-cell i {
  color: #409EFF;
}

.power-cell {
  display: flex;
  align-items: baseline;
  gap: 4px;
}

.power-value {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
}

.power-unit {
  font-size: 12px;
  color: #909399;
}

.accuracy-text {
  display: block;
  text-align: center;
  font-size: 12px;
  color: #606266;
  margin-top: 4px;
}

.status-cell {
  display: flex;
  align-items: center;
  gap: 8px;
}

.status-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.status-excellent {
  background-color: #67C23A;
}

.status-good {
  background-color: #E6A23C;
}

.status-fair {
  background-color: #F56C6C;
}

.status-poor {
  background-color: #909399;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .pv-data-analysis-container {
    padding: 12px;
  }

  .page-header,
  .panel-card {
    border-radius: 12px;
  }

  .header-title h1 {
    font-size: 24px;
  }

  .query-form {
    flex-direction: column;
    align-items: stretch;
  }

  .form-group {
    width: 100%;
  }

  .station-info {
    grid-template-columns: 1fr;
  }

  .chart-header {
    flex-direction: column;
    align-items: stretch;
  }

  .data-summary {
    grid-template-columns: 1fr 1fr;
  }

  .table-header {
    flex-direction: column;
    gap: 12px;
    align-items: stretch;
  }
}

@media (max-width: 480px) {
  .data-summary {
    grid-template-columns: 1fr;
  }

  .info-card {
    flex-direction: column;
    text-align: center;
  }

  .chart-content {
    padding: 12px;
  }

  .chart-wrapper {
    height: 300px;
  }
}
</style>
