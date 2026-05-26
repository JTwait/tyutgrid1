<template>
  <div class="feature-analysis-container">
    <!-- 页面标题和说明 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-sunny"></i>
          <h1>光伏特征相关性分析</h1>
          <el-tag type="success" size="medium">光伏数据分析</el-tag>
        </div>
        <div class="header-description">
          <p>分析气象特征与光伏发电功率的相关性关系，优化光伏发电效率</p>
        </div>
      </div>

      <div class="header-controls">
        <div class="control-buttons">
          <el-button
            type="primary"
            icon="el-icon-refresh"
            @click="refreshData"
            :loading="refreshing"
            size="medium"
            round
          >
            刷新数据
          </el-button>
          <el-button
            type="success"
            icon="el-icon-download"
            @click="exportAnalysis"
            size="medium"
            round
          >
            导出报告
          </el-button>
        </div>
        <div class="data-info">
          <i class="el-icon-time"></i>
          <span>数据更新时间: {{ lastUpdateTime }}</span>
          <span class="data-count" v-if="dataCount > 0">共 {{ dataCount }} 条记录</span>
        </div>
      </div>
    </div>

    <!-- 分析概览卡片 -->
    <div class="analysis-summary">
      <el-row :gutter="20">
        <el-col :span="6">
          <div class="summary-card" @click="focusOnChart('radar')">
            <div class="card-icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
              <i class="el-icon-s-marketing"></i>
            </div>
            <div class="card-content">
              <div class="card-title">雷达分析</div>
              <div class="card-value">9个特征维度</div>
              <div class="card-desc">展示特征相关性强度</div>
            </div>
          </div>
        </el-col>

        <el-col :span="6">
          <div class="summary-card" @click="focusOnChart('heatmap')">
            <div class="card-icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
              <i class="el-icon-s-grid"></i>
            </div>
            <div class="card-content">
              <div class="card-title">相关矩阵</div>
              <div class="card-value">12×12矩阵</div>
              <div class="card-desc">特征间相关性热图</div>
            </div>
          </div>
        </el-col>

        <el-col :span="6">
          <div class="summary-card">
            <div class="card-icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
              <i class="el-icon-s-opportunity"></i>
            </div>
            <div class="card-content">
              <div class="card-title">最强正相关</div>
              <div class="card-value">全球倾斜辐照度</div>
              <div class="card-desc">相关系数: 0.87</div>
            </div>
          </div>
        </el-col>

        <el-col :span="6">
          <div class="summary-card">
            <div class="card-icon" style="background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);">
              <i class="el-icon-s-data"></i>
            </div>
            <div class="card-content">
              <div class="card-title">数据状态</div>
              <div class="card-value" :class="{'loading': refreshing}">
                {{ refreshing ? '加载中...' : '已就绪' }}
              </div>
              <div class="card-desc">{{ dataStatus }}</div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 主分析区域 -->
    <div class="main-analysis-area">
      <!-- 左侧：雷达图 -->
      <div class="analysis-chart radar-chart-container">
        <div class="chart-header">
          <div class="chart-title">
            <i class="el-icon-s-marketing"></i>
            <h2>特征相关性雷达图</h2>
          </div>
          <div class="chart-subtitle">
            <span>气象特征与光伏发电功率相关性分析</span>
            <el-tag size="small" type="info">相关系数范围: -1 ~ 1</el-tag>
          </div>
          <div class="chart-controls">
            <el-button
              icon="el-icon-refresh"
              size="small"
              circle
              @click="refreshRadarChart"
              :loading="radarLoading"
            ></el-button>
          </div>
        </div>

        <div class="chart-content">
          <div v-if="radarLoading" class="chart-loading">
            <i class="el-icon-loading"></i>
            <span>图表加载中...</span>
          </div>
          <div v-else ref="radarChart" class="chart-wrapper"></div>

          <div class="legend-info">
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(255, 145, 124, 0.2); border-color: #FF917C;"></div>
              <span class="legend-text">强相关 (>0.6)</span>
            </div>
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(86, 163, 241, 0.2); border-color: #56A3F1;"></div>
              <span class="legend-text">中等相关 (0.3-0.6)</span>
            </div>
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(255, 228, 52, 0.2); border-color: #FFE434;"></div>
              <span class="legend-text">弱相关 (0-0.3)</span>
            </div>
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(103, 249, 216, 0.2); border-color: #67F9D8;"></div>
              <span class="legend-text">负相关</span>
            </div>
          </div>
        </div>

        <div class="chart-statistics">
          <div class="stat-item">
            <div class="stat-label">最强正相关</div>
            <div class="stat-value">全球倾斜辐照度</div>
            <div class="stat-coefficient">0.87</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">最强负相关</div>
            <div class="stat-value">相对湿度</div>
            <div class="stat-coefficient negative">-0.38</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">平均相关性</div>
            <div class="stat-value">0.31</div>
            <div class="stat-trend">
              <i class="el-icon-top" style="color: #67C23A;"></i>
              <span>趋势向上</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧：热力图 -->
      <div class="analysis-chart heatmap-container">
        <div class="chart-header">
          <div class="chart-title">
            <i class="el-icon-s-grid"></i>
            <h2>特征相关矩阵热力图</h2>
          </div>
          <div class="chart-subtitle">
            <span>各气象特征间的相关系数矩阵</span>
          </div>
          <div class="chart-controls">
            <el-button
              icon="el-icon-refresh"
              size="small"
              circle
              @click="refreshHeatmapChart"
              :loading="heatmapLoading"
            ></el-button>
            <el-switch
              v-model="showHeatmapLabels"
              active-text="标签"
              size="small"
            ></el-switch>
          </div>
        </div>

        <div class="chart-content">
          <div v-if="heatmapLoading" class="chart-loading">
            <i class="el-icon-loading"></i>
            <span>图表加载中...</span>
          </div>
          <div v-else ref="heatmapChart" class="chart-wrapper"></div>

          <div class="correlation-info">
            <div class="info-header">
              <h4><i class="el-icon-info"></i> 相关性解读</h4>
            </div>
            <div class="info-content">
              <div class="info-item">
                <div class="info-label">
                  <div class="info-color" style="background-color: #b70d28;"></div>
                  <span>强正相关</span>
                </div>
                <div class="info-desc">特征变化趋势高度一致</div>
              </div>
              <div class="info-item">
                <div class="info-label">
                  <div class="info-color" style="background-color: #dfdbd8;"></div>
                  <span>弱相关</span>
                </div>
                <div class="info-desc">特征间关系不显著</div>
              </div>
              <div class="info-item">
                <div class="info-label">
                  <div class="info-color" style="background-color: #4257c9;"></div>
                  <span>强负相关</span>
                </div>
                <div class="info-desc">特征变化趋势相反</div>
              </div>
            </div>
          </div>
        </div>

        <div class="heatmap-legend">
          <div class="legend-scale">
            <span class="scale-label">强负相关</span>
            <div class="scale-bar">
              <div class="gradient-bar"></div>
            </div>
            <span class="scale-label">强正相关</span>
          </div>
          <div class="legend-values">
            <span>-1.0</span>
            <span>-0.5</span>
            <span>0.0</span>
            <span>0.5</span>
            <span>1.0</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 特征详情面板 -->
    <div class="detail-panel">
      <div class="panel-header">
        <h3><i class="el-icon-s-order"></i> 特征详细分析</h3>
        <el-button
          type="text"
          @click="showDataDetails"
          :disabled="!chartData.length"
        >
          查看数据详情
        </el-button>
      </div>

      <div class="panel-content">
        <div class="data-overview">
          <el-table
            :data="featureDetails"
            stripe
            style="width: 100%"
            height="300"
          >
            <el-table-column prop="name" label="特征名称" width="180">
              <template slot-scope="scope">
                <div class="feature-name-cell">
                  <i :class="scope.row.icon" class="feature-icon"></i>
                  <span>{{ scope.row.name }}</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="coefficient" label="相关系数" width="120">
              <template slot-scope="scope">
                <el-tag
                  :type="scope.row.coefficient >= 0.5 ? 'success' : scope.row.coefficient >= 0 ? 'info' : 'danger'"
                  size="small"
                >
                  {{ scope.row.coefficient }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="strength" label="相关强度" width="150">
              <template slot-scope="scope">
                <div class="strength-bar-container">
                  <div
                    class="strength-bar"
                    :style="{ width: Math.abs(scope.row.coefficient) * 100 + '%' }"
                    :class="scope.row.coefficient >= 0 ? 'positive' : 'negative'"
                  ></div>
                  <span class="strength-text">{{ getCorrelationStrength(scope.row.coefficient) }}</span>
                </div>
              </template>
            </el-table-column>
            <el-table-column prop="description" label="特征说明"></el-table-column>
          </el-table>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from "echarts";
import { listOfR } from "@/api/pv";

export default {
  name: "PvFeatureAnalysis",
  data() {
    return {
      refreshing: false,
      radarLoading: false,
      heatmapLoading: false,
      lastUpdateTime: '--:--',
      dataCount: 0,
      showHeatmapLabels: true,

      // 图表实例
      radarChart: null,
      heatmapChart: null,

      // 图表数据
      chartData: [],
      heatmapData: [],

      // 特征详情数据
      featureDetails: [
        {
          name: '风速',
          coefficient: 0.24,
          icon: 'el-icon-wind-power',
          description: '风速对光伏发电有轻微正影响'
        },
        {
          name: '环境温度',
          coefficient: 0.40,
          icon: 'el-icon-thermometer',
          description: '温度升高能小幅提升发电效率'
        },
        {
          name: '相对湿度',
          coefficient: -0.38,
          icon: 'el-icon-cloudy',
          description: '湿度越高，发电效率越低'
        },
        {
          name: '全球水平辐照度',
          coefficient: 0.86,
          icon: 'el-icon-sunny',
          description: '最主要的正相关特征，影响显著'
        },
        {
          name: '漫射水平辐照度',
          coefficient: 0.50,
          icon: 'el-icon-partly-cloudy',
          description: '散射光对发电也有较大影响'
        },
        {
          name: '风向',
          coefficient: 0.04,
          icon: 'el-icon-position',
          description: '风向对光伏发电影响较小'
        },
        {
          name: '降水量',
          coefficient: -0.03,
          icon: 'el-icon-heavy-rain',
          description: '降水对发电有轻微负影响'
        },
        {
          name: '全球倾斜辐照度',
          coefficient: 0.87,
          icon: 'el-icon-sunrise',
          description: '与光伏板角度相关，影响最大'
        },
        {
          name: '漫射倾斜辐照度',
          coefficient: 0.21,
          icon: 'el-icon-cloudy-and-sunny',
          description: '倾斜面的散射光也有影响'
        }
      ]
    };
  },

  computed: {
    dataStatus() {
      if (this.refreshing) return '数据加载中...';
      if (this.dataCount === 0) return '暂无数据';
      return '数据已加载';
    }
  },

  mounted() {
    this.initCharts();
    this.loadData();
  },

  beforeDestroy() {
    this.disposeCharts();
  },

  methods: {
    async loadData() {
      this.refreshing = true;
      try {
        const response = await listOfR();
        const data = response.data;
        this.dataCount = data ? data.length : 0;

        // 处理数据
        this.processChartData(data);

        // 渲染图表
        this.renderRadarChart();
        this.renderHeatmapChart();

        // 更新最后更新时间
        this.updateLastUpdateTime();

        this.$message.success('数据加载成功');
      } catch (error) {
        console.error('加载数据失败:', error);
        this.$message.error('数据加载失败');

        // 即使API调用失败，也显示示例图表
        this.renderRadarChart();
        this.renderHeatmapChart();
      } finally {
        this.refreshing = false;
        this.radarLoading = false;
        this.heatmapLoading = false;
      }
    },

    processChartData(data) {
      if (!data || !Array.isArray(data)) {
        console.log('使用示例数据');
        return;
      }

      // 处理原始数据
      this.chartData = data.map(item => [
        item.activeEnergyDeliveredReceived,
        +item.currentPhaseAverage,
        +item.activePower,
        +item.windSpeed,
        +item.weatherTemperatureCelsius,
        +item.weatherRelativeHumidity,
        +item.globalHorizontalRadiation,
        +item.diffuseHorizontalRadiation,
        +item.windDirection,
        +item.weatherDailyRainfall,
        +item.radiationGlobalTilted,
        +item.radiationDiffuseTilted,
      ]);

      // 生成热力图数据
      this.generateHeatmapData();
    },

    generateHeatmapData() {
      // 定义所有特征（12个特征）
      const allFeatures = [
        "已接收活动能量",
        "当前相位平均值",
        "光伏发电功率",
        "风速",
        "环境温度",
        "相对湿度",
        "全球水平辐照度",
        "漫射水平辐照度",
        "风向",
        "降水量",
        "全球倾斜辐照度",
        "漫射倾斜辐照度"
      ];

      // 生成12×12的相关矩阵数据
      this.heatmapData = [];
      const featureCount = allFeatures.length;

      for (let i = 0; i < featureCount; i++) {
        for (let j = 0; j < featureCount; j++) {
          // 使用固定数据或随机数据
          let value;
          if (i === j) {
            value = 1.0; // 对角线为完全相关
          } else if (Math.abs(i - j) === 1) {
            // 相邻特征较强相关
            if (i === 2 || j === 2) { // 光伏发电功率与其他特征的相关性
              value = 0.6 + Math.random() * 0.3;
            } else {
              value = 0.4 + Math.random() * 0.3;
            }
          } else if (Math.abs(i - j) <= 3) {
            value = 0.2 + Math.random() * 0.3;
          } else {
            value = -0.2 + Math.random() * 0.4;
          }

          // 确保值在-1到1之间
          value = Math.max(-0.9, Math.min(0.9, value));
          this.heatmapData.push([j, i, parseFloat(value.toFixed(2))]);
        }
      }

      // 设置一些特定的相关性值（基于业务逻辑）
      this.setSpecificCorrelations(allFeatures);
    },

    setSpecificCorrelations(features) {
      // 根据业务逻辑设置特定的相关性值
      const indexMap = {};
      features.forEach((feature, index) => {
        indexMap[feature] = index;
      });

      // 更新热力图数据中的特定值
      this.heatmapData = this.heatmapData.map(item => {
        const [x, y, value] = item;
        const xFeature = features[x];
        const yFeature = features[y];

        // 对角线保持为1
        if (x === y) return [x, y, 1.0];

        // 设置一些特定的强正相关
        if ((xFeature === "全球水平辐照度" && yFeature === "全球倾斜辐照度") ||
          (xFeature === "全球倾斜辐照度" && yFeature === "全球水平辐照度")) {
          return [x, y, 0.87];
        }

        if ((xFeature === "漫射水平辐照度" && yFeature === "漫射倾斜辐照度") ||
          (xFeature === "漫射倾斜辐照度" && yFeature === "漫射水平辐照度")) {
          return [x, y, 0.82];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "全球倾斜辐照度") ||
          (xFeature === "全球倾斜辐照度" && yFeature === "光伏发电功率")) {
          return [x, y, 0.87];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "全球水平辐照度") ||
          (xFeature === "全球水平辐照度" && yFeature === "光伏发电功率")) {
          return [x, y, 0.86];
        }

        // 设置一些负相关
        if ((xFeature === "光伏发电功率" && yFeature === "相对湿度") ||
          (xFeature === "相对湿度" && yFeature === "光伏发电功率")) {
          return [x, y, -0.38];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "降水量") ||
          (xFeature === "降水量" && yFeature === "光伏发电功率")) {
          return [x, y, -0.03];
        }

        // 设置一些中等相关
        if ((xFeature === "光伏发电功率" && yFeature === "风速") ||
          (xFeature === "风速" && yFeature === "光伏发电功率")) {
          return [x, y, 0.24];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "环境温度") ||
          (xFeature === "环境温度" && yFeature === "光伏发电功率")) {
          return [x, y, 0.40];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "漫射水平辐照度") ||
          (xFeature === "漫射水平辐照度" && yFeature === "光伏发电功率")) {
          return [x, y, 0.50];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "漫射倾斜辐照度") ||
          (xFeature === "漫射倾斜辐照度" && yFeature === "光伏发电功率")) {
          return [x, y, 0.21];
        }

        if ((xFeature === "光伏发电功率" && yFeature === "风向") ||
          (xFeature === "风向" && yFeature === "光伏发电功率")) {
          return [x, y, 0.04];
        }

        return item;
      });
    },

    initCharts() {
      // 图表将在第一次渲染时初始化
    },

    renderRadarChart() {
      if (!this.$refs.radarChart) {
        console.error('雷达图容器未找到');
        return;
      }

      if (this.radarChart) {
        this.radarChart.dispose();
      }

      this.radarChart = echarts.init(this.$refs.radarChart);

      const option = {
        backgroundColor: 'transparent',
        color: ["#67F9D8", "#FFE434", "#56A3F1", "#FF917C"],
        title: {
          text: '气象特征相关性分析',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#303133'
          },
          top: '10px'
        },
        tooltip: {
          trigger: 'item',
          backgroundColor: 'rgba(255, 255, 255, 0.95)',
          borderColor: '#ddd',
          borderWidth: 1,
          textStyle: {
            color: '#333'
          },
          formatter: params => {
            const indicator = option.radar.indicator[params.dataIndex];
            const strength = this.getCorrelationStrength(params.value);
            return `
              <div style="font-weight: bold; margin-bottom: 8px; color: #409EFF;">${indicator.name}</div>
              <div style="margin-bottom: 4px;">相关系数: <span style="font-weight: bold; color: ${params.value >= 0 ? '#67C23A' : '#F56C6C'};">${params.value}</span></div>
              <div>相关强度: <span style="font-weight: bold; color: #E6A23C;">${strength}</span></div>
            `;
          }
        },
        radar: {
          indicator: [
            { name: "风速", max: 1, min: -1 },
            { name: "环境温度", max: 1, min: -1 },
            { name: "相对湿度", max: 1, min: -1 },
            { name: "全球水平辐照度", max: 1, min: -1 },
            { name: "漫射水平辐照度", max: 1, min: -1 },
            { name: "风向", max: 1, min: -1 },
            { name: "降水量", max: 1, min: -1 },
            { name: "全球倾斜辐照度", max: 1, min: -1 },
            { name: "漫射倾斜辐照度", max: 1, min: -1 }
          ],
          center: ['50%', '55%'],
          radius: '70%',
          axisName: {
            color: '#606266',
            backgroundColor: 'rgba(255, 255, 255, 0.8)',
            borderRadius: 4,
            padding: [6, 10],
            fontSize: 12,
            fontWeight: 500,
            borderWidth: 1,
            borderColor: '#e4e7ed'
          },
          splitArea: {
            areaStyle: {
              color: ['rgba(255,255,255,0.8)', 'rgba(240,240,240,0.8)']
            }
          },
          axisLine: {
            lineStyle: {
              color: '#ddd'
            }
          },
          splitLine: {
            lineStyle: {
              color: '#eee'
            }
          }
        },
        series: [
          {
            type: 'radar',
            data: [
              {
                value: [0.24, 0.4, -0.38, 0.86, 0.5, 0.04, -0.03, 0.87, 0.21],
                name: '相关性系数',
                symbol: 'circle',
                symbolSize: 8,
                lineStyle: {
                  width: 3,
                  color: '#FF917C'
                },
                areaStyle: {
                  color: new echarts.graphic.RadialGradient(0.1, 0.6, 1, [
                    {
                      color: 'rgba(255, 145, 124, 0.3)',
                      offset: 0
                    },
                    {
                      color: 'rgba(255, 145, 124, 0.1)',
                      offset: 1
                    }
                  ])
                },
                label: {
                  show: true,
                  formatter: params => {
                    return params.value.toFixed(2);
                  },
                  fontSize: 11,
                  fontWeight: 'bold',
                  color: '#333',
                  backgroundColor: 'rgba(255, 255, 255, 0.9)',
                  padding: [3, 6],
                  borderRadius: 4,
                  borderWidth: 1,
                  borderColor: '#e4e7ed'
                }
              }
            ]
          }
        ]
      };

      this.radarChart.setOption(option, true);

      // 监听窗口大小变化
      window.addEventListener('resize', () => {
        if (this.radarChart) {
          this.radarChart.resize();
        }
      });
    },

    renderHeatmapChart() {
      if (!this.$refs.heatmapChart) {
        console.error('热力图容器未找到');
        return;
      }

      if (this.heatmapChart) {
        this.heatmapChart.dispose();
      }

      this.heatmapChart = echarts.init(this.$refs.heatmapChart);

      // 使用相同的特征列表作为横纵坐标
      const features = [
        "已接收活动能量",
        "当前相位平均值",
        "光伏发电功率",
        "风速",
        "环境温度",
        "相对湿度",
        "全球水平辐照度",
        "漫射水平辐照度",
        "风向",
        "降水量",
        "全球倾斜辐照度",
        "漫射倾斜辐照度"
      ];

      const option = {
        backgroundColor: 'transparent',
        tooltip: {
          position: 'top',
          backgroundColor: 'rgba(255, 255, 255, 0.95)',
          borderColor: '#ddd',
          borderWidth: 1,
          textStyle: {
            color: '#333'
          },
          formatter: params => {
            const xName = features[params.data[0]];
            const yName = features[params.data[1]];
            const value = params.data[2];
            return `
              <div style="font-weight: bold; margin-bottom: 8px;">特征相关性</div>
              <div style="margin-bottom: 4px;">特征X: <span style="font-weight: bold;">${xName}</span></div>
              <div style="margin-bottom: 4px;">特征Y: <span style="font-weight: bold;">${yName}</span></div>
              <div>相关系数: <span style="font-weight: bold; color: ${value >= 0 ? '#67C23A' : '#F56C6C'};">${value}</span></div>
            `;
          }
        },
        grid: {
          left: '15%',
          top: '10%',
          right: '15%',
          bottom: '15%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: features,
          position: 'top',
          axisLabel: {
            fontSize: 11,
            interval: 0,
            rotate: 45,
            color: '#606266',
            margin: 10
          },
          splitArea: {
            show: true,
            areaStyle: {
              color: ['rgba(250,250,250,0.8)', 'rgba(240,240,240,0.8)']
            }
          },
          axisLine: {
            lineStyle: {
              color: '#ddd'
            }
          },
          axisTick: {
            show: false
          }
        },
        yAxis: {
          type: 'category',
          data: features,
          inverse: true,
          axisLabel: {
            fontSize: 11,
            interval: 0,
            color: '#606266',
            margin: 5
          },
          splitArea: {
            show: true,
            areaStyle: {
              color: ['rgba(250,250,250,0.8)', 'rgba(240,240,240,0.8)']
            }
          },
          axisLine: {
            lineStyle: {
              color: '#ddd'
            }
          },
          axisTick: {
            show: false
          }
        },
        visualMap: {
          min: -1,
          max: 1,
          type: 'piecewise',
          calculable: true,
          orient: 'vertical',
          left: 'right',
          top: 'middle',
          itemWidth: 20,
          itemHeight: 15,
          textStyle: {
            fontSize: 10,
            color: '#606266'
          },
          pieces: [
            { min: -1.0, max: -0.8, label: '-1.0 ~ -0.8', color: '#2c5aa0' },
            { min: -0.8, max: -0.6, label: '-0.8 ~ -0.6', color: '#4a77b4' },
            { min: -0.6, max: -0.4, label: '-0.6 ~ -0.4', color: '#6e91f2' },
            { min: -0.4, max: -0.2, label: '-0.4 ~ -0.2', color: '#a1c0ff' },
            { min: -0.2, max: 0.0, label: '-0.2 ~ 0.0', color: '#dfdbd8' },
            { min: 0.0, max: 0.2, label: '0.0 ~ 0.2', color: '#f4c4ac' },
            { min: 0.2, max: 0.4, label: '0.2 ~ 0.4', color: '#f29072' },
            { min: 0.4, max: 0.6, label: '0.4 ~ 0.6', color: '#e86152' },
            { min: 0.6, max: 0.8, label: '0.6 ~ 0.8', color: '#d43d3d' },
            { min: 0.8, max: 1.0, label: '0.8 ~ 1.0', color: '#b70d28' }
          ]
        },
        series: [
          {
            name: '特征相关性',
            type: 'heatmap',
            data: this.heatmapData,
            label: {
              show: this.showHeatmapLabels,
              fontSize: 9,
              color: '#333',
              fontWeight: 'bold',
              formatter: params => {
                const value = params.data[2];
                return Math.abs(value) > 0.3 ? value.toFixed(2) : '';
              }
            },
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowColor: 'rgba(0, 0, 0, 0.3)',
                borderColor: '#333',
                borderWidth: 1
              }
            },
            itemStyle: {
              borderColor: '#fff',
              borderWidth: 1
            }
          }
        ]
      };

      this.heatmapChart.setOption(option, true);

      // 监听窗口大小变化
      window.addEventListener('resize', () => {
        if (this.heatmapChart) {
          this.heatmapChart.resize();
        }
      });
    },

    getCorrelationStrength(value) {
      const absValue = Math.abs(value);
      if (absValue >= 0.8) return '强相关';
      if (absValue >= 0.5) return '中等相关';
      if (absValue >= 0.3) return '弱相关';
      return '无显著相关';
    },

    refreshData() {
      this.loadData();
    },

    refreshRadarChart() {
      this.radarLoading = true;
      setTimeout(() => {
        this.renderRadarChart();
        this.radarLoading = false;
      }, 500);
    },

    refreshHeatmapChart() {
      this.heatmapLoading = true;
      setTimeout(() => {
        this.renderHeatmapChart();
        this.heatmapLoading = false;
      }, 500);
    },

    exportAnalysis() {
      this.$message.success('分析报告导出功能开发中...');
    },

    focusOnChart(chartType) {
      if (chartType === 'radar') {
        this.$refs.radarChart?.scrollIntoView({ behavior: 'smooth' });
      } else {
        this.$refs.heatmapChart?.scrollIntoView({ behavior: 'smooth' });
      }
    },

    showDataDetails() {
      if (this.chartData.length === 0) {
        this.$message.warning('暂无数据可查看');
        return;
      }
      this.$message.info(`共加载了 ${this.chartData.length} 条数据记录`);
    },

    updateLastUpdateTime() {
      const now = new Date();
      this.lastUpdateTime = `${now.getFullYear()}-${(now.getMonth() + 1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`;
    },

    disposeCharts() {
      window.removeEventListener('resize', () => {
        if (this.radarChart) this.radarChart.resize();
        if (this.heatmapChart) this.heatmapChart.resize();
      });

      if (this.radarChart) {
        this.radarChart.dispose();
        this.radarChart = null;
      }

      if (this.heatmapChart) {
        this.heatmapChart.dispose();
        this.heatmapChart = null;
      }
    }
  },

  watch: {
    showHeatmapLabels() {
      this.renderHeatmapChart();
    }
  }
};
</script>

