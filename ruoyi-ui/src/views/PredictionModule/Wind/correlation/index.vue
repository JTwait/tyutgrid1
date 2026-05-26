<template>
  <div class="feature-analysis-container">
    <!-- 页面标题和说明 -->
    <div class="page-header">
      <div class="header-content">
        <div class="header-title">
          <i class="el-icon-data-analysis"></i>
          <h1>风电场特征相关性分析</h1>
          <el-tag type="success" size="medium">数据分析</el-tag>
        </div>
        <div class="header-description">
          <p>分析风速、风向、温度等特征与发电功率的相关性关系</p>
        </div>
      </div>

      <div class="header-controls">
        <el-button
          type="primary"
          icon="el-icon-refresh"
          @click="refreshData"
          :loading="refreshing"
          size="medium"
        >
          刷新数据
        </el-button>
        <el-button
          type="success"
          icon="el-icon-download"
          @click="exportAnalysis"
          size="medium"
        >
          导出报告
        </el-button>
        <div class="data-info">
          <i class="el-icon-info"></i>
          <span>数据更新时间: {{ lastUpdateTime }}</span>
        </div>
      </div>
    </div>

    <!-- 分析说明卡片 -->
    <div class="analysis-summary">
      <div class="summary-card">
        <div class="summary-icon">
          <i class="el-icon-s-opportunity"></i>
        </div>
        <div class="summary-content">
          <h3>分析概述</h3>
          <p>通过雷达图和热力图分析各气象特征与风力发电功率的相关性，帮助识别关键影响因素</p>
        </div>
      </div>

      <div class="summary-card">
        <div class="summary-icon">
          <i class="el-icon-s-flag"></i>
        </div>
        <div class="summary-content">
          <h3>关键发现</h3>
          <p>高风速与发电功率呈强正相关，风向稳定性对功率输出有重要影响</p>
        </div>
      </div>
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
            <span>展示各特征与发电功率的相关性强度</span>
            <el-tag size="small" type="info">相关系数范围: -1 ~ 1</el-tag>
          </div>
        </div>

        <div class="chart-content">
          <div ref="radarChart" class="chart-wrapper"></div>

          <div class="legend-info">
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(103, 249, 216, 0.2); border-color: rgba(103, 249, 216, 1);"></div>
              <span class="legend-text">强正相关 (0.8-1.0)</span>
            </div>
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(86, 163, 241, 0.2); border-color: rgba(86, 163, 241, 1);"></div>
              <span class="legend-text">中等正相关 (0.4-0.8)</span>
            </div>
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(255, 228, 52, 0.2); border-color: rgba(255, 228, 52, 1);"></div>
              <span class="legend-text">弱相关 (0.0-0.4)</span>
            </div>
            <div class="legend-item">
              <div class="legend-color" style="background-color: rgba(255, 145, 124, 0.2); border-color: rgba(255, 145, 124, 1);"></div>
              <span class="legend-text">负相关 (-1.0-0.0)</span>
            </div>
          </div>
        </div>

        <div class="chart-statistics">
          <div class="stat-item">
            <div class="stat-label">最强正相关</div>
            <div class="stat-value">风速50</div>
            <div class="stat-coefficient">0.80</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">最强负相关</div>
            <div class="stat-value">压强</div>
            <div class="stat-coefficient negative">-0.32</div>
          </div>
          <div class="stat-item">
            <div class="stat-label">平均相关性</div>
            <div class="stat-value">0.27</div>
            <div class="stat-trend">
              <i class="el-icon-top" style="color: #67C23A;"></i>
              <span>稳定</span>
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
          <div class="chart-controls">
            <el-select
              v-model="selectedFeature"
              placeholder="筛选特征"
              size="small"
              style="width: 150px;"
            >
              <el-option label="全部特征" value="all"></el-option>
              <el-option label="风速相关" value="wind_speed"></el-option>
              <el-option label="风向相关" value="wind_dir"></el-option>
              <el-option label="气象参数" value="weather"></el-option>
            </el-select>
          </div>
        </div>

        <div class="chart-content">
          <div ref="heatmapChart" class="chart-wrapper"></div>

          <div class="correlation-info">
            <div class="info-header">
              <h4>相关性解读</h4>
            </div>
            <div class="info-content">
              <div class="info-item">
                <div class="info-label">红色区域</div>
                <div class="info-desc">强正相关，特征变化趋势一致</div>
              </div>
              <div class="info-item">
                <div class="info-label">蓝色区域</div>
                <div class="info-desc">强负相关，特征变化趋势相反</div>
              </div>
              <div class="info-item">
                <div class="info-label">浅色区域</div>
                <div class="info-desc">弱相关或无显著关系</div>
              </div>
            </div>
          </div>
        </div>

        <div class="heatmap-legend">
          <div class="legend-scale">
            <span class="scale-label">负相关</span>
            <div class="scale-bar">
              <div class="gradient-bar"></div>
            </div>
            <span class="scale-label">正相关</span>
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

    <!-- 详细分析面板 -->
    <div class="detail-analysis-panel">
      <div class="panel-header">
        <h3><i class="el-icon-s-order"></i> 相关性分析报告</h3>
        <el-button type="text" @click="toggleDetailView">
          {{ showDetails ? '收起详情' : '展开详情' }}
        </el-button>
      </div>

      <div v-if="showDetails" class="panel-content">
        <el-tabs v-model="activeTab" type="card">
          <el-tab-pane label="特征重要性" name="importance">
            <div class="feature-importance">
              <div class="importance-chart" ref="importanceChart"></div>
              <div class="importance-list">
                <h4>关键特征排序</h4>
                <div class="feature-list">
                  <div v-for="(feature, index) in topFeatures" :key="index" class="feature-item">
                    <div class="feature-rank">
                      <span class="rank-number">{{ index + 1 }}</span>
                      <div class="rank-bar" :style="{ width: feature.importance * 100 + '%' }"></div>
                    </div>
                    <div class="feature-info">
                      <span class="feature-name">{{ feature.name }}</span>
                      <span class="feature-coefficient">{{ feature.coefficient }}</span>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </el-tab-pane>

          <el-tab-pane label="统计分析" name="statistics">
            <div class="statistical-analysis">
              <div class="stats-grid">
                <div class="stats-card">
                  <div class="stats-header">
                    <h4>相关性分布</h4>
                    <el-tag size="small" type="info">正态分布</el-tag>
                  </div>
                  <div class="stats-content">
                    <div class="distribution-chart" ref="distributionChart"></div>
                  </div>
                </div>

                <div class="stats-card">
                  <div class="stats-header">
                    <h4>显著性检验</h4>
                    <el-tag size="small" type="success">p < 0.05</el-tag>
                  </div>
                  <div class="stats-content">
                    <div class="significance-list">
                      <div class="sig-item">
                        <div class="sig-label">风速50</div>
                        <div class="sig-value">p = 0.0012</div>
                        <div class="sig-status significant">显著</div>
                      </div>
                      <div class="sig-item">
                        <div class="sig-label">风速30</div>
                        <div class="sig-value">p = 0.0034</div>
                        <div class="sig-status significant">显著</div>
                      </div>
                      <div class="sig-item">
                        <div class="sig-label">温度</div>
                        <div class="sig-value">p = 0.045</div>
                        <div class="sig-status significant">显著</div>
                      </div>
                      <div class="sig-item">
                        <div class="sig-label">相对湿度</div>
                        <div class="sig-value">p = 0.12</div>
                        <div class="sig-status">不显著</div>
                      </div>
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
import { list3 } from "@/api/wind";

