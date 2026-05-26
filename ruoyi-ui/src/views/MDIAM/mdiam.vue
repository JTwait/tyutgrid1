<template>
  <div id="root">
    <!-- ==================== 顶部标题栏区域 ==================== -->
    <!-- 整体布局：顶部标题 + 中部三列（统计/拓扑/告警）+ 底部图表 -->

    <!-- 顶部标题 -->
    <div class="hdr">
      <div class="hdr-title">多模态数据推理</div>
      <div class="hdr-sub">MULTIMODAL DATA REASONING &amp; ANOMALY DETECTION SYSTEM</div>
      <div class="hdr-clock">{{ clockText }}</div>
      <div class="hdr-line"></div>
    </div>

    <!-- ==================== 中部三列区域 ==================== -->
    <div class="mid">
      <!-- 左列：统计面板（显示三个区域的设备统计信息） -->
      <div class="left-col">
        <!-- 遍历三个区域配置，生成三个统计面板 -->
        <div v-for="(group, gi) in regionConfigs" :key="group.id" class="pnl stat-pnl">
          <!-- 四个角的装饰性边框 -->
          <div class="pc tl"></div>
          <div class="pc tr"></div>
          <div class="pc bl"></div>
          <div class="pc br"></div>
          <!-- 面板标题 -->
          <div class="pnl-title">{{ group.label }}</div>
          <!-- 统计网格：显示三个统计指标 -->
          <div class="stat-grid">
            <div v-for="(s, si) in stats[gi]" :key="si" class="sc">
              <div class="sc-lbl">{{ s.l }}</div>                <!-- 指标标签 -->
              <div class="sc-val" :class="s.c">{{ s.v }}</div>    <!-- 指标数值，动态样式 -->
              <div class="sc-en" :class="getEnClass(s.c)">{{ s.en }}</div> <!-- 英文说明 -->
            </div>
          </div>
        </div>
      </div>

      <!-- 中列：电网拓扑地图（SVG绘制，支持拖拽节点和悬浮显示详情） -->
      <div class="pnl map-pnl" ref="mapWrap">
        <div class="pc tl"></div>
        <div class="pc tr"></div>
        <div class="pc bl"></div>
        <div class="pc br"></div>
        <div class="pnl-title">
          电网拓扑地图
          <span style="font-size:8px;color:#334155;margin-left:6px">悬浮节点查看详情 · 拖拽调整布局</span>
        </div>
        <!-- SVG画布，viewBox设置坐标系范围 -->
        <svg ref="mapSvg" viewBox="0 0 100 90" preserveAspectRatio="xMidYMid meet"></svg>
        <!-- 悬浮提示框，用于显示节点详细信息 -->
        <div
          class="tip"
          :class="[tipShow ? 'show' : '', tipType]"
          :style="tipStyle"
          ref="tip"
        >
          <div class="tip-ttl" :class="tipType">{{ tipTitle }}</div>
          <div v-html="tipBodyHtml"></div>
        </div>
      </div>

      <!-- 右列：实时告警动态（滚动表格） -->
      <div class="pnl right-col">
        <div class="pc tl"></div>
        <div class="pc tr"></div>
        <div class="pc bl"></div>
        <div class="pc br"></div>
        <div class="pnl-title">实时告警动态</div>
        <!-- 表头区域（固定） -->
        <div class="alert-header-wrapper">
          <table class="al-table">
            <thead>
            <tr>
              <th class="col-dot"></th>
              <th class="col-time">时间</th>
              <th class="col-device">设备</th>
              <th class="col-metric">监测指标</th>
              <th class="col-val">当前值</th>
              <th class="col-threshold">正常阈值区间</th>
            </tr>
            </thead>
          </table>
        </div>
        <!-- 滚动内容区域（双倍数据实现无缝滚动） -->
        <div class="alert-list">
          <table class="al-table">
            <tbody id="alerts-tbody">
            <tr v-for="(log, i) in scrollAlerts" :key="i">
              <td class="col-dot">
                <div class="al-dot"></div>   <!-- 告警红点 -->
              </td>
              <td class="col-time al-time">{{ log.time }}</td>
              <td class="col-device al-device">{{ log.device }}</td>
              <td class="col-metric al-metric">{{ log.metric }}</td>
              <td class="col-val" :class="log.isWarn ? 'al-value-warn' : 'al-value-normal'">{{ log.value }}</td>
              <td class="col-threshold al-threshold">{{ log.threshold }}</td>
            </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>

    <!-- ==================== 底部图表区域 ==================== -->
    <!-- ECharts 历史趋势图，支持日期和设备的切换 -->
    <div class="pnl bot-pnl">
      <div class="pc tl"></div>
      <div class="pc tr"></div>
      <div class="pc bl"></div>
      <div class="pc br"></div>
      <div class="pnl-title" style="width:100%;">
        <span>{{ chartTitle }}</span>
        <!-- 图表控制栏：日期选择 + 设备下拉 -->
        <div class="pnl-title-ctrls">
          <input type="date" class="ctrl-date" v-model="selectedDate" @change="onDateChange"/>
          <select class="ctrl-select" v-model="selectedDevice" @change="onDeviceChange">
            <option v-for="d in deviceList" :key="d" :value="d">{{ d }}</option>
          </select>
        </div>
      </div>
      <!-- ECharts 容器 -->
      <div ref="chartEl" id="chart"></div>
    </div>
  </div>
