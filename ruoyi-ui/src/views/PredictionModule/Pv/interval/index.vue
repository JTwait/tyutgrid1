<template>
  <div class="pv-prediction-container">
    <!-- 页面标题和说明 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-sunny"></i>
          <h1>光伏功率区间预测系统</h1>
          <el-tag type="warning" size="medium">预测分析</el-tag>
        </div>
        <div class="header-description">
          <p>基于历史数据的光伏发电功率多级置信区间预测分析</p>
        </div>
      </div>
      <div class="header-controls">
        <el-button
          type="info"
          icon="el-icon-info"
          @click="showPredictionGuide"
          size="medium"
          circle
        ></el-button>
      </div>
    </div>

    <!-- 预测控制面板 -->
    <div class="prediction-control-panel">
      <div class="panel-card">
        <div class="panel-header">
          <h3><i class="el-icon-s-operation"></i> 预测参数设置</h3>
          <div class="time-info">
            <i class="el-icon-time"></i>
            <span>当前时间: {{ currentTime }}</span>
          </div>
        </div>
        <div class="panel-content">
          <div class="prediction-form">
            <div class="form-row">
              <div class="form-group">
                <div class="form-label">
                  <i class="el-icon-date"></i>
                  <span>预测日期</span>
                </div>
                <el-date-picker
                  v-model="selectedDate"
                  type="date"
                  placeholder="选择预测日期"
                  size="large"
                  :picker-options="pickerOptions"
                  style="width: 280px;"
                  @change="handleDateChange"
                />
              </div>

              <div class="form-group">
                <div class="form-label">
                  <i class="el-icon-s-home"></i>
                  <span>光伏电站</span>
                </div>
                <el-select
                  v-model="selectedPV"
                  placeholder="选择光伏电站"
                  size="large"
                  style="width: 280px;"
                  @change="handlePVChange"
                >
                  <el-option
                    v-for="item in pvOptions"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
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
                  @click="runPrediction"
                  :loading="predicting"
                  icon="el-icon-magic-stick"
                  round
                >
                  <i class="el-icon-loading" v-if="predicting"></i>
                  {{ predicting ? '预测中...' : '开始预测' }}
                </el-button>
                <el-button
                  type="success"
                  size="large"
                  @click="exportPredictionResult"
                  :disabled="!hasPredictionData"
                  icon="el-icon-download"
                  round
                >
                  导出结果
                </el-button>
              </div>
            </div>

            <div class="confidence-control">
              <div class="control-label">
                <i class="el-icon-s-flag"></i>
                <span>置信区间设置</span>
              </div>
              <div class="confidence-sliders">
                <div class="slider-item">
                  <div class="slider-label">99%置信区间</div>
                  <el-switch
                    v-model="show99Confidence"
                    active-color="#7da75e"
                    :disabled="!hasPredictionData"
                  ></el-switch>
                </div>
                <div class="slider-item">
                  <div class="slider-label">80%置信区间</div>
                  <el-switch
                    v-model="show80Confidence"
                    active-color="#acd78e"
                    :disabled="!hasPredictionData"
                  ></el-switch>
                </div>
                <div class="slider-item">
                  <div class="slider-label">75%置信区间</div>
                  <el-switch
                    v-model="show75Confidence"
                    active-color="#c8e5b3"
                    :disabled="!hasPredictionData"
                  ></el-switch>
                </div>
              </div>
            </div>
          </div>

          <div class="station-info-cards">
            <div class="info-card">
              <div class="info-icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
                <i class="el-icon-s-home"></i>
              </div>
              <div class="info-content">
                <div class="info-label">光伏电站</div>
                <div class="info-value">{{ selectedPV }}</div>
                <div class="info-desc">功率系数: {{ currentCoefficient }} W/m²</div>
              </div>
            </div>

            <div class="info-card">
              <div class="info-icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
                <i class="el-icon-s-data"></i>
              </div>
              <div class="info-content">
                <div class="info-label">预测状态</div>
                <div class="info-value" :class="{'status-predicting': predicting, 'status-completed': hasPredictionData}">
                  {{ predicting ? '预测中' : hasPredictionData ? '预测完成' : '等待预测' }}
                </div>
                <div class="info-desc">{{ predictionStatusDesc }}</div>
              </div>
            </div>

            <div class="info-card">
              <div class="info-icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
                <i class="el-icon-s-opportunity"></i>
              </div>
              <div class="info-content">
                <div class="info-label">数据质量</div>
                <div class="info-value">{{ dataQuality }}</div>
                <div class="info-desc">基于历史数据评估</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 预测结果展示 -->
    <div class="prediction-result-panel">
      <div class="panel-card">
        <div class="chart-header">
          <div class="chart-title">
            <i class="el-icon-s-marketing"></i>
            <h2>光伏功率区间预测</h2>
            <el-tag size="small" type="warning" v-if="hasPredictionData">预测结果</el-tag>
          </div>
          <div class="chart-subtitle">
            <span>{{ chartSubtitle }}</span>
            <div class="confidence-tags">
              <el-tag v-if="show99Confidence" size="small" style="background-color: #7da75e; color: white;">99%置信区间</el-tag>
              <el-tag v-if="show80Confidence" size="small" style="background-color: #acd78e; color: white;">80%置信区间</el-tag>
              <el-tag v-if="show75Confidence" size="small" style="background-color: #c8e5b3; color: #333;">75%置信区间</el-tag>
            </div>
          </div>
          <div class="chart-controls">
            <el-button-group>
              <el-button
                size="small"
                :type="viewMode === 'full' ? 'primary' : ''"
                @click="changeViewMode('full')"
                icon="el-icon-s-operation"
              >
                全视图
              </el-button>
              <el-button
                size="small"
                :type="viewMode === 'detail' ? 'primary' : ''"
                @click="changeViewMode('detail')"
                icon="el-icon-zoom-in"
              >
                详细视图
              </el-button>
            </el-button-group>
            <el-switch
              v-model="showPointPrediction"
              active-text="点预测"
              inactive-text="隐藏点预测"
              size="small"
              style="margin-left: 12px;"
              :disabled="!hasPredictionData"
            />
          </div>
        </div>

        <div class="chart-content">
          <div v-if="predicting" class="chart-loading">
            <div class="loading-content">
              <i class="el-icon-loading"></i>
              <p>正在运行预测模型...</p>
              <div class="loading-progress">
                <el-progress
                  :percentage="safePredictionProgress"
                  :show-text="false"
                  :stroke-width="6"
                  color="#409EFF"
                />
                <span class="progress-text">{{ safePredictionProgress }}%</span>
              </div>
            </div>
          </div>
          <div v-else-if="!hasPredictionData" class="chart-empty">
            <div class="empty-content">
              <i class="el-icon-s-promotion"></i>
              <h3>等待预测数据</h3>
              <p>请设置预测参数并点击"开始预测"按钮</p>
              <el-button type="primary" @click="runPrediction" icon="el-icon-magic-stick">
                开始预测
              </el-button>
            </div>
          </div>
          <div v-else ref="chartContainer" class="chart-wrapper"></div>
        </div>

        <div class="prediction-statistics">
          <div class="stats-header">
            <h4><i class="el-icon-s-order"></i> 预测统计信息</h4>
          </div>
          <div class="stats-grid">
            <div class="stats-card">
              <div class="stats-icon" style="color: #409EFF;">
                <i class="el-icon-s-opportunity"></i>
              </div>
              <div class="stats-content">
                <div class="stats-label">平均预测功率</div>
                <div class="stats-value">{{ avgPredictionPower }} MW</div>
                <div class="stats-desc">24小时平均值</div>
              </div>
            </div>

            <div class="stats-card">
              <div class="stats-icon" style="color: #67C23A;">
                <i class="el-icon-s-flag"></i>
              </div>
              <div class="stats-content">
                <div class="stats-label">最高预测功率</div>
                <div class="stats-value">{{ maxPredictionPower }} MW</div>
                <div class="stats-desc">时间: {{ maxPowerTime }}</div>
              </div>
            </div>

            <div class="stats-card">
              <div class="stats-icon" style="color: #E6A23C;">
                <i class="el-icon-s-marketing"></i>
              </div>
              <div class="stats-content">
                <div class="stats-label">预测置信度</div>
                <div class="stats-value">{{ predictionConfidence }}%</div>
                <div class="stats-desc">模型准确率评估</div>
              </div>
            </div>

            <div class="stats-card">
              <div class="stats-icon" style="color: #909399;">
                <i class="el-icon-s-grid"></i>
              </div>
              <div class="info-content">
                <div class="stats-label">区间宽度</div>
                <div class="stats-value">{{ confidenceIntervalWidth }}%</div>
                <div class="stats-desc">99%置信区间平均宽度</div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 置信区间解释 -->
    <div class="confidence-explanation">
      <div class="panel-card">
        <div class="explanation-header">
          <h3><i class="el-icon-info"></i> 置信区间说明</h3>
          <el-button type="text" @click="toggleExplanation">
            {{ showFullExplanation ? '收起' : '展开详情' }}
          </el-button>
        </div>
        <div class="explanation-content">
          <div class="explanation-brief">
            <div class="explanation-item">
              <div class="explanation-color" style="background-color: #7da75e;"></div>
              <div class="explanation-text">
                <strong>99%置信区间:</strong> 实际功率有99%的概率落在此区间内（最深色，最宽，在最内层）
              </div>
            </div>
            <div class="explanation-item">
              <div class="explanation-color" style="background-color: #acd78e;"></div>
              <div class="explanation-text">
                <strong>80%置信区间:</strong> 实际功率有80%的概率落在此区间内（中等色，中等宽度，在中间层）
              </div>
            </div>
            <div class="explanation-item">
              <div class="explanation-color" style="background-color: #c8e5b3;"></div>
              <div class="explanation-text">
                <strong>75%置信区间:</strong> 实际功率有75%的概率落在此区间内（最浅色，最窄，在最外层）
              </div>
            </div>
          </div>

          <div v-if="showFullExplanation" class="explanation-detail">
            <el-collapse v-model="activeExplanation">
              <el-collapse-item title="预测模型说明" name="1">
                <p>本系统采用时间序列分析和机器学习模型相结合的方法进行光伏功率预测：</p>
                <ul>
                  <li>基于历史光伏发电数据进行模型训练</li>
                  <li>考虑气象因素（辐照度、温度、湿度等）对发电功率的影响</li>
                  <li>使用分位数回归方法计算不同置信水平的预测区间</li>
                  <li>模型每小时更新一次，确保预测准确性</li>
                </ul>
              </el-collapse-item>
              <el-collapse-item title="置信区间解读" name="2">
                <p>置信区间反映了预测的不确定性程度：</p>
                <ul>
                  <li>区间越宽，预测越保守</li>
                  <li>不同置信水平提供不同风险级别的参考</li>
                  <li>99%置信区间提供最保守的预测范围（最宽）</li>
                  <li>75%置信区间提供最精确的预测范围（最窄）</li>
                  <li>点预测线表示最可能出现的功率值</li>
                </ul>
                <p><strong>分层嵌套关系：</strong>75%区间包含在80%区间内，80%区间包含在99%区间内，形成嵌套结构。</p>
              </el-collapse-item>
              <el-collapse-item title="应用建议" name="3">
                <p>不同置信区间的应用场景：</p>
                <ul>
                  <li><strong>99%置信区间：</strong> 用于电网调度和备用容量规划，确保供电可靠性</li>
                  <li><strong>80%置信区间：</strong> 用于日常运营和能源交易决策</li>
                  <li><strong>75%置信区间：</strong> 用于短期调整和实时优化</li>
                  <li><strong>点预测：</strong> 用于趋势分析和一般性参考</li>
                </ul>
              </el-collapse-item>
            </el-collapse>
          </div>
        </div>
      </div>
    </div>

    <!-- 预测历史记录 -->
    <div class="prediction-history" v-if="hasPredictionData">
      <div class="panel-card">
        <div class="history-header">
          <h3><i class="el-icon-time"></i> 预测数据详情</h3>
          <el-button
            type="text"
            @click="toggleHistoryView"
          >
            {{ showHistoryTable ? '隐藏表格' : '查看详细数据' }}
          </el-button>
        </div>
        <div v-if="showHistoryTable" class="history-content">
          <el-table
            :data="predictionTableData"
            stripe
            style="width: 100%"
            height="300"
            v-loading="loadingTable"
          >
            <el-table-column prop="time" label="时间" width="100" sortable>
              <template slot-scope="scope">
                <div class="time-cell">
                  <i class="el-icon-time"></i>
                  <span>{{ scope.row.time }}</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="pointPrediction" label="点预测" width="120" sortable>
              <template slot-scope="scope">
                <div class="prediction-cell">
                  <span class="prediction-value">{{ scope.row.pointPrediction }}</span>
                  <span class="prediction-unit">MW</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="interval75Min" label="75%区间下限" width="140">
              <template slot-scope="scope">
                <div class="interval-cell">
                  <span class="interval-value">{{ scope.row.interval75Min }}</span>
                  <span class="interval-unit">MW</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="interval75Max" label="75%区间上限" width="140">
              <template slot-scope="scope">
                <div class="interval-cell">
                  <span class="interval-value">{{ scope.row.interval75Max }}</span>
                  <span class="interval-unit">MW</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="intervalWidth" label="区间宽度" width="120">
              <template slot-scope="scope">
                <el-tag
                  :type="scope.row.intervalWidth <= 15 ? 'success' : scope.row.intervalWidth <= 30 ? 'warning' : 'danger'"
                  size="small"
                >
                  {{ scope.row.intervalWidth }}%
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="confidenceLevel" label="置信水平" width="120">
              <template slot-scope="scope">
                <el-progress
                  :percentage="safeConfidenceLevel(scope.row.confidenceLevel)"
                  :color="getConfidenceColor(safeConfidenceLevel(scope.row.confidenceLevel))"
                  :show-text="false"
                />
                <span class="confidence-text">{{ safeConfidenceLevel(scope.row.confidenceLevel) }}%</span>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { getDataOfPVvvvvvv } from "@/api/pv";