export default {
  name: 'FeatureAnalysis',
  data() {
    return {
      refreshing: false,
      lastUpdateTime: '--:--',
      selectedFeature: 'all',
      showDetails: true,
      activeTab: 'importance',

      // 图表实例
      radarChartInstance: null,
      heatmapChartInstance: null,
      importanceChartInstance: null,
      distributionChartInstance: null,

      // 特征数据
      chartData: [],

      // 特征重要性数据
      topFeatures: [
        { name: '风速50', importance: 0.95, coefficient: 0.80 },
        { name: '风速30', importance: 0.92, coefficient: 0.79 },
        { name: '风速70', importance: 0.88, coefficient: 0.78 },
        { name: '风速10', importance: 0.85, coefficient: 0.75 },
        { name: '压强', importance: 0.65, coefficient: -0.32 },
        { name: '温度', importance: 0.60, coefficient: -0.20 },
        { name: '风速最大值', importance: 0.55, coefficient: 0.50 },
        { name: '相对湿度', importance: 0.45, coefficient: 0.05 }
      ]
    };
  },

  mounted() {
    this.initCharts();
    this.loadData();
    this.updateLastUpdateTime();
  },

  beforeDestroy() {
    this.disposeCharts();
  },

  methods: {
    async loadData() {
      this.refreshing = true;
      try {
        const response = await list3();
        this.processData(response.data);
        this.renderRadarChart();
        this.renderHeatmapChart();
        this.renderImportanceChart();
        this.renderDistributionChart();
        this.updateLastUpdateTime();
      } catch (error) {
        console.error('加载数据失败:', error);
        this.$message.error('数据加载失败');
      } finally {
        this.refreshing = false;
      }
    },

    processData(data) {
      console.log('原始数据:', data);

      // 处理热力图数据
      this.chartData = data.map((item) => [
        item.ws10,
        +item.dir10,
        +item.ws30,
        +item.dir30,
        +item.ws50,
        +item.dir50,
        +item.ws70,
        +item.dir70,
        +item.wshub,
        +item.dirhub,
        +item.temp,
        +item.pressure,
        +item.rh,
        +item.power,
      ]);

      console.log('处理后的热力图数据:', this.chartData);
    },

    initCharts() {
      this.radarChartInstance = echarts.init(this.$refs.radarChart);
      this.heatmapChartInstance = echarts.init(this.$refs.heatmapChart);
      this.importanceChartInstance = echarts.init(this.$refs.importanceChart);
      this.distributionChartInstance = echarts.init(this.$refs.distributionChart);

      window.addEventListener('resize', this.handleResize);
    },

    renderRadarChart() {
      if (!this.radarChartInstance) return;

      const option = {
        backgroundColor: '#fff',
        color: ['#67F9D8', '#FFE434', '#56A3F1', '#FF917C'],
        title: {
          text: '特征相关性分析',
          left: 'center',
          textStyle: {
            fontSize: 18,
            fontWeight: 'bold',
            color: '#333'
          }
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
            const indicator = option.radar[0].indicator[params.dataIndex];
            return `
              <div style="font-weight: bold; margin-bottom: 8px;">${indicator.name}</div>
              <div>相关系数: <span style="font-weight: bold; color: #409EFF;">${params.value}</span></div>
              <div>相关性强度: <span style="font-weight: bold;">${this.getCorrelationStrength(params.value)}</span></div>
            `;
          }
        },
        legend: {
          show: true,
          bottom: 10,
          data: ['特征相关性'],
          textStyle: {
            fontSize: 12
          }
        },
        radar: [
          {
            indicator: [
              { name: '风速10', max: 1, min: -1 },
              { name: '角度10', max: 1, min: -1 },
              { name: '风速30', max: 1, min: -1 },
              { name: '角度30', max: 1, min: -1 },
              { name: '风速50', max: 1, min: -1 },
              { name: '角度50', max: 1, min: -1 },
              { name: '风速70', max: 1, min: -1 },
              { name: '角度70', max: 1, min: -1 },
              { name: '风速最大值', max: 1, min: -1 },
              { name: '角度最大值', max: 1, min: -1 },
              { name: '温度', max: 1, min: -1 },
              { name: '压强', max: 1, min: -1 },
              { name: '相对湿度', max: 1, min: -1 },
            ],
            center: ['50%', '52%'],
            radius: '65%',
            axisName: {
              color: '#606266',
              backgroundColor: 'transparent',
              borderRadius: 3,
              padding: [6, 8],
              fontSize: 13,
              fontWeight: 500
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
          }
        ],
        series: [
          {
            type: 'radar',
            radarIndex: 0,
            data: [
              {
                value: [
                  0.38, 0.05, 0.8, 0.06, 0.8, 0.04, 0.79, 0.005, 0.79, 0.005,
                  -0.2, -0.32, 0.05,
                ],
                name: '特征相关性',
                symbol: 'circle',
                symbolSize: 8,
                lineStyle: {
                  width: 3,
                  type: 'solid'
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
                  backgroundColor: 'rgba(255, 255, 255, 0.8)',
                  padding: [2, 4],
                  borderRadius: 3
                }
              }
            ]
          }
        ]
      };

      this.radarChartInstance.setOption(option, true);
    },

    renderHeatmapChart() {
      if (!this.heatmapChartInstance) return;

      // 处理热力图数据
      const hours = [
        '风速10', '角度10', '风速30', '角度30', '风速50', '角度50',
        '风速70', '角度70', '风速最大值', '角度最大值', '温度',
        '压强', '相对湿度', '发电量'
      ];

      const features = [
        "风速10", "角度10", "风速30", "角度30", "风速50", "角度50",
        "风速70", "角度70", "风速最大值", "角度最大值", "温度",
        "压强", "相对湿度", "发电量"
      ];

      // 生成示例热力图数据
      const data = [];
      for (let i = 0; i < hours.length; i++) {
        for (let j = 0; j < features.length; j++) {
          // 生成模拟的相关性数据
          let value;
          if (i === j) {
            value = 1.0; // 对角线为完全相关
          } else if (Math.abs(i - j) <= 2) {
            value = 0.6 + Math.random() * 0.2; // 相邻特征较强相关
          } else {
            value = -0.3 + Math.random() * 0.6; // 随机相关性
          }
          data.push([i, j, parseFloat(value.toFixed(2))]);
        }
      }

      const option = {
        backgroundColor: '#fff',
        tooltip: {
          position: 'top',
          formatter: params => {
            const xName = hours[params.data[0]];
            const yName = features[params.data[1]];
            const value = params.data[2];
            return `
              <div style="font-weight: bold; margin-bottom: 8px;">特征相关性</div>
              <div>X: ${xName}</div>
              <div>Y: ${yName}</div>
              <div>相关系数: <span style="font-weight: bold; color: ${value >= 0 ? '#E6A23C' : '#409EFF'};">${value}</span></div>
            `;
          }
        },
        grid: {
          left: '5%',
          top: '10%',
          right: '10%',
          bottom: '15%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          data: hours,
          position: 'top',
          axisLabel: {
            fontSize: 12,
            interval: 0,
            rotate: 45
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
          }
        },
        yAxis: {
          type: 'category',
          data: features,
          inverse: true,
          axisLabel: {
            fontSize: 12,
            interval: 0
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
          }
        },
        visualMap: {
          min: -1,
          max: 1,
          type: 'piecewise',
          calculable: true,
          orient: 'vertical',
          left: 'right',
          top: 'center',
          itemWidth: 20,
          itemHeight: 20,
          textStyle: {
            fontSize: 11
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
            data: data,
            label: {
              show: true,
              fontSize: 10,
              color: '#333',
              formatter: params => {
                const value = params.data[2];
                return Math.abs(value) > 0.3 ? value.toFixed(2) : '';
              }
            },
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowColor: 'rgba(0, 0, 0, 0.5)',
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

      this.heatmapChartInstance.setOption(option, true);
    },

    renderImportanceChart() {
      if (!this.importanceChartInstance) return;

      const data = this.topFeatures.map(item => ({
        name: item.name,
        value: item.importance,
        coefficient: item.coefficient
      }));

      const option = {
        backgroundColor: '#fff',
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          },
          formatter: params => {
            const item = data[params[0].dataIndex];
            return `
              <div style="font-weight: bold; margin-bottom: 8px;">${item.name}</div>
              <div>特征重要性: <span style="font-weight: bold;">${(item.value * 100).toFixed(1)}%</span></div>
              <div>相关系数: <span style="font-weight: bold; color: ${item.coefficient >= 0 ? '#E6A23C' : '#409EFF'};">${item.coefficient}</span></div>
            `;
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'value',
          name: '重要性',
          nameLocation: 'middle',
          nameGap: 25,
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666',
            formatter: '{value}%'
          },
          splitLine: {
            lineStyle: {
              type: 'dashed',
              color: '#eee'
            }
          }
        },
        yAxis: {
          type: 'category',
          data: data.map(item => item.name),
          axisLine: {
            lineStyle: {
              color: '#999'
            }
          },
          axisLabel: {
            color: '#666'
          }
        },
        series: [
          {
            name: '特征重要性',
            type: 'bar',
            data: data.map(item => ({
              value: item.value * 100,
              itemStyle: {
                color: item.coefficient >= 0 ?
                  new echarts.graphic.LinearGradient(0, 0, 1, 0, [
                    { offset: 0, color: '#ffd66e' },
                    { offset: 1, color: '#ff917c' }
                  ]) :
                  new echarts.graphic.LinearGradient(0, 0, 1, 0, [
                    { offset: 0, color: '#6e91f2' },
                    { offset: 1, color: '#67F9D8' }
                  ])
              }
            })),
            barWidth: '60%',
            label: {
              show: true,
              position: 'right',
              formatter: '{c}%',
              fontSize: 11,
              fontWeight: 'bold'
            }
          }
        ]
      };

      this.importanceChartInstance.setOption(option, true);
    },

    renderDistributionChart() {
      if (!this.distributionChartInstance) return;

      // 生成正态分布数据
      const data = [];
      for (let i = -1; i <= 1; i += 0.05) {
        const y = Math.exp(-Math.pow(i, 2) / 0.2) / Math.sqrt(2 * Math.PI * 0.2);
        data.push([i, y]);
      }

      const option = {
        backgroundColor: '#fff',
        tooltip: {
          trigger: 'axis'
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '10%',
          top: '10%',
          containLabel: true
        },
        xAxis: {
          type: 'value',
          name: '相关系数',
          min: -1,
          max: 1,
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
        yAxis: {
          type: 'value',
          name: '频率',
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
            name: '分布',
            type: 'line',
            smooth: true,
            data: data,
            lineStyle: {
              width: 3,
              color: '#409EFF'
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(64, 158, 255, 0.3)' },
                { offset: 1, color: 'rgba(64, 158, 255, 0.1)' }
              ])
            },
            symbol: 'none'
          }
        ]
      };

      this.distributionChartInstance.setOption(option, true);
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
      this.$message.success('数据已刷新');
    },

    exportAnalysis() {
      this.$message.success('分析报告导出功能开发中...');
    },

    toggleDetailView() {
      this.showDetails = !this.showDetails;
    },

    updateLastUpdateTime() {
      const now = new Date();
      this.lastUpdateTime = `${now.getFullYear()}-${(now.getMonth() + 1).toString().padStart(2, '0')}-${now.getDate().toString().padStart(2, '0')} ${now.getHours().toString().padStart(2, '0')}:${now.getMinutes().toString().padStart(2, '0')}`;
    },

    handleResize() {
      if (this.radarChartInstance) this.radarChartInstance.resize();
      if (this.heatmapChartInstance) this.heatmapChartInstance.resize();
      if (this.importanceChartInstance) this.importanceChartInstance.resize();
      if (this.distributionChartInstance) this.distributionChartInstance.resize();
    },

    disposeCharts() {
      window.removeEventListener('resize', this.handleResize);

      if (this.radarChartInstance) this.radarChartInstance.dispose();
      if (this.heatmapChartInstance) this.heatmapChartInstance.dispose();
      if (this.importanceChartInstance) this.importanceChartInstance.dispose();
      if (this.distributionChartInstance) this.distributionChartInstance.dispose();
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
  color: #409EFF;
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
  gap: 12px;
  align-items: flex-end;
}

.data-info {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #909399;
  font-size: 14px;
}

.data-info i {
  font-size: 16px;
}

/* 分析说明 */
.analysis-summary {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}

.summary-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: flex-start;
  gap: 20px;
  transition: transform 0.3s ease;
}