</template>

<script>
// 引入 ECharts 库，用于绘制底部历史趋势图
import * as echarts from 'echarts'

// ==================== 默认静态数据（当后端API不可用时使用） ====================
// 各设备的电压历史数据（13个时间点）
const DEFAULT_DEVICE_DATA_MAP = {
  '10kV N-04A 配电室': [10.2, 10.3, 10.1, 10.5, 10.2, 11.2, 10.4, 11.5, 10.2, 10.3, 10.1, 10.2, 10.1],
  '10kV N-05B 变压器': [9.8, 9.9, 10.0, 10.2, 10.8, 11.0, 10.5, 10.2, 9.7, 9.8, 10.1, 10.0, 9.9],
  'PV-02A 光伏阵列区': [10.5, 10.6, 10.4, 10.8, 11.2, 11.4, 11.5, 11.0, 10.7, 10.5, 10.3, 10.4, 10.2],
  'ESS-01B 储能电站': [10.1, 10.1, 10.2, 10.2, 10.1, 10.3, 10.2, 10.1, 10.1, 10.2, 10.1, 10.1, 10.1],
  'WT-09 智能风机': [10.0, 10.2, 10.5, 10.3, 9.8, 9.6, 10.1, 10.4, 10.7, 10.2, 9.9, 10.1, 10.0],
  'EV-302 快速充电桩': [10.3, 10.4, 10.2, 10.5, 10.8, 10.4, 10.1, 9.9, 10.2, 10.5, 10.3, 10.2, 10.3]
}

// 默认仪表盘状态（统计面板、告警列表、图表配置）
const DEFAULT_STATE = {
  // 三个区域的统计数据（每个区域三个指标）
  stats: [
    [
      {l: '监测设备', v: 256, c: 'v-info', en: 'Normal'},
      {l: '健康度', v: '92%', c: 'v-ok', en: 'Health'},
      {l: '未处理告警', v: 3, c: 'v-warn', en: 'Alert'}
    ],
    [
      {l: '监测设备', v: 182, c: 'v-info', en: 'Normal'},
      {l: '健康度', v: '85%', c: 'v-ok', en: 'Health'},
      {l: '未处理告警', v: 1, c: 'v-warn', en: 'Alert'}
    ],
    [
      {l: '监测设备', v: 310, c: 'v-info', en: 'Normal'},
      {l: '健康度', v: '92%', c: 'v-ok', en: 'Health'},
      {l: '未处理告警', v: 3, c: 'v-warn', en: 'Alert'}
    ]
  ],
  // 告警日志列表
  alerts: [
    {
      time: '10:23:45',
      device: '10kV N-04A 配电室',
      metric: 'A相电压',
      value: '11.2 kV',
      threshold: '[9.5, 10.8] kV',
      isWarn: true
    },
    {
      time: '10:23:10',
      device: '10kV N-05B 变压器',
      metric: 'B相电压',
      value: '11.0 kV',
      threshold: '[9.5, 10.8] kV',
      isWarn: true
    },
    {
      time: '10:21:55',
      device: 'PV-02A 光伏阵列区',
      metric: '逆变器过温',
      value: '88 ℃',
      threshold: '< 80 ℃',
      isWarn: true
    },
    {
      time: '10:20:30',
      device: 'ESS-01B 储能电站',
      metric: 'SoC不均衡',
      value: '12.5%',
      threshold: '< 5.0%',
      isWarn: true
    },
    {
      time: '10:19:12',
      device: 'WT-09 智能风机',
      metric: '偏航振动异常',
      value: '4.2 mm/s',
      threshold: '< 3.0 mm/s',
      isWarn: true
    },
    {
      time: '10:18:05',
      device: 'EV-302 快速充电桩',
      metric: '绝缘电阻异常',
      value: '0.2 MΩ',
      threshold: '> 0.5 MΩ',
      isWarn: true
    }
  ],
  // 图表配置（时间标签、实际值、上下限）
  chart: {
    timeLabels: ['00:00', '02:00', '04:00', '06:00', '08:00', '10:00', '12:00', '14:00', '16:00', '18:00', '20:00', '22:00', '23:00'],
    actualValues: DEFAULT_DEVICE_DATA_MAP['10kV N-04A 配电室'],
    upperBounds: Array(13).fill(10.8),   // 上限阈值
    lowerBounds: Array(13).fill(9.5)     // 下限阈值
  }
}