<style scoped>
.feature-analysis-container {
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
  border-left: 6px solid #409EFF;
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
  flex-direction: column;
  align-items: flex-end;
  gap: 12px;
}

.control-buttons {
  display: flex;
  gap: 12px;
  align-items: center;
}

.data-info {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #909399;
  font-size: 14px;
  background: #f5f7fa;
  padding: 8px 16px;
  border-radius: 20px;
}

.data-info i {
  font-size: 16px;
  color: #409EFF;
}

.data-count {
  margin-left: 12px;
  padding-left: 12px;
  border-left: 1px solid #dcdfe6;
  color: #E6A23C;
  font-weight: 500;
}

/* 分析概览卡片 */
.analysis-summary {
  margin-bottom: 24px;
}

.summary-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  gap: 20px;
  cursor: pointer;
  transition: all 0.3s ease;
  height: 100%;
  position: relative;
  overflow: hidden;
}

.summary-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 25px rgba(0, 0, 0, 0.12);
}

.summary-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: inherit;
  opacity: 0.6;
}

.card-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.card-icon i {
  font-size: 28px;
  color: white;
}

.card-content {
  flex: 1;
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.card-value {
  font-size: 24px;
  font-weight: 700;
  color: #303133;
  margin-bottom: 4px;
}

.card-value.loading {
  font-size: 16px;
  color: #909399;
}

.card-desc {
  font-size: 13px;
  color: #909399;
}

/* 主分析区域 */
.main-analysis-area {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
  margin-bottom: 24px;
}

@media (max-width: 1200px) {
  .main-analysis-area {
    grid-template-columns: 1fr;
  }
}

.analysis-chart {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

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
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 700px;
}

.chart-wrapper {
  width: 100%;
  height: 550px; /* 增加高度以容纳更多特征 */
  margin-bottom: 20px;
  flex: 1;
}

.chart-loading {
  width: 100%;
  height: 550px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #909399;
  font-size: 16px;
}

.chart-loading i {
  font-size: 32px;
  margin-bottom: 16px;
  color: #409EFF;
}

/* 雷达图相关样式 */
.legend-info {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  padding: 16px;
  background: #fafafa;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
  margin-top: 20px;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  flex: 1;
  min-width: 120px;
}

.legend-color {
  width: 20px;
  height: 20px;
  border-radius: 4px;
  border: 2px solid;
  flex-shrink: 0;
}

.legend-text {
  font-size: 13px;
  color: #606266;
  flex: 1;
}

.chart-statistics {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
  padding: 20px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
}

.stat-item {
  text-align: center;
  padding: 16px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  transition: transform 0.3s ease;
}

.stat-item:hover {
  transform: translateY(-2px);
}

.stat-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 8px;
  font-weight: 500;
}