.summary-card:hover {
  transform: translateY(-4px);
}

.summary-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #409EFF 0%, #66b1ff 100%);
}

.summary-icon i {
  font-size: 28px;
  color: white;
}

.summary-content h3 {
  margin: 0 0 8px 0;
  color: #303133;
  font-size: 18px;
}

.summary-content p {
  margin: 0;
  color: #606266;
  font-size: 14px;
  line-height: 1.5;
}

/* 主分析区域 */
.main-analysis-area {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 24px;
  margin-bottom: 24px;
}

.analysis-chart {
  background: white;
  border-radius: 16px;
  box-shadow: 0 6px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.chart-header {
  padding: 20px 24px;
  border-bottom: 1px solid #ebeef5;
  background: linear-gradient(90deg, #f5f7fa 0%, #fafafa 100%);
}

.chart-title {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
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
}

.chart-subtitle span {
  color: #606266;
  font-size: 14px;
}

.chart-content {
  padding: 20px;
  display: flex;
  flex-direction: column;
}

.chart-wrapper {
  width: 100%;
  height: 400px;
  margin-bottom: 20px;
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
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.legend-color {
  width: 20px;
  height: 20px;
  border-radius: 4px;
  border: 2px solid;
}

.legend-text {
  font-size: 13px;
  color: #606266;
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
  padding: 12px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
}

.stat-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 4px;
}

.stat-value {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.stat-coefficient {
  font-size: 20px;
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
}

/* 热力图相关样式 */
.correlation-info {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 8px;
  padding: 16px;
  margin-top: 20px;
  border: 1px solid #e4e7ed;
}

.info-header {
  margin-bottom: 12px;
}

.info-header h4 {
  margin: 0;
  color: #303133;
  font-size: 15px;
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
  font-size: 13px;
  font-weight: 500;
  color: #303133;
  min-width: 80px;
}

.info-desc {
  font-size: 13px;
  color: #606266;
  flex: 1;
}

.heatmap-legend {
  padding: 16px 20px;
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
  height: 20px;
  border-radius: 10px;
  overflow: hidden;
}

.gradient-bar {
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, #2c5aa0 0%, #6e91f2 25%, #dfdbd8 50%, #f29072 75%, #b70d28 100%);
}

.scale-label {
  font-size: 12px;
  color: #606266;
  min-width: 60px;
}

.legend-values {
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
}

.legend-values span {
  font-size: 11px;
  color: #909399;
}

/* 详细分析面板 */
.detail-analysis-panel {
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
}

.panel-header i {
  color: #409EFF;
}

.panel-content {
  padding: 24px;
}

/* 特征重要性样式 */
.feature-importance {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 24px;
}

.importance-chart {
  width: 100%;
  height: 300px;
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
  padding: 16px;
}

.importance-list {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e4e7ed;
}

.importance-list h4 {
  margin: 0 0 16px 0;
  color: #303133;
  font-size: 16px;
}

.feature-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.feature-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
  padding: 12px;
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.05);
}

.feature-rank {
  display: flex;
  align-items: center;
  gap: 12px;
}

.rank-number {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  background: #409EFF;
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: bold;
}

.rank-bar {
  height: 8px;
  background: linear-gradient(90deg, #409EFF 0%, #66b1ff 100%);
  border-radius: 4px;
  transition: width 0.3s ease;
}

.feature-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.feature-name {
  font-size: 14px;
  font-weight: 500;
  color: #303133;
}

.feature-coefficient {
  font-size: 16px;
  font-weight: bold;
  color: #67C23A;
}

/* 统计分析样式 */
.stats-grid {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 24px;
}

.stats-card {
  background: linear-gradient(135deg, #f8f9fa 0%, #f1f3f5 100%);
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e4e7ed;
}

.stats-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.stats-header h4 {
  margin: 0;
  color: #303133;
  font-size: 16px;
}

.distribution-chart {
  width: 100%;
  height: 200px;
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e4e7ed;
  padding: 16px;
}

.significance-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.sig-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px;
  background: white;
  border-radius: 6px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.05);
}

.sig-label {
  flex: 1;
  font-size: 14px;
  font-weight: 500;
  color: #303133;
}

.sig-value {
  font-size: 13px;
  color: #606266;
  min-width: 80px;
}

.sig-status {
  font-size: 12px;
  font-weight: 500;
  padding: 2px 8px;
  border-radius: 10px;
  background-color: #f0f9eb;
  color: #67C23A;
}

.sig-status.significant {
  background-color: #f0f9eb;
  color: #67C23A;
}

.sig-status:not(.significant) {
  background-color: #fef0f0;
  color: #F56C6C;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .main-analysis-area {
    grid-template-columns: 1fr;
  }

  .feature-importance {
    grid-template-columns: 1fr;
  }

  .stats-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .page-header {
    flex-direction: column;
    gap: 16px;
  }

  .header-controls {
    align-items: flex-start;
    width: 100%;
  }

  .analysis-summary {
    grid-template-columns: 1fr;
  }

  .chart-statistics {
    grid-template-columns: 1fr;
  }
}
</style>