// ==================== 拓扑图节点和连线定义 ====================
// 节点坐标及异常标志（e为true表示有告警的节点）
const NODES = [
  {id: 'N-01A', x: 22, y: 12, e: false}, {id: 'N-01B', x: 50, y: 12, e: false},
  {id: 'N-02A', x: 78, y: 12, e: false}, {id: 'N-09A', x: 8, y: 32, e: false},
  {id: 'N-05B', x: 22, y: 52, e: false}, {id: 'N-02B', x: 40, y: 32, e: false},
  {id: 'N-04A', x: 55, y: 58, e: true},   // 异常节点
  {id: 'N-03A', x: 82, y: 38, e: false}, {id: 'N-06A', x: 72, y: 58, e: false},
  {id: 'N-07A', x: 30, y: 76, e: false}, {id: 'N-08A', x: 62, y: 76, e: false},
  {id: 'N-10A', x: 90, y: 62, e: false}
]
// 节点之间的连接关系（通过索引引用）
const LINKS = [[0, 1], [1, 2], [0, 3], [1, 5], [5, 4], [5, 6], [6, 8], [8, 7], [7, 11], [6, 9], [6, 10], [3, 4]]

// SVG命名空间常量
const NS = 'http://www.w3.org/2000/svg'

export default {
  name: 'Screen1Dashboard',

  data() {
    // 计算当前日期，用于日期选择器的默认值
    const today = new Date()
    const yyyy = today.getFullYear()
    const mm = String(today.getMonth() + 1).padStart(2, '0')
    const dd = String(today.getDate()).padStart(2, '0')
    return {
      // ----- 时钟相关 -----
      clockText: '',          // 显示的日期时间字符串
      clockTimer: null,       // 时钟定时器

      // ----- 区域配置 -----
      regionConfigs: [
        {id: 'sga', label: '区域 A · 核心枢纽'},
        {id: 'sgb', label: '区域 B · 配网层'},
        {id: 'sgc', label: '区域 C · 末端节点'}
      ],

      // ----- 统计数据（从API加载或使用默认值）-----
      stats: JSON.parse(JSON.stringify(DEFAULT_STATE.stats)),

      // ----- 告警数据 -----
      alerts: JSON.parse(JSON.stringify(DEFAULT_STATE.alerts)),

      // ----- 图表相关 -----
      chartTitle: 'N-04A 电压历史趋势 (kV) · 时序分析',
      selectedDevice: '10kV N-04A 配电室',   // 当前选中的设备
      selectedDate: `${yyyy}-${mm}-${dd}`,   // 当前选中的日期
      chartConfig: JSON.parse(JSON.stringify(DEFAULT_STATE.chart)), // 图表配置数据
      deviceDataMap: JSON.parse(JSON.stringify(DEFAULT_DEVICE_DATA_MAP)), // 各设备历史数据
      myChart: null,          // ECharts实例

      // ----- 拓扑图悬浮提示框 -----
      tipShow: false,         // 是否显示提示框
      tipType: 'ok',          // 提示框类型：'ok' 正常 / 'err' 告警
      tipTitle: '',           // 提示框标题
      tipBodyHtml: '',        // 提示框内容HTML
      tipStyle: {left: '0px', top: '0px'}, // 提示框位置

      // ----- API配置 -----
      apiBaseURL: 'http://localhost:3000/api',  // 后端API地址（可修改）
      apiEnabled: true,        // 是否启用API加载

      // ----- 拓扑图节点和拖拽状态 -----
      nodes: NODES.map(n => ({...n})),  // 节点数据副本（支持拖拽修改坐标）
      drag: {n: null, el: null},        // 拖拽中的节点对象和对应的DOM元素
      // 以下属性在buildTopologyMap中动态添加，用于连线更新
      _lineEls: null,    // 存储连线line元素的数组
      _linkPaths: null   // 存储连线path元素的数组（用于动态移动点）
    }
  },

  computed: {
    // 获取所有设备名称列表（用于下拉选择）
    deviceList() {
      return Object.keys(this.deviceDataMap)
    },
    // 用于滚动告警列表：将原数组复制一份拼接，实现无缝滚动效果
    scrollAlerts() {
      return [...this.alerts, ...this.alerts]
    }
  },

  mounted() {
    // 1. 启动时钟更新
    this.startClock()
    // 2. 等待DOM渲染完成后初始化图表和拓扑图
    this.$nextTick(() => {
      this.initChart()
      this.renderChart()
      this.buildTopologyMap()
    })
    // 3. 添加窗口resize监听（图表自适应）
    window.addEventListener('resize', this.onResize)
    // 4. 添加全局鼠标移动和松开事件（用于拖拽节点）
    document.addEventListener('mousemove', this.onMouseMove)
    document.addEventListener('mouseup', this.onMouseUp)

    // 5. 尝试从后端API加载最新数据
    this.loadAllData()
  },

  beforeDestroy() {
    // 组件销毁前清理定时器和事件监听，避免内存泄漏
    if (this.clockTimer) clearInterval(this.clockTimer)
    if (this.myChart) this.myChart.dispose()
    window.removeEventListener('resize', this.onResize)
    document.removeEventListener('mousemove', this.onMouseMove)
    document.removeEventListener('mouseup', this.onMouseUp)
  },

  methods: {
    // ==================== 时钟功能 ====================
    startClock() {
      this.updateClock()
      this.clockTimer = setInterval(this.updateClock, 1000)
    },
    updateClock() {
      const now = new Date()
      const Y = now.getFullYear()
      const M = String(now.getMonth() + 1).padStart(2, '0')
      const D = String(now.getDate()).padStart(2, '0')
      const h = String(now.getHours()).padStart(2, '0')
      const m = String(now.getMinutes()).padStart(2, '0')
      const s = String(now.getSeconds()).padStart(2, '0')
      this.clockText = `${Y}-${M}-${D} ${h}:${m}:${s}`
    },

    // ==================== 工具方法 ====================
    // 根据统计数据的样式类获取对应的英文样式类
    getEnClass(c) {
      if (c === 'v-info') return 'en-info'
      if (c === 'v-ok') return 'en-ok'
      return 'en-warn'
    },

    // ==================== ECharts 图表功能 ====================
    initChart() {
      this.myChart = echarts.init(this.$refs.chartEl)
    },
    // 渲染图表：配置series包括上下限区域和实际值曲线
    renderChart() {
      if (!this.myChart) return
      const cfg = this.chartConfig
      // 计算上下限差值（用于面积填充）
      const diffValues = cfg.upperBounds.map((val, i) => (val - cfg.lowerBounds[i]).toFixed(2))
      this.myChart.setOption({
        backgroundColor: 'transparent',
        grid: {top: 40, bottom: 50, left: 80, right: 60},
        // 视觉映射：根据数值大小自动着色
        visualMap: {
          show: false, dimension: 1,
          pieces: [
            {gt: 0, lte: 9.5, color: '#f87171'},      // 低于下限红色
            {gt: 9.5, lte: 10.8, color: '#38bdf8'},   // 正常区间蓝色
            {gt: 10.8, color: '#f87171'}               // 高于上限红色
          ]
        },
        xAxis: {
          type: 'category', boundaryGap: false, data: cfg.timeLabels,
          axisLabel: {color: '#e0f2fe', fontSize: 18}
        },
        yAxis: {
          type: 'value', min: 9, max: 12,
          axisLabel: {color: '#e0f2fe', fontSize: 18},
          splitLine: {lineStyle: {color: 'rgba(255,255,255,0.05)', type: 'dashed'}}
        },
        series: [
          {
            name: 'LB',          // 下限基准线（透明）
            type: 'line',
            data: cfg.lowerBounds,
            stack: 'range',
            lineStyle: {opacity: 0},
            symbol: 'none',
            smooth: true
          },
          {
            name: 'Range',       // 上下限之间的区域
            type: 'line',
            data: diffValues,
            stack: 'range',
            areaStyle: {color: 'rgba(56,189,248,0.12)'},
            lineStyle: {opacity: 0},
            symbol: 'none',
            smooth: true
          },
          {
            name: 'Val',         // 实际测量值曲线
            type: 'line',
            data: cfg.actualValues,
            smooth: true,
            symbol: 'circle',
            symbolSize: 10,
            z: 10,
            lineStyle: {width: 4}
          }
        ]
      }, true)
    },
    // 设备切换事件：更新图表标题和数据
    onDeviceChange() {
      const device = this.selectedDevice
      const data = this.deviceDataMap[device]
      if (data) {
        this.chartTitle = `${device} 电压历史趋势 (kV) · 时序分析`
        this.chartConfig = {
          ...this.chartConfig,
          actualValues: data
        }
        this.renderChart()
      }
    },
    // 日期切换事件：模拟数据变化（实际项目中应请求对应日期的数据）
    onDateChange() {
      // 演示：随机微调数据，模拟不同日期的变化
      this.chartConfig = {
        ...this.chartConfig,
        actualValues: this.chartConfig.actualValues.map(v => v + (Math.random() * 0.2 - 0.1))
      }
      this.renderChart()
    },
    // 窗口resize时让图表自适应
    onResize() {
      if (this.myChart) this.myChart.resize()
    },

    // ==================== 拓扑地图功能（SVG动态绘制+拖拽） ====================
    buildTopologyMap() {
      const svg = this.$refs.mapSvg
      if (!svg) return
      const nodes = this.nodes

      // 1. 定义滤镜和渐变（用于节点样式）
      const defs = document.createElementNS(NS, 'defs')
      defs.innerHTML = `
        <filter id="fe" x="-80%" y="-80%" width="260%" height="260%">
          <feGaussianBlur in="SourceGraphic" stdDeviation="2" result="b"/>
          <feMerge><feMergeNode in="b"/><feMergeNode in="SourceGraphic"/></feMerge>
        </filter>
        <filter id="fn" x="-60%" y="-60%" width="220%" height="220%">
          <feGaussianBlur in="SourceGraphic" stdDeviation="1" result="b"/>
          <feMerge><feMergeNode in="b"/><feMergeNode in="SourceGraphic"/></feMerge>
        </filter>
        <radialGradient id="ge" cx="50%" cy="50%" r="50%">
          <stop offset="0%" stop-color="#ff4d4d" stop-opacity=".35"/>
          <stop offset="100%" stop-color="#ff4d4d" stop-opacity="0"/>
        </radialGradient>
        <radialGradient id="gn" cx="50%" cy="50%" r="50%">
          <stop offset="0%" stop-color="#38bdf8" stop-opacity=".22"/>
          <stop offset="100%" stop-color="#38bdf8" stop-opacity="0"/>
        </radialGradient>
      `
      svg.appendChild(defs)

      // 2. 绘制连线（静态line + 动态流动点）
      const lg = document.createElementNS(NS, 'g')
      const lineEls = []
      const linkPaths = []

      LINKS.forEach(([f, t], li) => {
        const a = nodes[f], b = nodes[t]
        // 基础连线
        const ln = document.createElementNS(NS, 'line')
        ln.setAttribute('x1', a.x);
        ln.setAttribute('y1', a.y)
        ln.setAttribute('x2', b.x);
        ln.setAttribute('y2', b.y)
        ln.setAttribute('stroke', 'rgba(56,189,248,.18)')
        ln.setAttribute('stroke-width', '.5')
        lg.appendChild(ln)
        lineEls.push(ln)

        // 用于流动点的路径定义
        const pid = 'p' + li
        const pe = document.createElementNS(NS, 'path')
        pe.setAttribute('id', pid)
        pe.setAttribute('d', `M${a.x} ${a.y} L${b.x} ${b.y}`)
        pe.setAttribute('fill', 'none')
        defs.appendChild(pe)
        linkPaths.push({el: pe, f, t})

        // 流动点（小圆点沿路径移动）
        const dot = document.createElementNS(NS, 'circle')
        dot.setAttribute('r', '.45')
        dot.setAttribute('fill', 'rgba(56,189,248,.75)')
        const am = document.createElementNS(NS, 'animateMotion')
        am.setAttribute('dur', (2.2 + Math.random() * 2.8) + 's')
        am.setAttribute('repeatCount', 'indefinite')
        const mp = document.createElementNS(NS, 'mpath')
        mp.setAttributeNS('http://www.w3.org/1999/xlink', 'href', '#' + pid)
        am.appendChild(mp);
        dot.appendChild(am)
        lg.appendChild(dot)
      })
      svg.appendChild(lg)

      // 3. 绘制节点（圆形+文字+交互事件）
      nodes.forEach((n, idx) => {
        const g = document.createElementNS(NS, 'g')
        g.style.cursor = 'grab'

        // 节点光晕背景
        const au = document.createElementNS(NS, 'circle')
        au.setAttribute('cx', n.x);
        au.setAttribute('cy', n.y)
        au.setAttribute('r', '6')
        au.setAttribute('fill', n.e ? 'url(#ge)' : 'url(#gn)')
        g.appendChild(au)

        // 异常节点额外添加脉冲光环动画
        if (n.e) {
          const rg = document.createElementNS(NS, 'circle')
          rg.setAttribute('cx', n.x);
          rg.setAttribute('cy', n.y)
          rg.setAttribute('r', '2.5')
          rg.setAttribute('fill', 'none');
          rg.setAttribute('stroke', '#ff4d4d')
          rg.setAttribute('stroke-width', '.7')
          const ar = document.createElementNS(NS, 'animate')
          ar.setAttribute('attributeName', 'r');
          ar.setAttribute('values', '2.5;7;2.5')
          ar.setAttribute('dur', '1.8s');
          ar.setAttribute('repeatCount', 'indefinite')
          const ao = document.createElementNS(NS, 'animate')
          ao.setAttribute('attributeName', 'stroke-opacity');
          ao.setAttribute('values', '.8;0;.8')
          ao.setAttribute('dur', '1.8s');
          ao.setAttribute('repeatCount', 'indefinite')
          rg.appendChild(ar);
          rg.appendChild(ao)
          g.appendChild(rg)
          n._rg = rg   // 保存以便拖拽时移动
        }

        // 节点中心点（实际可见点）
        const c = document.createElementNS(NS, 'circle')
        c.setAttribute('cx', n.x);
        c.setAttribute('cy', n.y)
        c.setAttribute('r', n.e ? '2.5' : '1.8')
        c.setAttribute('fill', n.e ? '#ff4d4d' : '#38bdf8')
        c.setAttribute('filter', n.e ? 'url(#fe)' : 'url(#fn)')
        if (n.e) {
          const a = document.createElementNS(NS, 'animate')
          a.setAttribute('attributeName', 'r');
          a.setAttribute('values', '2.5;3.2;2.5')
          a.setAttribute('dur', '1.1s');
          a.setAttribute('repeatCount', 'indefinite')
          c.appendChild(a)
        }
        g.appendChild(c)

        // 节点标签文字
        const tx = document.createElementNS(NS, 'text')
        tx.setAttribute('x', n.x);
        tx.setAttribute('y', n.y + 5.5)
        tx.setAttribute('fill', n.e ? '#fca5a5' : '#94a3b8')
        tx.setAttribute('font-size', '2.4');
        tx.setAttribute('text-anchor', 'middle')
        tx.setAttribute('font-weight', '700')
        tx.setAttribute('style', 'pointer-events:none;user-select:none;font-family:monospace')
        tx.textContent = n.id
        g.appendChild(tx)

        // 保存DOM元素引用，便于拖拽时更新位置
        n._el = g;
        n._c = c;
        n._au = au;
        n._tx = tx

        // 鼠标悬浮：显示详情提示框
        g.addEventListener('mouseenter', () => {
          const svgR = svg.getBoundingClientRect()
          const wrapR = this.$refs.mapWrap.getBoundingClientRect()
          const vb = svg.viewBox.baseVal
          const px = (n.x / vb.width) * svgR.width + (svgR.left - wrapR.left)
          const py = (n.y / vb.height) * svgR.height + (svgR.top - wrapR.top)

          this.tipType = n.e ? 'err' : 'ok'
          this.tipTitle = (n.e ? '【紧急告警】' : '【运行正常】') + n.id
          // 动态内容：示例数据，实际可从后端获取
          this.tipBodyHtml = `
            <div class="tip-row"><span class="tip-k">当前电压</span><span class="tip-v">${n.e ? '11.2 kV' : '10.1 kV'}</span></div>
            <div class="tip-row"><span class="tip-k">负载率</span><span class="tip-v" style="color:${n.e ? '#f87171' : '#34d399'}">${n.e ? '92%' : '45%'}</span></div>
            <div class="tip-row"><span class="tip-k">频率</span><span class="tip-v">50.02 Hz</span></div>
            ${n.e ? '<div style="margin-top:6px;font-size:10px;color:#fbbf24;font-weight:700">⚠ 三次谐波异常波动</div>' : ''}
          `
          // 计算提示框位置，避免超出边界
          const tipW = 190
          let leftPos = px + 14, topPos = py - 10
          if (leftPos + tipW > wrapR.width - 10) leftPos = px - tipW - 14
          this.tipStyle = {left: leftPos + 'px', top: topPos + 'px'}
          this.tipShow = true
        })
        g.addEventListener('mouseleave', () => {
          if (!this.drag.n) this.tipShow = false
        })
        // 鼠标按下：开始拖拽节点
        g.addEventListener('mousedown', (e) => {
          this.drag.n = n;
          this.drag.el = g
          g.style.cursor = 'grabbing'
          e.preventDefault()
        })

        svg.appendChild(g)
      })

      // 保存连线和路径引用，供拖拽时更新
      this._lineEls = lineEls
      this._linkPaths = linkPaths
    },

    // 鼠标移动时更新拖拽节点的位置及所有关联连线
    onMouseMove(e) {
      if (!this.drag.n) return
      const svg = this.$refs.mapSvg
      if (!svg) return
      const rect = svg.getBoundingClientRect()
      const vb = svg.viewBox.baseVal
      // 将鼠标坐标转换为SVG坐标系内的坐标
      let nx = (e.clientX - rect.left) / rect.width * vb.width
      let ny = (e.clientY - rect.top) / rect.height * vb.height
      nx = Math.min(Math.max(nx, 2), 98)
      ny = Math.min(Math.max(ny, 2), 88)
      const n = this.drag.n
      n.x = nx;
      n.y = ny
      // 更新节点相关SVG元素位置
      n._c.setAttribute('cx', nx);
      n._c.setAttribute('cy', ny)
      n._au.setAttribute('cx', nx);
      n._au.setAttribute('cy', ny)
      n._tx.setAttribute('x', nx);
      n._tx.setAttribute('y', ny + 5.5)
      if (n._rg) {
        n._rg.setAttribute('cx', nx);
        n._rg.setAttribute('cy', ny)
      }
      // 更新所有与该节点相连的连线
      LINKS.forEach(([f, t], li) => {
        if (f === this.nodes.indexOf(n)) {
          this._lineEls[li].setAttribute('x1', nx);
          this._lineEls[li].setAttribute('y1', ny)
        }
        if (t === this.nodes.indexOf(n)) {
          this._lineEls[li].setAttribute('x2', nx);
          this._lineEls[li].setAttribute('y2', ny)
        }
      })
      // 更新流动点的路径定义
      this._linkPaths.forEach(lp => {
        const a = this.nodes[lp.f], b = this.nodes[lp.t]
        lp.el.setAttribute('d', `M${a.x} ${a.y} L${b.x} ${b.y}`)
      })
    },

    onMouseUp() {
      // 结束拖拽，恢复鼠标样式并隐藏提示框
      if (this.drag.el) this.drag.el.style.cursor = 'grab'
      this.drag.n = null;
      this.drag.el = null
      this.tipShow = false
    },

    // ==================== API 数据加载 ====================
    // 从后端加载所有仪表盘数据（统计、告警、图表等）
    async loadAllData() {
      if (!this.apiEnabled) return
      try {
        const res = await fetch(`${this.apiBaseURL}/dashboard`)
        if (!res.ok) throw new Error(`HTTP ${res.status}`)
        const data = await res.json()
        if (data.stats) this.stats = data.stats
        if (data.alerts) this.alerts = data.alerts
        if (data.chartConfig) this.chartConfig = data.chartConfig
        if (data.deviceDataMap) this.deviceDataMap = data.deviceDataMap
        this.renderChart()
      } catch (e) {
        console.warn('接口获取失败，使用默认数据:', e)
      }
    }
  }
}
</script>

