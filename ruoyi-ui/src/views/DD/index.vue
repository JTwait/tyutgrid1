<template>
  <!-- 调度仪表板主容器 -->
  <div class="scheduler-dashboard">

    <!-- ===== 第一行：4个状态卡片 ===== -->
    <el-row :gutter="10">

      <!-- 1. 调度任务状态卡片：展示任务完成/失败/跳过等状态的环形图 -->
      <el-col :span="6">
        <div class="sd-card task-status-card">
          <div class="sd-card__header">
            <span class="sd-card__title">
              调度任务状态
              <i class="el-icon-question sd-icon-tip" /> <!-- 提示图标 -->
            </span>
            <!-- 时间周期切换Tab（今天/本周/本月） -->
            <div class="sd-tab-group">
              <button
                v-for="t in periodTabs" :key="t.value"
                class="sd-tab-btn" :class="{ active: taskTab === t.value }"
                @click="onTaskTabChange(t.value)"
              >{{ t.label }}</button>
            </div>
          </div>
          <div class="sd-card__body status-body">
            <!-- 环形图容器 -->
            <div class="donut-wrap">
              <div ref="donutChart" style="width:140px;height:140px;" />
              <!-- 环形图中心显示完成数量 -->
              <div class="donut-center">
                <div class="donut-center-count">{{ taskStats.complete | numFormat }}</div>
                <div class="donut-center-label">完成</div>
              </div>
            </div>
            <!-- 图例说明：各状态对应颜色 -->
            <div class="status-legend">
              <div v-for="item in taskLegend" :key="item.label" class="legend-item">
                <span class="legend-dot" :style="{ background: item.color }" />
                <span>{{ item.label }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 2. 主节点健康状态卡片 -->
      <el-col :span="6">
        <div class="sd-card master-card">
          <div class="sd-card__header">
            <span class="sd-card__title">
              主节点健康状态
              <i class="el-icon-refresh sd-refresh" @click="loadMasterHealth" /> <!-- 手动刷新 -->
            </span>
          </div>
          <div class="master-body">
            <!-- 状态大字体显示，动态绑定样式类 -->
            <div class="status-large" :class="masterNode.statusClass">{{ masterNode.status }}</div>
            <div class="status-ip">{{ masterNode.ip }}</div>
          </div>
        </div>
      </el-col>

      <!-- 3. 执行机健康状态卡片：环形图展示正常/异常比例 -->
      <el-col :span="6">
        <div class="sd-card executor-card">
          <div class="sd-card__header">
            <span class="sd-card__title">
              执行机健康状态
              <i class="el-icon-refresh sd-refresh" @click="loadExecutorHealth" />
            </span>
          </div>
          <div class="exec-body">
            <div ref="execDonut" style="width:120px;height:120px;flex-shrink:0;" />
            <div class="exec-legend">
              <div class="exec-legend-item">
                <span class="exec-legend-dot" style="background:#1890ff" />
                <span>正常({{ executorHealth.normal }})</span>
              </div>
              <div class="exec-legend-item">
                <span class="exec-legend-dot" style="background:#ff4d4f" />
                <span>异常({{ executorHealth.abnormal }})</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 4. 中间件状态监控卡片：展示各中间件状态（正常/慢/错误） -->
      <el-col :span="6">
        <div class="sd-card middleware-card">
          <div class="sd-card__header">
            <span class="sd-card__title">
              中间件状态监控
              <i class="el-icon-refresh sd-refresh" @click="loadMiddlewareStatus" />
            </span>
          </div>
          <div class="middleware-body">
            <template v-for="(mw, idx) in middlewares">
              <div :key="mw.name" class="mw-item">
                <div class="mw-status" :class="mw.statusClass">{{ mw.status }}</div>
                <div class="mw-name">{{ mw.name }} <i class="el-icon-question sd-icon-tip" /></div>
              </div>
              <div v-if="idx < middlewares.length - 1" :key="'div-'+idx" class="mw-divider" />
            </template>
          </div>
        </div>
      </el-col>

    </el-row>

    <!-- ===== 第二行 ===== -->
    <el-row :gutter="10" style="margin-top:10px">

      <!-- 5. 耗时任务TOP5卡片，展示执行最慢的任务 -->
      <el-col :span="6">
        <div class="sd-card">
          <div class="sd-card__header">
            <span class="sd-card__title">耗时任务TOP5 <i class="el-icon-question sd-icon-tip" /></span>
            <div class="sd-tab-group">
              <button
                v-for="t in periodTabs" :key="t.value"
                class="sd-tab-btn" :class="{ active: timeTab === t.value }"
                @click="onTimeTabChange(t.value)"
              >{{ t.label }}</button>
            </div>
          </div>
          <div class="sd-card__body">
            <div class="top-list">
              <div v-for="(item, idx) in timeTopTasks" :key="idx" class="top-item">
                <span class="top-rank" :class="'rank-'+(idx+1)">{{ idx+1 }}</span>
                <span class="top-name" :title="item.name">{{ item.name }}</span>
                <span class="top-value">{{ item.time }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 6. 执行任务次数折线图卡片，展示业务/实时/工作流任务趋势 -->
      <el-col :span="12">
        <div class="sd-card">
          <div class="sd-card__header">
            <span class="sd-card__title">执行任务次数 <i class="el-icon-question sd-icon-tip" /></span>
            <div class="sd-tab-group">
              <button
                v-for="t in periodTabs" :key="t.value"
                class="sd-tab-btn" :class="{ active: execTab === t.value }"
                @click="onExecTabChange(t.value)"
              >{{ t.label }}</button>
            </div>
          </div>
          <div class="sd-card__body">
            <div ref="lineChart" style="width:100%;height:170px;" />
          </div>
        </div>
      </el-col>

      <!-- 7. 最近5条执行记录卡片，展示最近执行的任务及状态 -->
      <el-col :span="6">
        <div class="sd-card">
          <div class="sd-card__header">
            <span class="sd-card__title">
              最近5条执行记录
              <i class="el-icon-refresh sd-refresh" @click="loadRecentRecords" />
            </span>
            <span class="more-link" @click="goMore('records')">更多</span> <!-- 更多链接 -->
          </div>
          <div class="sd-card__body">
            <div class="recent-list">
              <div v-for="rec in recentRecords" :key="rec.name" class="recent-item">
                <span class="recent-name" :title="rec.name">{{ rec.name }}</span>
                <span class="status-badge" :class="rec.statusClass">{{ rec.statusLabel }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>

    </el-row>

    <!-- ===== 第三行 ===== -->
    <el-row :gutter="10" style="margin-top:10px">

      <!-- 8. 调度计划产生任务数TOP5卡片，展示产生任务最多的计划 -->
      <el-col :span="6">
        <div class="sd-card">
          <div class="sd-card__header">
            <span class="sd-card__title">调度计划产生任务数TOP5 <i class="el-icon-question sd-icon-tip" /></span>
            <div class="sd-tab-group">
              <button
                v-for="t in periodTabs" :key="t.value"
                class="sd-tab-btn" :class="{ active: planTab === t.value }"
                @click="onPlanTabChange(t.value)"
              >{{ t.label }}</button>
            </div>
          </div>
          <div class="sd-card__body">
            <div class="top-list">
              <div v-for="(item, idx) in planTopTasks" :key="idx" class="top-item">
                <span class="top-rank" :class="'rank-'+(idx+1)">{{ idx+1 }}</span>
                <span class="top-name" :title="item.name">{{ item.name }}</span>
                <span class="plan-count">{{ item.count }}个</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 9. 执行机运行任务数柱状图卡片，展示每台执行机上各类型任务数量 -->
      <el-col :span="12">
        <div class="sd-card">
          <div class="sd-card__header">
            <span class="sd-card__title">执行机运行任务数 <i class="el-icon-question sd-icon-tip" /></span>
            <i class="el-icon-refresh sd-refresh" style="cursor:pointer" @click="loadBarChart" />
          </div>
          <div class="sd-card__body">
            <div ref="barChart" style="width:100%;height:150px;" />
          </div>
        </div>
      </el-col>

      <!-- 10. 异常日志卡片，展示最近的异常日志 -->
      <el-col :span="6">
        <div class="sd-card">
          <div class="sd-card__header">
            <span class="sd-card__title">
              异常日志
              <i class="el-icon-refresh sd-refresh" @click="loadAnomalyLogs" />
            </span>
            <span class="more-link" @click="goMore('anomaly')">更多</span>
          </div>
          <div class="sd-card__body">
            <div class="anomaly-list">
              <div v-for="log in anomalyLogs" :key="log.name" class="anomaly-item">
                <span class="anomaly-name" :title="log.name">{{ log.name }}</span>
                <span class="anomaly-time">{{ log.time }}</span>
              </div>
            </div>
          </div>
        </div>
      </el-col>

    </el-row>
  </div>
</template>

<script>
// 导入 ECharts 库用于图表绘制
import * as echarts from 'echarts'
// 导入所有仪表板相关的 API 请求方法
import {
  getTaskStats,
  getMasterHealth,
  getExecutorHealth,
  getMiddlewareStatus,
  getTimeTopTasks,
  getExecCountTrend,
  getRecentRecords,
  getPlanTopTasks,
  getExecutorRunningTasks,
  getAnomalyLogs
} from '@/api/dashboard'

export default {
  name: 'SchedulerDashboard', // 组件名称

  // 自定义过滤器，用于数字格式化（添加千位分隔符）
  filters: {
    numFormat(val) {
      return val ? Number(val).toLocaleString() : '0'
    }
  },

  data() {
    return {
      // 当前选中的 Tab 值，用于各模块的时间周期切换
      taskTab: 'today',   // 任务状态Tab
      timeTab: 'today',   // 耗时任务Tab
      execTab: 'today',   // 执行次数趋势Tab
      planTab: 'today',   // 计划任务数Tab

      // 时间周期选项配置
      periodTabs: [
        {label: '今天', value: 'today'},
        {label: '本周', value: 'week'},
        {label: '本月', value: 'month'}
      ],

      // 任务状态环形图的图例配置
      taskLegend: [
        {label: '完成', color: '#1890ff'},
        {label: '失败', color: '#ff4d4f'},
        {label: '跳过', color: '#bfbfbf'},
        {label: '终止', color: '#fa8c16'},
        {label: '超时', color: '#ff7a45'},
        {label: '运行中', color: '#52c41a'},
        {label: '计划', color: '#69c0ff'}
      ],

      // 任务统计数据（各状态数量）
      taskStats: {complete: 0, failed: 0, skipped: 0, terminated: 0, overtime: 0, running: 0, scheduled: 0},
      // 主节点健康数据
      masterNode: {status: '--', ip: '', statusClass: 'normal'},
      // 执行机健康数据
      executorHealth: {normal: 0, abnormal: 0},
      // 中间件状态列表
      middlewares: [],
      // 耗时任务TOP5列表
      timeTopTasks: [],
      // 最近执行记录列表
      recentRecords: [],
      // 计划产生任务数TOP5列表
      planTopTasks: [],
      // 异常日志列表
      anomalyLogs: [],

      // ECharts 实例存储对象（不放在 data 响应式系统中，避免性能问题）
      _charts: {}
    }
  },

  // 组件挂载后执行：加载所有数据，并添加窗口 resize 监听
  mounted() {
    this.loadAll()
    window.addEventListener('resize', this.onResize)
  },

  // 组件销毁前：移除 resize 监听，并销毁所有 ECharts 实例
  beforeDestroy() {
    window.removeEventListener('resize', this.onResize)
    Object.values(this._charts).forEach(c => c && c.dispose())
  },

  methods: {
    /* ─── 工具方法：获取或创建 echarts 实例 ─── */
    getChart(refName) {
      // 如果实例不存在，则基于 DOM 引用初始化一个新的 ECharts 实例
      if (!this._charts[refName]) {
        this._charts[refName] = echarts.init(this.$refs[refName])
      }
      return this._charts[refName]
    },

    // 窗口大小改变时，调整所有图表的尺寸以适应新大小
    onResize() {
      Object.values(this._charts).forEach(c => c && c.resize())
    },

    /* ─── 全量加载所有模块数据（并发请求） ─── */
    async loadAll() {
      await Promise.all([
        this.loadTaskStats(),
        this.loadMasterHealth(),
        this.loadExecutorHealth(),
        this.loadMiddlewareStatus(),
        this.loadTimeTopTasks(),
        this.loadExecCountTrend(),
        this.loadRecentRecords(),
        this.loadPlanTopTasks(),
        this.loadBarChart(),
        this.loadAnomalyLogs()
      ])
    },

    /* ─── 各模块数据加载方法 ─── */
    // 加载任务统计并刷新环形图
    async loadTaskStats() {
      const data = await getTaskStats(this.taskTab)
      this.taskStats = data
      this.$nextTick(() => this.initDonut()) // DOM 更新后重绘环形图
    },

    // 加载主节点健康状态
    async loadMasterHealth() {
      const data = await getMasterHealth()
      // 根据状态文本设置对应的 CSS 类名
      this.masterNode = {
        ...data,
        statusClass: data.status === '正常' ? 'normal'
          : data.status === '异常' ? 'error' : 'warning'
      }
    },

    // 加载执行机健康状态并重绘环形图
    async loadExecutorHealth() {
      const data = await getExecutorHealth()
      this.executorHealth = data
      this.$nextTick(() => this.initExecDonut())
    },

    // 加载中间件状态
    async loadMiddlewareStatus() {
      this.middlewares = await getMiddlewareStatus()
    },

    // 加载耗时任务 TOP5
    async loadTimeTopTasks() {
      this.timeTopTasks = await getTimeTopTasks(this.timeTab)
    },

    // 加载执行次数趋势数据并绘制折线图
    async loadExecCountTrend() {
      const data = await getExecCountTrend(this.execTab)
      this.$nextTick(() => this.initLineChart(data))
    },

    // 加载最近执行记录
    async loadRecentRecords() {
      this.recentRecords = await getRecentRecords()
    },

    // 加载计划产生任务数 TOP5
    async loadPlanTopTasks() {
      this.planTopTasks = await getPlanTopTasks(this.planTab)
    },

    // 加载执行机运行任务数并绘制柱状图
    async loadBarChart() {
      const data = await getExecutorRunningTasks()
      this.$nextTick(() => this.initBarChart(data))
    },

    // 加载异常日志
    async loadAnomalyLogs() {
      this.anomalyLogs = await getAnomalyLogs()
    },

    /* ─── Tab 切换处理方法：更新选中值并重新加载对应模块数据 ─── */
    onTaskTabChange(val) {
      this.taskTab = val;
      this.loadTaskStats()
    },
    onTimeTabChange(val) {
      this.timeTab = val;
      this.loadTimeTopTasks()
    },
    onExecTabChange(val) {
      this.execTab = val;
      this.loadExecCountTrend()
    },
    onPlanTabChange(val) {
      this.planTab = val;
      this.loadPlanTopTasks()
    },

    /* ─── ECharts 图表配置方法 ─── */

    // 初始化任务状态环形图（饼图）
    initDonut() {
      const chart = this.getChart('donutChart')
      const {complete, failed, skipped, terminated, overtime, running, scheduled} = this.taskStats
      chart.setOption({
        tooltip: {trigger: 'item', formatter: '{b}: {c} ({d}%)'}, // 提示框显示名称、数值和占比
        series: [{
          type: 'pie',
          radius: ['60%', '80%'], // 环形图的内外半径
          center: ['50%', '50%'],
          avoidLabelOverlap: false,
          label: {show: false},       // 不显示标签，用图例代替
          labelLine: {show: false},
          emphasis: {label: {show: false}, scale: false}, // 高亮时不缩放
          data: [
            {value: complete, name: '完成', itemStyle: {color: '#1890ff'}},
            {value: failed, name: '失败', itemStyle: {color: '#ff4d4f'}},
            {value: skipped, name: '跳过', itemStyle: {color: '#bfbfbf'}},
            {value: terminated, name: '终止', itemStyle: {color: '#fa8c16'}},
            {value: overtime, name: '超时', itemStyle: {color: '#ff7a45'}},
            {value: running, name: '运行中', itemStyle: {color: '#52c41a'}},
            {value: scheduled, name: '计划', itemStyle: {color: '#69c0ff'}}
          ]
        }]
      })
    },

    // 初始化执行机健康环形图（中心显示正常数量）
    initExecDonut() {
      const chart = this.getChart('execDonut')
      const {normal, abnormal} = this.executorHealth
      chart.setOption({
        tooltip: {trigger: 'item', formatter: '{b}: {c}'},
        // 图形元素：中心显示正常数量文本
        graphic: [{
          type: 'text',
          left: 'center', top: 'middle',
          style: {
            text: String(normal),
            fontSize: 20, fontWeight: 'bold', fill: '#1890ff'
          }
        }],
        series: [{
          type: 'pie',
          radius: ['60%', '80%'],
          center: ['50%', '50%'],
          label: {show: false},
          labelLine: {show: false},
          emphasis: {scale: false},
          // 如果 normal 为 0，使用极小值确保环形图有显示
          data: [
            {value: normal || 0.001, name: '正常', itemStyle: {color: '#1890ff'}},
            {value: abnormal || 0, name: '异常', itemStyle: {color: '#ff4d4f'}}
          ]
        }]
      })
    },

    // 初始化执行次数趋势折线图
    initLineChart(d) {
      const chart = this.getChart('lineChart')
      chart.setOption({
        tooltip: {trigger: 'axis'},
        legend: {
          data: ['业务任务', '实时任务', '工作流任务'],
          right: 0, top: 0,
          textStyle: {fontSize: 10, color: '#6b7a8d'},
          itemWidth: 10, itemHeight: 6
        },
        grid: {left: 40, right: 10, top: 28, bottom: 20},
        xAxis: {
          type: 'category',
          data: d.labels,        // X轴标签（时间点）
          boundaryGap: false,
          axisLine: {lineStyle: {color: '#e8ecf0'}},
          axisTick: {show: false},
          axisLabel: {fontSize: 10, color: '#8c9daf'}
        },
        yAxis: {
          type: 'value',
          axisLabel: {fontSize: 10, color: '#8c9daf'},
          splitLine: {lineStyle: {color: '#f0f0f0'}},
          axisLine: {show: false},
          axisTick: {show: false}
        },
        series: [
          {
            name: '业务任务', type: 'line',
            data: d.datasets.biz,
            smooth: true, symbol: 'circle', symbolSize: 4,
            lineStyle: {color: '#1890ff', width: 2},
            itemStyle: {color: '#1890ff'},
            areaStyle: {color: 'rgba(24,144,255,0.10)'} // 面积填充效果
          },
          {
            name: '实时任务', type: 'line',
            data: d.datasets.realtime,
            smooth: true, symbol: 'circle', symbolSize: 4,
            lineStyle: {color: '#fa8c16', width: 1.5, type: 'dashed'},
            itemStyle: {color: '#fa8c16'}
          },
          {
            name: '工作流任务', type: 'line',
            data: d.datasets.workflow,
            smooth: true, symbol: 'circle', symbolSize: 4,
            lineStyle: {color: '#52c41a', width: 1.5, type: 'dashed'},
            itemStyle: {color: '#52c41a'}
          }
        ]
      })
    },

    // 初始化执行机运行任务数柱状图
    initBarChart(d) {
      const chart = this.getChart('barChart')
      chart.setOption({
        tooltip: {trigger: 'axis', axisPointer: {type: 'shadow'}},
        legend: {
          data: ['业务任务', '实时任务', '工作流任务'],
          right: 0, top: 0,
          textStyle: {fontSize: 10, color: '#6b7a8d'},
          itemWidth: 10, itemHeight: 6
        },
        grid: {left: 40, right: 10, top: 28, bottom: 20},
        xAxis: {
          type: 'category',
          data: d.executors,      // 执行机名称作为X轴
          axisLine: {lineStyle: {color: '#e8ecf0'}},
          axisTick: {show: false},
          axisLabel: {fontSize: 10, color: '#8c9daf'}
        },
        yAxis: {
          type: 'value',
          minInterval: 1,         // 确保整数刻度
          axisLabel: {fontSize: 10, color: '#8c9daf'},
          splitLine: {lineStyle: {color: '#f0f0f0'}},
          axisLine: {show: false},
          axisTick: {show: false}
        },
        series: [
          {
            name: '业务任务', type: 'bar',
            data: d.datasets.biz, barMaxWidth: 30,
            itemStyle: {color: '#1890ff', borderRadius: [3, 3, 0, 0]}
          },
          {
            name: '实时任务', type: 'bar',
            data: d.datasets.realtime, barMaxWidth: 30,
            itemStyle: {color: '#fa8c16', borderRadius: [3, 3, 0, 0]}
          },
          {
            name: '工作流任务', type: 'bar',
            data: d.datasets.workflow, barMaxWidth: 30,
            itemStyle: {color: '#52c41a', borderRadius: [3, 3, 0, 0]}
          }
        ]
      })
    },

    /* ─── 更多链接跳转（路由预留） ─── */
    goMore(type) {
      // 此处可以跳转到详细页面，例如：this.$router.push({ name: 'SchedulerRecords', query: { type } })
    }
  }
}
</script>

<style scoped>
/* 整体仪表板容器样式：内边距和背景色 */
.scheduler-dashboard {
  padding: 12px;
  background: #f0f4f8;
  min-height: calc(100vh - 84px);
}

/* ── 卡片通用样式 ── */
.sd-card {
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e8ecf0;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.06);
  overflow: hidden;
  transition: box-shadow 0.2s;
  height: 100%;
  min-height: 280px;  /* 根据实际内容调整这个值 */
}

/* 卡片悬浮效果 */
.sd-card:hover {
  box-shadow: 0 6px 24px rgba(24, 144, 255, 0.12);
}

/* 卡片头部：flex 布局，下边框 */
.sd-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 10px 14px 8px;
  border-bottom: 1px solid #e8ecf0;
  flex-wrap: wrap;
  gap: 4px;
}

/* 卡片标题样式 */
.sd-card__title {
  font-size: 12px;
  font-weight: 600;
  color: #1a2332;
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 卡片主体内边距 */
.sd-card__body {
  padding: 12px 14px;
}

/* 提示图标样式 */
.sd-icon-tip {
  color: #b0bac5;
  font-size: 11px;
  cursor: help;
}

/* 刷新图标样式，带旋转动画效果 */
.sd-refresh {
  color: #b0bac5;
  font-size: 13px;
  cursor: pointer;
  transition: transform 0.4s;
  display: inline-block;
}
.sd-refresh:hover {
  color: #1890ff;
  transform: rotate(180deg);
}

/* ── Tab 切换按钮组样式 ── */
.sd-tab-group {
  display: flex;
  gap: 2px;
  background: #f5f7fa;
  border-radius: 4px;
  padding: 2px;
  flex-shrink: 0;
}
.sd-tab-btn {
  padding: 2px 8px;
  font-size: 11px;
  border: none;
  border-radius: 3px;
  cursor: pointer;
  background: transparent;
  color: #6b7a8d;
  transition: all 0.15s;
  font-family: inherit;
  outline: none;
}
.sd-tab-btn.active {
  background: #1890ff;
  color: #fff;
}

/* ── 任务状态卡片内环形图与图例布局 ── */
.status-body {
  display: flex;
  align-items: center;
  gap: 12px;
}
.donut-wrap {
  position: relative;
  flex-shrink: 0;
}
/* 环形图中心文字定位 */
.donut-center {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  text-align: center;
  pointer-events: none;
}
.donut-center-count {
  font-size: 16px;
  font-weight: 700;
  color: #1890ff;
  line-height: 1.2;
}
.donut-center-label {
  font-size: 10px;
  color: #6b7a8d;
}
.status-legend {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 5px;
}
.legend-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 11px;
  color: #6b7a8d;
}
.legend-dot {
  width: 8px;
  height: 8px;
  border-radius: 2px;
  flex-shrink: 0;
  display: inline-block;
}

/* ── 主节点卡片样式 ── */
.master-card {
  display: flex;
  flex-direction: column;
}
.master-body {
  flex: 1;
  min-height: 100px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-direction: column;
  gap: 6px;
  padding: 20px;
}
.status-large {
  font-size: 30px;
  font-weight: 700;
  letter-spacing: 2px;
}
.status-large.normal { color: #1890ff; }
.status-large.warning { color: #fa8c16; }
.status-large.error { color: #ff4d4f; }
.status-ip {
  font-size: 12px;
  color: #6b7a8d;
}

/* ── 执行机健康卡片 ── */
.exec-body {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 12px 14px;
}
.exec-legend {
  display: flex;
  flex-direction: column;
  gap: 10px;
}
.exec-legend-item {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 11px;
  color: #6b7a8d;
}
.exec-legend-dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
  display: inline-block;
  flex-shrink: 0;
}

/* ── 中间件监控卡片 ── */
.middleware-body {
  display: flex;
  align-items: center;
  justify-content: space-around;
  padding: 16px 10px;
  gap: 6px;
}
.mw-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
}
.mw-divider {
  width: 1px;
  height: 40px;
  background: #e8ecf0;
}
.mw-status {
  font-size: 16px;
  font-weight: 700;
  letter-spacing: 1px;
}
.mw-status.normal { color: #1890ff; }
.mw-status.slow { color: #fa8c16; }
.mw-status.error { color: #ff4d4f; }
.mw-name {
  font-size: 11px;
  color: #6b7a8d;
  display: flex;
  align-items: center;
  gap: 3px;
}

/* ── TOP 列表通用样式 ── */
.top-list {
  display: flex;
  flex-direction: column;
}
.top-item {
  display: flex;
  align-items: center;
  padding: 7px 0;
  border-bottom: 1px solid #f5f7fa;
  gap: 8px;
  font-size: 11px;
}
.top-item:last-child { border-bottom: none; }
.top-rank {
  width: 16px;
  height: 16px;
  border-radius: 3px;
  background: #e6f4ff;
  color: #1890ff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  font-weight: 700;
  flex-shrink: 0;
}
/* 前三名特殊颜色 */
.top-rank.rank-1 { background: #fff7e6; color: #fa8c16; }
.top-rank.rank-2 { background: #f5f5f5; color: #8c8c8c; }
.top-rank.rank-3 { background: #fff2e8; color: #d46b08; }
.top-name {
  flex: 1;
  color: #1a2332;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.top-value {
  color: #ff4d4f;
  font-size: 11px;
  font-weight: 600;
  flex-shrink: 0;
}
.plan-count {
  color: #1890ff;
  font-size: 11px;
  font-weight: 600;
  flex-shrink: 0;
}

/* ── 最近执行记录列表 ── */
.recent-list {
  display: flex;
  flex-direction: column;
  gap: 2px;
}
.recent-item {
  display: flex;
  align-items: center;
  padding: 6px 0;
  border-bottom: 1px solid #f5f7fa;
  gap: 8px;
}
.recent-item:last-child { border-bottom: none; }
.recent-name {
  flex: 1;
  font-size: 11px;
  color: #1a2332;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
/* 状态徽章样式 */
.status-badge {
  padding: 1px 7px;
  border-radius: 10px;
  font-size: 10px;
  font-weight: 500;
  flex-shrink: 0;
}
.status-badge.complete {
  background: #f6ffed;
  color: #52c41a;
  border: 1px solid #b7eb8f;
}
.status-badge.running {
  background: #e6f4ff;
  color: #1890ff;
  border: 1px solid #91d5ff;
}
.status-badge.failed {
  background: #fff1f0;
  color: #ff4d4f;
  border: 1px solid #ffa39e;
}

/* ── 异常日志列表 ── */
.anomaly-list {
  display: flex;
  flex-direction: column;
}
.anomaly-item {
  display: flex;
  align-items: center;
  padding: 6px 0;
  border-bottom: 1px solid #f5f7fa;
  gap: 6px;
}
.anomaly-item:last-child { border-bottom: none; }
.anomaly-name {
  flex: 1;
  font-size: 11px;
  color: #1a2332;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.anomaly-time {
  font-size: 10px;
  color: #b0bac5;
  flex-shrink: 0;
}

/* ── 更多链接 ── */
.more-link {
  font-size: 11px;
  color: #1890ff;
  cursor: pointer;
}
.more-link:hover {
  text-decoration: underline;
}
</style>