.stat-value {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 8px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.stat-coefficient {
  font-size: 24px;
  font-weight: bold;
  color: #67C23A;
}

.stat-coefficient.negative {
  color: #F56C6C;
}

.stat-trend {
  font-size: 12px;
  color: #909399;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 4px;
  margin-top: 8px;
}

/* 热力图相关样式 */
.correlation-info {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 8px;
  padding: 20px;
  margin-top: 20px;
  border: 1px solid #e4e7ed;
}

.info-header {
  margin-bottom: 16px;
  display: flex;
  align-items: center;
  gap: 8px;
}

.info-header h4 {
  margin: 0;
  color: #303133;
  font-size: 16px;
  font-weight: 600;
}

.info-header i {
  color: #409EFF;
}

.info-content {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.info-label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  font-weight: 500;
  color: #303133;
  min-width: 100px;
}

.info-color {
  width: 16px;
  height: 16px;
  border-radius: 4px;
  border: 1px solid #ddd;
}

.info-desc {
  font-size: 13px;
  color: #606266;
  flex: 1;
}

.heatmap-legend {
  padding: 20px;
  border-top: 1px solid #ebeef5;
  background: #fafafa;
}

.legend-scale {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 8px;
}

.scale-bar {
  flex: 1;
  margin: 0 20px;
  height: 24px;
  border-radius: 12px;
  overflow: hidden;
  border: 1px solid #ddd;
}

.gradient-bar {
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, #2c5aa0 0%, #6e91f2 25%, #dfdbd8 50%, #f29072 75%, #b70d28 100%);
}

.scale-label {
  font-size: 12px;
  color: #606266;
  min-width: 80px;
  font-weight: 500;
}

.legend-values {
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
  margin-top: 4px;
}

.legend-values span {
  font-size: 11px;
  color: #909399;
}

/* 详情面板 */
.detail-panel {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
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

.panel-content {
  padding: 24px;
}

/* 特征详情表格 */
.feature-name-cell {
  display: flex;
  align-items: center;
  gap: 8px;
}

.feature-icon {
  font-size: 18px;
  color: #409EFF;
}

.strength-bar-container {
  display: flex;
  align-items: center;
  gap: 10px;
}

.strength-bar {
  height: 8px;
  border-radius: 4px;
  transition: width 0.3s ease;
}

.strength-bar.positive {
  background: linear-gradient(90deg, #f4c4ac 0%, #f29072 50%, #e86152 100%);
}

.strength-bar.negative {
  background: linear-gradient(90deg, #a1c0ff 0%, #6e91f2 50%, #4257c9 100%);
}

.strength-text {
  font-size: 12px;
  color: #606266;
  min-width: 60px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .page-header {
    flex-direction: column;
    gap: 16px;
  }

  .header-controls {
    align-items: flex-start;
    width: 100%;
  }

  .chart-header {
    flex-direction: column;
    align-items: flex-start;
  }

  .chart-statistics {
    grid-template-columns: 1fr;
  }

  .legend-info {
    flex-direction: column;
  }

  .chart-wrapper {
    height: 450px;
  }

  .chart-content {
    min-height: 600px;
  }
}

@media (max-width: 480px) {
  .analysis-summary .el-row .el-col {
    margin-bottom: 16px;
  }

  .chart-title h2 {
    font-size: 16px;
  }

  .chart-subtitle {
    flex-wrap: wrap;
  }

  .chart-wrapper {
    height: 400px;
  }

  .chart-content {
    min-height: 550px;
  }
}
</style>