<style scoped>
/* ==================== 全局样式 ==================== */
* {
  box-sizing: border-box;
  margin: 0;
  padding: 0;
}

/* 根容器：采用Grid布局，顶部标题、中部三列、底部图表 */
#root {
  display: grid;
  height: 100vh;
  padding: 10px;
  gap: 8px;
  grid-template-rows: auto 1fr 430px;
  grid-template-columns: 1fr;
  background: #00050f;
  color: #e2e8f0;
  font-family: "PingFang SC", "Microsoft YaHei", sans-serif;
  overflow: hidden;
}

/* ==================== 顶部标题栏样式 ==================== */
.hdr {
  text-align: center;
  flex-shrink: 0;
  padding: 0 0 4px 0;
  position: relative;
}

.hdr-title {
  font-size: 34px;
  font-weight: 700;
  letter-spacing: 8px;
  color: #e0f2fe;
  text-shadow: 0 0 24px rgba(56, 189, 248, .55);
  text-transform: uppercase;
}

.hdr-sub {
  font-size: 10px;
  color: #334155;
  letter-spacing: 4px;
  margin: 5px 0 5px;
}

.hdr-clock {
  position: absolute;
  right: 20px;
  bottom: 12px;
  font-family: "Courier New", monospace;
  font-size: 20px;
  color: #38bdf8;
  font-weight: 600;
  letter-spacing: 1px;
  text-shadow: 0 0 10px rgba(56, 189, 248, 0.4);
}