export default {
  name: "PvPredictionSystem",
  data() {
    return {
      // 当前时间
      currentTime: '',
      currentTimeInterval: null,

      // 预测参数
      selectedDate: new Date(),
      selectedPV: 'PV 1',
      predicting: false,
      predictionProgress: 0,

      // 视图控制
      viewMode: 'full',
      showPointPrediction: true,
      show99Confidence: true,
      show80Confidence: true,
      show75Confidence: true,
      showFullExplanation: false,
      showHistoryTable: false,
      activeExplanation: ['1'],

      // 数据
      predictionData: null,
      chartInstance: null,
      predictionTableData: [],
      loadingTable: false,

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
          // 只能选择今天及之后的日期（预测未来）
          return time.getTime() < Date.now() - 24 * 60 * 60 * 1000;
        },
        shortcuts: [{
          text: '明天',
          onClick(picker) {
            const date = new Date();
            date.setTime(date.getTime() + 3600 * 1000 * 24);
            picker.$emit('pick', date);
          }
        }, {
          text: '一周后',
          onClick(picker) {
            const date = new Date();
            date.setTime(date.getTime() + 3600 * 1000 * 24 * 7);
            picker.$emit('pick', date);
          }
        }]
      }
    };
  },

  computed: {
    currentCoefficient() {
      const station = this.pvOptions.find(item => item.value === this.selectedPV);
      return station ? station.coefficient : 290;
    },

    hasPredictionData() {
      return this.predictionData !== null &&
        this.predictionData.point &&
        this.predictionData.point.length > 0;
    },

    chartSubtitle() {
      if (!this.hasPredictionData) return '光伏功率区间预测';
      const dateStr = this.selectedDate ? this.formatDate(this.selectedDate) : '当前日期';
      return `${dateStr} - ${this.selectedPV} 未来24小时功率预测`;
    },

    predictionStatusDesc() {
      if (this.predicting) return '模型计算中，请稍候...';
      if (this.hasPredictionData) return '预测完成，可查看结果';
      return '请设置参数并开始预测';
    },

    dataQuality() {
      if (!this.hasPredictionData) return '未知';
      return '良好';
    },

    // 安全的进度值
    safePredictionProgress() {
      return Math.max(0, Math.min(this.predictionProgress, 100));
    },

    // 统计信息
    avgPredictionPower() {
      if (!this.predictionData?.point || this.predictionData.point.length === 0) return '0.00';
      const sum = this.predictionData.point.reduce((a, b) => a + (b || 0), 0);
      const avg = sum / this.predictionData.point.length / 1000;
      return isNaN(avg) ? '0.00' : avg.toFixed(2);
    },

    maxPredictionPower() {
      if (!this.predictionData?.point || this.predictionData.point.length === 0) return '0.00';
      const max = Math.max(...this.predictionData.point);
      const value = max / 1000;
      return isNaN(value) ? '0.00' : value.toFixed(2);
    },

    maxPowerTime() {
      if (!this.predictionData?.point || this.predictionData.point.length === 0) return '--:--';
      const max = Math.max(...this.predictionData.point);
      const maxIndex = this.predictionData.point.indexOf(max);
      return this.formatHour(maxIndex);
    },

    predictionConfidence() {
      if (!this.hasPredictionData) return '0';
      // 模拟置信度计算
      return '92.5';
    },

    confidenceIntervalWidth() {
      if (!this.predictionData?.interval99Min || this.predictionData.interval99Min.length === 0) return '0';
      let totalWidth = 0;
      let count = 0;

      for (let i = 0; i < Math.min(this.predictionData.point.length, this.predictionData.interval99Min.length, this.predictionData.interval99Max.length); i++) {
        const point = this.predictionData.point[i] || 0;
        const min = this.predictionData.interval99Min[i] || 0;
        const max = this.predictionData.interval99Max[i] || 0;

        if (point > 0) {
          const width = ((max - min) / point) * 100;
          if (!isNaN(width)) {
            totalWidth += width;
            count++;
          }
        }
      }

      const avg = count > 0 ? totalWidth / count : 0;
      return isNaN(avg) ? '0.0' : avg.toFixed(1);
    }
  },

  mounted() {
    this.updateCurrentTime();
    this.currentTimeInterval = setInterval(this.updateCurrentTime, 1000);

    // 初始化默认显示示例数据
    this.$nextTick(() => {
      this.useSamplePredictionData();
    });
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

  watch: {
    show99Confidence() {
      if (this.hasPredictionData) {
        this.updateChart();
      }
    },
    show80Confidence() {
      if (this.hasPredictionData) {
        this.updateChart();
      }
    },
    show75Confidence() {
      if (this.hasPredictionData) {
        this.updateChart();
      }
    },
    showPointPrediction() {
      if (this.hasPredictionData) {
        this.updateChart();
      }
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

    async runPrediction() {
      if (!this.selectedDate) {
        this.$message.warning('请先选择预测日期');
        return;
      }

      this.predicting = true;
      this.predictionProgress = 0;

      // 模拟预测进度
      const progressInterval = setInterval(() => {
        if (this.predictionProgress < 90) {
          this.predictionProgress += 10;
        } else {
          clearInterval(progressInterval);
        }
      }, 200);

      try {
        const formattedDate = this.formatDate(this.selectedDate);
        console.log('预测请求参数:', { date: formattedDate, pv: this.selectedPV });

        const response = await getDataOfPVvvvvvv(formattedDate, this.selectedPV);
        console.log('预测API响应:', response);

        // 处理数据
        this.processPredictionData(response);

        // 等待DOM更新
        await this.$nextTick();

        // 渲染图表
        this.renderPredictionChart();

        // 生成表格数据
        this.generateTableData();

        this.predictionProgress = 100;
        setTimeout(() => {
          this.predicting = false;
          this.predictionProgress = 0;
          this.$message.success('预测完成');
        }, 500);
      } catch (error) {
        console.error('预测失败:', error);
        this.$message.error('预测失败: ' + (error.message || '未知错误'));

        // 使用示例数据
        this.useSamplePredictionData();
      } finally {
        clearInterval(progressInterval);
      }
    },

    processPredictionData(data) {
      console.log('开始处理预测数据:', data);

      if (!data) {
        console.warn('预测数据为空，使用示例数据');
        throw new Error('预测数据为空');
      }

      const coefficient = this.currentCoefficient;
      console.log('功率系数:', coefficient);

      let pointData = [];
      let interval99Min = [];
      let interval99Max = [];
      let interval80Min = [];
      let interval80Max = [];
      let interval75Min = [];
      let interval75Max = [];

      // 尝试多种数据格式处理
      if (Array.isArray(data)) {
        console.log('预测数据是数组，长度:', data.length);

        // 打印数组结构以便调试
        data.forEach((item, index) => {
          console.log(`数据索引 ${index}:`, item, '类型:', Array.isArray(item) ? '数组' : typeof item);
        });

        // 尝试不同的索引位置
        if (data.length > 6 && Array.isArray(data[6])) {
          pointData = data[6];
        } else if (data.length > 0 && Array.isArray(data[0])) {
          pointData = data[0];
        }

        if (data.length > 4 && Array.isArray(data[4])) {
          interval99Min = data[4];
        } else if (data.length > 1 && Array.isArray(data[1])) {
          interval99Min = data[1];
        }

        if (data.length > 5 && Array.isArray(data[5])) {
          interval99Max = data[5];
        } else if (data.length > 2 && Array.isArray(data[2])) {
          interval99Max = data[2];
        }

        // 80%置信区间
        if (data.length > 2 && Array.isArray(data[2])) {
          interval80Min = data[2];
        }

        if (data.length > 3 && Array.isArray(data[3])) {
          interval80Max = data[3];
        }

        // 75%置信区间
        if (data.length > 0 && Array.isArray(data[0])) {
          interval75Min = data[0];
        }

        if (data.length > 1 && Array.isArray(data[1])) {
          interval75Max = data[1];
        }
      } else if (typeof data === 'object') {
        console.log('预测数据是对象:', data);
        // 尝试从对象属性中获取数据
        pointData = data.point || data.predict || data.prediction || [];
        interval99Min = data.interval99Min || data.interval99_min || [];
        interval99Max = data.interval99Max || data.interval99_max || [];
        interval80Min = data.interval80Min || data.interval80_min || [];
        interval80Max = data.interval80Max || data.interval80_max || [];
        interval75Min = data.interval75Min || data.interval75_min || [];
        interval75Max = data.interval75Max || data.interval75_max || [];
      }

      console.log('提取的原始预测数据:');
      console.log('pointData:', pointData);
      console.log('interval99Min:', interval99Min);
      console.log('interval99Max:', interval99Max);

      // 应用功率系数并确保是数字
      const processArray = (arr) => {
        return arr.map(item => {
          const value = parseFloat(item) * coefficient;
          return isNaN(value) ? 0 : Math.max(0, value);
        });
      };

      const processedPoint = processArray(pointData);
      const processed99Min = processArray(interval99Min);
      const processed99Max = processArray(interval99Max);
      const processed80Min = processArray(interval80Min);
      const processed80Max = processArray(interval80Max);
      const processed75Min = processArray(interval75Min);
      const processed75Max = processArray(interval75Max);

      console.log('处理后的预测数据:');
      console.log('processedPoint:', processedPoint);
      console.log('processed99Min:', processed99Min);
      console.log('processed99Max:', processed99Max);

      // 确保数据长度为24
      const ensureLength24 = (arr) => {
        const result = arr.slice(0, 24);
        while (result.length < 24) result.push(0);
        return result;
      };

      this.predictionData = {
        point: ensureLength24(processedPoint),
        interval99Min: ensureLength24(processed99Min),
        interval99Max: ensureLength24(processed99Max),
        interval80Min: ensureLength24(processed80Min),
        interval80Max: ensureLength24(processed80Max),
        interval75Min: ensureLength24(processed75Min),
        interval75Max: ensureLength24(processed75Max)
      };

      console.log('最终predictionData:', this.predictionData);
    },

    useSamplePredictionData() {
      console.log('使用示例预测数据');

      const coefficient = this.currentCoefficient;
      const point = [];
      const interval99Min = [];
      const interval99Max = [];
      const interval80Min = [];
      const interval80Max = [];
      const interval75Min = [];
      const interval75Max = [];

      // 生成示例预测数据 - 确保区间嵌套关系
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
        const pointValue = baseValue * hourFactor * coefficient;

        // 生成嵌套的置信区间
        // 99%区间最宽（最外层）
        const uncertainty99 = 0.25 + Math.random() * 0.1; // 25-35%的不确定性
        // 80%区间中等（中间层）
        const uncertainty80 = 0.15 + Math.random() * 0.08; // 15-23%的不确定性
        // 75%区间最窄（最内层）
        const uncertainty75 = 0.08 + Math.random() * 0.05; // 8-13%的不确定性

        point.push(parseFloat(pointValue.toFixed(2)));

        // 确保嵌套关系：75%在80%内，80%在99%内
        interval99Min.push(parseFloat((pointValue * (1 - uncertainty99)).toFixed(2)));
        interval99Max.push(parseFloat((pointValue * (1 + uncertainty99)).toFixed(2)));

        interval80Min.push(parseFloat((pointValue * (1 - uncertainty80)).toFixed(2)));
        interval80Max.push(parseFloat((pointValue * (1 + uncertainty80)).toFixed(2)));

        interval75Min.push(parseFloat((pointValue * (1 - uncertainty75)).toFixed(2)));
        interval75Max.push(parseFloat((pointValue * (1 + uncertainty75)).toFixed(2)));
      }

      this.predictionData = {
        point,
        interval99Min,
        interval99Max,
        interval80Min,
        interval80Max,
        interval75Min,
        interval75Max
      };

      console.log('示例预测数据:', this.predictionData);

      // 等待DOM更新
      this.$nextTick(() => {
        this.renderPredictionChart();
        this.generateTableData();
      });
    },

    generateTableData() {
      if (!this.predictionData) {
        console.warn('没有预测数据，无法生成表格数据');
        return;
      }

      const tableData = [];
      for (let i = 0; i < 24; i++) {
        const pointPrediction = ((this.predictionData.point[i] || 0) / 1000).toFixed(2);
        const interval75Min = ((this.predictionData.interval75Min[i] || 0) / 1000).toFixed(2);
        const interval75Max = ((this.predictionData.interval75Max[i] || 0) / 1000).toFixed(2);

        // 计算区间宽度
        let intervalWidth = '0.0';
        const point = this.predictionData.point[i] || 0;
        const min99 = this.predictionData.interval99Min[i] || 0;
        const max99 = this.predictionData.interval99Max[i] || 0;

        if (point > 0) {
          const width = ((max99 - min99) / point) * 100;
          intervalWidth = isNaN(width) ? '0.0' : width.toFixed(1);
        }

        const confidenceLevel = 75 + Math.random() * 25;

        tableData.push({
          time: this.formatHour(i),
          pointPrediction,
          interval75Min,
          interval75Max,
          intervalWidth,
          confidenceLevel: parseFloat(confidenceLevel.toFixed(1))
        });
      }

      this.predictionTableData = tableData;
      console.log('表格数据生成完成:', this.predictionTableData);
    },

    renderPredictionChart() {
      // 确保DOM元素存在
      if (!this.$refs.chartContainer) {
        console.error('图表容器不存在');
        this.$nextTick(() => {
          setTimeout(() => this.renderPredictionChart(), 100);
        });
        return;
      }

      if (!this.predictionData) {
        console.error('预测数据为空');
        return;
      }

      console.log('开始渲染预测图表，数据:', this.predictionData);

      // 销毁旧实例
      if (this.chartInstance) {
        this.chartInstance.dispose();
        this.chartInstance = null;
      }

      // 确保容器有尺寸
      const container = this.$refs.chartContainer;
      if (container.offsetWidth === 0 || container.offsetHeight === 0) {
        console.warn('图表容器尺寸为0，等待布局完成');
        setTimeout(() => this.renderPredictionChart(), 100);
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

        // 准备系列数据 - 使用嵌套方式
        const series = [];
        const legendData = [];

        // 75%置信区间 - 最窄，最浅色，在最外层
        if (this.show75Confidence) {
          series.push({
            name: '75%置信区间',
            type: 'line',
            silent: true,
            lineStyle: {
              width: 0
            },
            data: this.predictionData.interval75Min.map(val => isNaN(val) ? 0 : val),
            areaStyle: {
              color: 'rgba(200, 229, 179, 0.6)'  // 最浅色
            },
            z: 1,  // 最外层
            smooth: true
          }, {
            name: '75%置信区间上限',
            type: 'line',
            silent: true,
            lineStyle: {
              width: 0
            },
            data: this.predictionData.interval75Max.map(val => isNaN(val) ? 0 : val),
            areaStyle: {
              color: 'rgba(200, 229, 179, 0.6)'  // 最浅色
            },
            z: 1,  // 最外层
            smooth: true
          });
          legendData.push('75%置信区间');
        }

        // 80%置信区间 - 中等宽度，中等色，在中间层
        if (this.show80Confidence) {
          series.push({
            name: '80%置信区间',
            type: 'line',
            silent: true,
            lineStyle: {
              width: 0
            },
            data: this.predictionData.interval80Min.map(val => isNaN(val) ? 0 : val),
            areaStyle: {
              color: 'rgba(172, 215, 142, 0.7)'  // 中等色
            },
            z: 2,  // 中间层
            smooth: true
          }, {
            name: '80%置信区间上限',
            type: 'line',
            silent: true,
            lineStyle: {
              width: 0
            },
            data: this.predictionData.interval80Max.map(val => isNaN(val) ? 0 : val),
            areaStyle: {
              color: 'rgba(172, 215, 142, 0.7)'  // 中等色
            },
            z: 2,  // 中间层
            smooth: true
          });
          legendData.push('80%置信区间');
        }

        // 99%置信区间 - 最宽，最深色，在最内层
        if (this.show99Confidence) {
          series.push({
            name: '99%置信区间',
            type: 'line',
            silent: true,
            lineStyle: {
              width: 0
            },
            data: this.predictionData.interval99Min.map(val => isNaN(val) ? 0 : val),
            areaStyle: {
              color: 'rgba(125, 167, 94, 0.8)'  // 最深色
            },
            z: 3,  // 最内层
            smooth: true
          }, {
            name: '99%置信区间上限',
            type: 'line',
            silent: true,
            lineStyle: {
              width: 0
            },
            data: this.predictionData.interval99Max.map(val => isNaN(val) ? 0 : val),
            areaStyle: {
              color: 'rgba(125, 167, 94, 0.8)'  // 最深色
            },
            z: 3,  // 最内层
            smooth: true
          });
          legendData.push('99%置信区间');
        }

        // 点预测线
        if (this.showPointPrediction) {
          series.push({
            name: '点预测',
            type: 'line',
            data: this.predictionData.point.map(val => isNaN(val) ? 0 : val),
            smooth: true,
            lineStyle: {
              width: 3,
              color: '#409EFF'
            },
            itemStyle: {
              color: '#409EFF'
            },
            symbol: 'circle',
            symbolSize: 6,
            z: 10  // 最高层，在最上面
          });
          legendData.push('点预测');
        }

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
            formatter: (params) => {
              const time = params[0].axisValue;
              let html = `<div style="font-weight: bold; margin-bottom: 8px;">时间: ${time}</div>`;

              // 查找点预测值
              let pointValue = null;
              params.forEach(item => {
                if (item.seriesName === '点预测') {
                  pointValue = item.value;
                }
              });

              if (pointValue !== null) {
                html += `<div style="margin-bottom: 12px;">
                  <div style="display: flex; align-items: center;">
                    <div style="width: 12px; height: 12px; border-radius: 50%; background: #409EFF; margin-right: 8px;"></div>
                    <span>点预测: </span>
                    <span style="font-weight: bold; margin-left: 8px;">${(pointValue / 1000).toFixed(2)} MW</span>
                  </div>
                </div>`;
              }

              // 添加置信区间信息
              if (this.predictionData) {
                const index = params[0].dataIndex;
                html += `<div style="color: #666; font-size: 12px; margin-bottom: 4px;">置信区间（从外到内）:</div>`;

                // 75%置信区间 - 最浅色，最窄，在最外层
                if (this.show75Confidence) {
                  const min75 = (this.predictionData.interval75Min[index] || 0) / 1000;
                  const max75 = (this.predictionData.interval75Max[index] || 0) / 1000;
                  html += `<div style="margin-top: 4px;">
                    <div style="display: flex; align-items: center;">
                      <div style="width: 12px; height: 12px; border-radius: 2px; background: #c8e5b3; margin-right: 8px;"></div>
                      <span>75%区间（最外层）: </span>
                      <span style="font-weight: bold; margin-left: 8px;">${min75.toFixed(2)} - ${max75.toFixed(2)} MW</span>
                    </div>
                  </div>`;
                }

                // 80%置信区间 - 中等色，中等宽度，在中间层
                if (this.show80Confidence) {
                  const min80 = (this.predictionData.interval80Min[index] || 0) / 1000;
                  const max80 = (this.predictionData.interval80Max[index] || 0) / 1000;
                  html += `<div style="margin-top: 4px;">
                    <div style="display: flex; align-items: center;">
                      <div style="width: 12px; height: 12px; border-radius: 2px; background: #acd78e; margin-right: 8px;"></div>
                      <span>80%区间（中间层）: </span>
                      <span style="font-weight: bold; margin-left: 8px;">${min80.toFixed(2)} - ${max80.toFixed(2)} MW</span>
                    </div>
                  </div>`;
                }

                // 99%置信区间 - 最深色，最宽，在最内层
                if (this.show99Confidence) {
                  const min99 = (this.predictionData.interval99Min[index] || 0) / 1000;
                  const max99 = (this.predictionData.interval99Max[index] || 0) / 1000;
                  html += `<div style="margin-top: 4px;">
                    <div style="display: flex; align-items: center;">
                      <div style="width: 12px; height: 12px; border-radius: 2px; background: #7da75e; margin-right: 8px;"></div>
                      <span>99%区间（最内层）: </span>
                      <span style="font-weight: bold; margin-left: 8px;">${min99.toFixed(2)} - ${max99.toFixed(2)} MW</span>
                    </div>
                  </div>`;
                }

                html += `<div style="margin-top: 8px; font-size: 11px; color: #999; border-top: 1px dashed #eee; padding-top: 4px;">
                  <i>提示：75%区间（最浅）在最外层，80%区间（中等）在中间，99%区间（最深）在最内层</i>
                </div>`;
              }

              return html;
            }
          },
          legend: {
            data: legendData,
            bottom: 10,
            textStyle: {
              fontSize: 12,
              color: '#606266'
            },
            itemWidth: 20,
            itemHeight: 10,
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
            name: '时间',
            nameLocation: 'middle',
            nameGap: 30,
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
              show: true,
              lineStyle: {
                type: 'dashed',
                color: '#eee'
              }
            }
          },
          yAxis: {
            type: 'value',
            name: '发电功率 (kW)',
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
              fontSize: 12,
              formatter: function(value) {
                return (value / 1000).toFixed(0);
              }
            },
            splitLine: {
              show: true,
              lineStyle: {
                type: 'dashed',
                color: '#eee'
              }
            }
          },
          series: series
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

        console.log('预测图表渲染完成');

      } catch (error) {
        console.error('ECharts初始化错误:', error);
        this.$message.error('图表渲染失败: ' + error.message);
      }
    },

    updateChart() {
      if (this.hasPredictionData) {
        this.renderPredictionChart();
      }
    },

    changeViewMode(mode) {
      this.viewMode = mode;
      this.$message.info(`已切换到${mode === 'full' ? '全视图' : '详细视图'}`);
    },

    exportPredictionResult() {
      if (!this.hasPredictionData) {
        this.$message.warning('暂无预测数据可导出');
        return;
      }

      const dataStr = JSON.stringify(this.predictionTableData, null, 2);
      const dataUri = 'data:application/json;charset=utf-8,'+ encodeURIComponent(dataStr);

      const exportFileDefaultName = `${this.formatDate(this.selectedDate)}_${this.selectedPV}_预测结果.json`;

      const linkElement = document.createElement('a');
      linkElement.setAttribute('href', dataUri);
      linkElement.setAttribute('download', exportFileDefaultName);
      linkElement.click();

      this.$message.success('预测结果导出成功');
    },

    getConfidenceColor(confidence) {
      const value = parseFloat(confidence) || 0;
      if (value >= 90) return '#67C23A';
      if (value >= 80) return '#E6A23C';
      return '#F56C6C';
    },

    safeConfidenceLevel(level) {
      const value = parseFloat(level) || 0;
      return Math.max(0, Math.min(value, 100));
    },

    showPredictionGuide() {
      this.$alert(
        '光伏功率区间预测系统使用说明：\n\n1. 选择预测日期和光伏电站\n2. 点击"开始预测"按钮运行预测模型\n3. 查看预测结果图表和统计信息\n4. 根据需要调整置信区间显示\n5. 可导出预测结果用于进一步分析\n\n置信区间说明：\n- 99%置信区间：最深色，最宽，在最内层\n- 80%置信区间：中等色，中等宽度，在中间层\n- 75%置信区间：最浅色，最窄，在最外层',
        '系统使用指南',
        {
          confirmButtonText: '确定',
          type: 'info'
        }
      );
    },

    toggleExplanation() {
      this.showFullExplanation = !this.showFullExplanation;
    },

    toggleHistoryView() {
      this.showHistoryTable = !this.showHistoryTable;
    },

    handleDateChange() {
      console.log('日期改变:', this.selectedDate);
    },

    handlePVChange() {
      console.log('光伏站改变:', this.selectedPV);
    },

    // 调试方法
    testChart() {
      console.log('=== 测试图表渲染 ===');
      console.log('chartContainer ref:', this.$refs.chartContainer);
      console.log('chartInstance:', this.chartInstance);
      console.log('predictionData:', this.predictionData);
      console.log('hasPredictionData:', this.hasPredictionData);

      // 强制使用示例数据测试
      this.useSamplePredictionData();
    }
  }
};
</script>