.hdr-line {
  height: 1px;
  background: linear-gradient(90deg, transparent, #38bdf8 30%, #818cf8 50%, #38bdf8 70%, transparent);
  position: relative;
}

.hdr-line::after {
  content: "";
  position: absolute;
  top: -3px;
  left: 50%;
  transform: translateX(-50%);
  width: 6px;
  height: 6px;
  background: #38bdf8;
  border-radius: 50%;
  box-shadow: 0 0 10px 3px #38bdf8;
}

/* ==================== 中部三列布局 ==================== */
.mid {
  display: grid;
  grid-template-columns: 1fr 1.3fr 1fr;
  gap: 8px;
  min-height: 0;
}

/* 通用面板样式（带四角装饰） */
.pnl {
  background: rgba(2, 8, 24, .9);
  border: 1px solid rgba(56, 189, 248, .18);
  border-radius: 5px;
  position: relative;
  padding: 10px;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.pc {
  position: absolute;
  width: 8px;
  height: 8px;
}

.pc.tl {
  top: 0;
  left: 0;
  border-top: 2px solid rgba(56, 189, 248, .7);
  border-left: 2px solid rgba(56, 189, 248, .7);
}

.pc.tr {
  top: 0;
  right: 0;
  border-top: 2px solid rgba(56, 189, 248, .7);
  border-right: 2px solid rgba(56, 189, 248, .7);
}

.pc.bl {
  bottom: 0;
  left: 0;
  border-bottom: 2px solid rgba(56, 189, 248, .7);
  border-left: 2px solid rgba(56, 189, 248, .7);
}

.pc.br {
  bottom: 0;
  right: 0;
  border-bottom: 2px solid rgba(56, 189, 248, .7);
  border-right: 2px solid rgba(56, 189, 248, .7);
}

.pnl-title {
  font-size: 18px;
  font-weight: 600;
  color: #38bdf8;
  letter-spacing: 2px;
  text-transform: uppercase;
  margin-bottom: 8px;
  display: flex;
  align-items: center;
  gap: 5px;
  flex-shrink: 0;
}

.pnl-title::before {
  content: "";
  display: inline-block;
  width: 2px;
  height: 10px;
  background: #38bdf8;
  box-shadow: 0 0 5px #38bdf8;
  flex-shrink: 0;
}

/* 左列统计面板样式 */
.left-col {
  display: flex;
  flex-direction: column;
  gap: 8px;
  height: 100%;
  min-height: 0;
}

.stat-pnl {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
}

.stat-grid {
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: 5px;
  flex: 1;
  min-height: 0;
}

.sc {
  background: rgba(10, 20, 50, .8);
  border: 1px solid rgba(56, 189, 248, .1);
  border-radius: 3px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 6px 4px;
}

.sc-lbl {
  font-size: 14px;
  color: #e0f2fe;
  letter-spacing: 5px;
  margin-bottom: 5px;
  text-align: center;
}

.sc-val {
  font-size: 28px;
  font-weight: 700;
  line-height: 1;
}

.sc-en {
  font-size: 14px;
  letter-spacing: 1px;
  margin-top: 6px;
  font-weight: 400;
}

.en-info {
  color: #38bdf8;
  opacity: 0.7;
}

.en-ok {
  color: #34d399;
  opacity: 0.7;
}

.en-warn {
  color: #f87171;
  opacity: 0.7;
  animation: blink 1.4s ease-in-out infinite;
}

.v-info {
  color: #38bdf8;
  text-shadow: 0 0 8px rgba(56, 189, 248, .5);
}

.v-ok {
  color: #34d399;
  text-shadow: 0 0 8px rgba(52, 211, 153, .5);
}

.v-warn {
  color: #f87171;
  text-shadow: 0 0 8px rgba(248, 113, 113, .5);
  animation: blink 1.4s ease-in-out infinite;
}

@keyframes blink {
  0%, 100% {
    opacity: 1;
  }
  50% {
    opacity: .5;
  }
}

/* 中列拓扑图样式 */
.map-pnl {
  display: flex;
  flex-direction: column;
}

svg {
  flex: 1;
  width: 100%;
  min-height: 0;
}

/* 右列告警动态样式 */
.right-col {
  display: flex;
  flex-direction: column;
  min-height: 0;
  height: 100%;
}

.alert-header-wrapper {
  flex-shrink: 0;
  background: rgba(2, 8, 24, 1);
  z-index: 10;
}

.alert-list {
  flex: 1;
  overflow: hidden;
  position: relative;
}

.al-table {
  width: 100%;
  border-collapse: collapse;
  font-size: 18px;
  table-layout: fixed;
}

#alerts-tbody {
  display: block;
  animation: scrollTable 25s linear infinite; /* 滚动动画 */
}

#alerts-tbody:hover {
  animation-play-state: paused; /* 鼠标悬停时暂停滚动 */
}

@keyframes scrollTable {
  0% {
    transform: translateY(0);
  }
  100% {
    transform: translateY(-50%);
  }
  /* 滚动一半高度（因为双倍数据） */
}

/* 列宽定义 */
.col-dot {
  width: 20px;
}

.col-time {
  width: 80px;
}

.col-device {
  width: 160px;
}

.col-metric {
  width: 100px;
}

.col-val {
  width: 80px;
}

.col-threshold {
  width: auto;
}

.al-table th {
  text-align: left;
  padding: 18px 6px;
  color: #38bdf8;
  font-weight: 600;
  border-bottom: 1px solid rgba(56, 189, 248, .3);
}

.al-table td {
  padding: 20px 8px;
  border-bottom: 1px solid rgba(56, 189, 248, .08);
  color: #cbd5e1;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

#alerts-tbody tr {
  display: table;
  width: 100%;
  table-layout: fixed;
}

.al-dot {
  width: 7px;
  height: 7px;
  border-radius: 50%;
  background: #f87171;
  box-shadow: 0 0 5px #f87171;
  animation: blink 1.4s infinite;
  display: inline-block;
}

.al-device {
  font-weight: 600;
  color: #e2e8f0;
}

.al-metric {
  color: #94a3b8;
}

.al-value-warn {
  color: #f87171;
  font-weight: 700;
}