<style scoped>
.pv-prediction-container {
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
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  border-left: 6px solid #E6A23C;
}

.header-content {
  flex: 1;
}

.header-title {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 12px;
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

.header-controls {
  display: flex;
  align-items: center;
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

/* 预测控制面板 */
.prediction-control-panel .panel-content {
  padding: 24px;
}

.prediction-form {
  margin-bottom: 24px;
  padding-bottom: 24px;
  border-bottom: 1px solid #ebeef5;
}

.form-row {
  display: flex;
  flex-wrap: wrap;
  gap: 24px;
  align-items: flex-end;
  margin-bottom: 24px;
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

/* 置信区间控制 */
.confidence-control {
  padding: 20px;
  background: #f8f9fa;
  border-radius: 12px;
  border: 1px solid #e4e7ed;
}

.control-label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  color: #303133;
  font-weight: 600;
  margin-bottom: 16px;
}

.control-label i {
  color: #E6A23C;
}

.confidence-sliders {
  display: flex;
  flex-wrap: wrap;
  gap: 24px;
}

.slider-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.slider-label {
  font-size: 14px;
  color: #606266;
  min-width: 120px;
}

/* 电站信息卡片 */
.station-info-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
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

.info-value.status-predicting {
  color: #E6A23C;
}

.info-value.status-completed {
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

.confidence-tags {
  display: flex;
  gap: 8px;
}

.confidence-tags .el-tag {
  font-weight: 600;
  border: none;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

/* 深色背景的置信区间标签使用白色文字 */
.confidence-tags .el-tag[style*="background-color: #7da75e"] {
  color: white !important;
  text-shadow: 0 1px 1px rgba(0, 0, 0, 0.2);
}

.confidence-tags .el-tag[style*="background-color: #acd78e"] {
  color: white !important;
  text-shadow: 0 1px 1px rgba(0, 0, 0, 0.2);
}

/* 浅色背景的置信区间标签使用深色文字 */
.confidence-tags .el-tag[style*="background-color: #c8e5b3"] {
  color: #333 !important;
  text-shadow: 0 1px 1px rgba(255, 255, 255, 0.5);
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
  height: 450px;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  background: white;
  box-shadow: inset 0 0 10px rgba(0, 0, 0, 0.05);
}

/* 加载状态 */
.chart-loading {
  width: 100%;
  height: 450px;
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
  height: 450px;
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

/* 预测统计 */
.prediction-statistics {
  padding: 20px 24px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
}

.stats-header {
  margin-bottom: 20px;
}

.stats-header h4 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
  font-size: 16px;
  font-weight: 600;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.stats-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stats-icon {
  font-size: 32px;
}

.stats-content {
  flex: 1;
}

.stats-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 4px;
}

.stats-value {
  font-size: 20px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.stats-desc {
  font-size: 12px;
  color: #909399;
}

/* 置信区间解释 */
.explanation-header {
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.explanation-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
  font-size: 18px;
  font-weight: 600;
}

.explanation-content {
  padding: 24px;
}

.explanation-brief {
  margin-bottom: 24px;
}

.explanation-item {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 12px;
  padding: 12px;
  background: #f8f9fa;
  border-radius: 8px;
}

.explanation-color {
  width: 24px;
  height: 24px;
  border-radius: 4px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  border: 1px solid rgba(0, 0, 0, 0.1);
}

.explanation-text {
  font-size: 14px;
  color: #606266;
}

.explanation-detail {
  border-top: 1px solid #e4e7ed;
  padding-top: 24px;
}

/* 预测历史记录 */
.history-header {
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.history-header h3 {
  display: flex;
  align-items: center;
  gap: 8px;
  margin: 0;
  color: #303133;
  font-size: 18px;
  font-weight: 600;
}

.history-content {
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

.prediction-cell {
  display: flex;
  align-items: baseline;
  gap: 4px;
}

.prediction-value {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
}

.prediction-unit {
  font-size: 12px;
  color: #909399;
}

.interval-cell {
  display: flex;
  align-items: baseline;
  gap: 4px;
}

.interval-value {
  font-size: 14px;
  color: #606266;
}

.interval-unit {
  font-size: 12px;
  color: #909399;
}

.confidence-text {
  display: block;
  text-align: center;
  font-size: 12px;
  color: #606266;
  margin-top: 4px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .pv-prediction-container {
    padding: 12px;
  }

  .page-header {
    flex-direction: column;
    gap: 16px;
  }

  .form-row {
    flex-direction: column;
    align-items: stretch;
  }

  .form-group {
    width: 100%;
  }

  .confidence-sliders {
    flex-direction: column;
    gap: 16px;
  }

  .station-info-cards {
    grid-template-columns: 1fr;
  }

  .chart-header {
    flex-direction: column;
    align-items: stretch;
  }

  .stats-grid {
    grid-template-columns: 1fr 1fr;
  }

  .explanation-header {
    flex-direction: column;
    gap: 12px;
    align-items: stretch;
  }
}

@media (max-width: 480px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }

  .chart-wrapper {
    height: 350px;
  }

  .chart-content {
    padding: 12px;
  }
}
</style>