.al-value-normal {
  color: #34d399;
}

.al-threshold {
  color: #64748b;
  font-family: monospace;
}

.al-time {
  color: #475569;
  font-family: monospace;
}

/* 底部图表样式 */
.bot-pnl {
  min-height: 0;
  display: flex;
  flex-direction: column;
}

#chart {
  width: 100%;
  flex: 1;
  min-height: 0;
}

/* 悬浮提示框样式 */
.tip {
  position: absolute;
  pointer-events: none;
  z-index: 50;
  min-width: 180px;
  border-radius: 5px;
  padding: 10px 12px;
  font-size: 11px;
  opacity: 0;
  transition: opacity .15s;
  display: none;
}

.tip.show {
  opacity: 1;
  display: block;
}

.tip.err {
  background: rgba(40, 0, 0, .97);
  border: 1px solid #ef4444;
  box-shadow: 0 0 16px rgba(239, 68, 68, .35);
}

.tip.ok {
  background: rgba(0, 8, 28, .97);
  border: 1px solid #38bdf8;
  box-shadow: 0 0 16px rgba(56, 189, 248, .25);
}

.tip-ttl {
  font-size: 12px;
  font-weight: 700;
  margin-bottom: 6px;
  padding-bottom: 5px;
  border-bottom: 1px solid rgba(255, 255, 255, .1);
}

.tip-ttl.err {
  color: #f87171;
}

.tip-ttl.ok {
  color: #38bdf8;
}

.tip-row {
  display: flex;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 3px;
}

.tip-k {
  color: #64748b;
  font-size: 10px;
}

.tip-v {
  font-weight: 600;
  font-size: 10px;
}

/* 图表控制栏样式 */
.pnl-title-ctrls {
  margin-left: auto;
  display: flex;
  gap: 12px;
  padding-right: 15px;
  align-items: center;
}

.ctrl-select, .ctrl-date {
  background: rgba(10, 20, 50, 0.9);
  border: 1px solid rgba(56, 189, 248, 0.4);
  color: #38bdf8;
  font-size: 16px;
  padding: 4px 10px;
  border-radius: 4px;
  outline: none;
  cursor: pointer;
  font-family: inherit;
  transition: all 0.3s;
}

.ctrl-select:hover, .ctrl-date:hover {
  border-color: #818cf8;
  box-shadow: 0 0 8px rgba(56, 189, 248, 0.3);
}

.ctrl-date::-webkit-calendar-picker-indicator {
  filter: invert(0.6) sepia(1) saturate(5) hue-rotate(175deg);
  cursor: pointer;
  opacity: 0.8;
}

.ctrl-select option {
  background: #00050f;
  color: #e2e8f0;
}
</style>
