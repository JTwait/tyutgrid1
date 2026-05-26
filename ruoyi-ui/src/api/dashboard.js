/**
 * 调度整体面板 — API 接口层
 * 路径：src/api/scheduler/dashboard.js
 *
 * 使用方式：将下方每个函数内的 mock 数据替换为真实 request() 调用即可。
 * RuoYi 的 request 封装在 @/utils/request，已自动携带 Token 和 baseURL。
 *
 * 示例：
 *   import request from '@/utils/request'
 *   export function getTaskStats(period) {
 *     return request({ url: '/scheduler/task/stats', method: 'get', params: { period } })
 *   }
 */

// import request from '@/utils/request'

/* ─────────────────────────────────────────────────────────
   1. 调度任务状态统计
   GET /scheduler/task/stats?period=today|week|month
   响应：{ complete, failed, skipped, terminated, overtime, running, scheduled }
───────────────────────────────────────────────────────── */
export function getTaskStats(period = 'today') {
  // return request({ url: '/scheduler/task/stats', method: 'get', params: { period } })
  return Promise.resolve({
    complete: 24703, failed: 12, skipped: 8,
    terminated: 5, overtime: 23, running: 18, scheduled: 201
  })
}

/* ─────────────────────────────────────────────────────────
   2. 主节点健康状态
   GET /scheduler/master/health
   响应：{ status: '正常'|'异常'|'告警', ip: '10.10.49.67' }
───────────────────────────────────────────────────────── */
export function getMasterHealth() {
  // return request({ url: '/scheduler/master/health', method: 'get' })
  return Promise.resolve({ status: '正常', ip: '10.10.49.67' })
}

/* ─────────────────────────────────────────────────────────
   3. 执行机健康状态
   GET /scheduler/executor/health
   响应：{ normal: 1, abnormal: 0 }
───────────────────────────────────────────────────────── */
export function getExecutorHealth() {
  // return request({ url: '/scheduler/executor/health', method: 'get' })
  return Promise.resolve({ normal: 1, abnormal: 0 })
}

/* ─────────────────────────────────────────────────────────
   4. 中间件状态监控
   GET /scheduler/middleware/status
   响应：[{ name, status: '正常'|'慢'|'异常', statusClass: 'normal'|'slow'|'error' }]
───────────────────────────────────────────────────────── */
export function getMiddlewareStatus() {
  // return request({ url: '/scheduler/middleware/status', method: 'get' })
  return Promise.resolve([
    { name: 'Redis',     status: '正常', statusClass: 'normal' },
    { name: 'Zookeeper', status: '正常', statusClass: 'normal' },
    { name: 'MQ',        status: '慢',   statusClass: 'slow'   }
  ])
}

/* ─────────────────────────────────────────────────────────
   5. 耗时任务 TOP5
   GET /scheduler/task/time-top5?period=today|week|month
   响应：[{ name, time }]  // time: '70s'
───────────────────────────────────────────────────────── */
export function getTimeTopTasks(period = 'today') {
  // return request({ url: '/scheduler/task/time-top5', method: 'get', params: { period } })
  return Promise.resolve([
    { name: 'hspm_InfoGroupFieldAnalysis_SKDJ_S', time: '70s' },
    { name: 'bos_chen_test_0921',                 time: '32s' },
    { name: 'bos_chen_test_0921',                 time: '31s' },
    { name: 'bos_chen_test_0921',                 time: '31s' },
    { name: 'bos_chen_test_0921',                 time: '31s' }
  ])
}

/* ─────────────────────────────────────────────────────────
   6. 执行任务次数趋势（折线图）
   GET /scheduler/task/exec-count-trend?period=today|week|month
   响应：{
     labels: ['0h','1h',...],
     datasets: { biz: [...], realtime: [...], workflow: [...] }
   }
───────────────────────────────────────────────────────── */
export function getExecCountTrend(period = 'today') {
  // return request({ url: '/scheduler/task/exec-count-trend', method: 'get', params: { period } })
  const hours = Array.from({ length: 16 }, (_, i) => `${i}h`)
  const biz = [1850, 1820, 1780, 1900, 1920, 1850, 1800, 1750, 900, 600, 400, 200, 150, 100, 80, 50]
  const realtime = Array(16).fill(0).map(() => Math.floor(Math.random() * 5))
  const workflow = Array(16).fill(0).map(() => Math.floor(Math.random() * 3))
  return Promise.resolve({ labels: hours, datasets: { biz, realtime, workflow } })
}

/* ─────────────────────────────────────────────────────────
   7. 最近 5 条执行记录
   GET /scheduler/task/recent-records?limit=5
   响应：[{ name, statusClass: 'complete'|'running'|'failed', statusLabel }]
───────────────────────────────────────────────────────── */
export function getRecentRecords() {
  // return request({ url: '/scheduler/task/recent-records', method: 'get', params: { limit: 5 } })
  return Promise.resolve([
    { name: 'bos_i18nbd_ERT-03',                    statusClass: 'complete', statusLabel: '完成' },
    { name: 'aca_autocreate16049745197584',           statusClass: 'complete', statusLabel: '完成' },
    { name: 'irew_InputInvoiceAuditTask_SKDJ_S',     statusClass: 'complete', statusLabel: '完成' },
    { name: 'ifm_InnerAcctBalanceUpdateJob_SKDJ_S',  statusClass: 'complete', statusLabel: '完成' },
    { name: 'mai_GoodsCopyToFullText_SKDJ_S',        statusClass: 'complete', statusLabel: '完成' }
  ])
}

/* ─────────────────────────────────────────────────────────
   8. 调度计划产生任务数 TOP5
   GET /scheduler/plan/task-count-top5?period=today|week|month
   响应：[{ name, count }]
───────────────────────────────────────────────────────── */
export function getPlanTopTasks(period = 'today') {
  // return request({ url: '/scheduler/plan/task-count-top5', method: 'get', params: { period } })
  return Promise.resolve([
    { name: 'chen_test_0921',                    count: 4555 },
    { name: 'mai_GoodsCopyToFullText_SKDP_S',    count: 911  },
    { name: 'sim_sync_TG_invoice_SKDP_S',        count: 911  },
    { name: 'sim_alle_not_login_SKDP_S',         count: 911  },
    { name: 'sys_OnlineUserMaxSchedule_SKDP_S',  count: 911  }
  ])
}

/* ─────────────────────────────────────────────────────────
   9. 执行机运行任务数（柱状图）
   GET /scheduler/executor/running-tasks
   响应：{
     executors: ['10.10.49.67', ...],
     datasets: { biz: [...], realtime: [...], workflow: [...] }
   }
───────────────────────────────────────────────────────── */
export function getExecutorRunningTasks() {
  // return request({ url: '/scheduler/executor/running-tasks', method: 'get' })
  return Promise.resolve({
    executors: ['10.10.49.67'],
    datasets: { biz: [4], realtime: [0], workflow: [0] }
  })
}

/* ─────────────────────────────────────────────────────────
   10. 异常日志
   GET /scheduler/task/anomaly-logs?limit=5
   响应：[{ name, time }]  // time: '0分钟前'
───────────────────────────────────────────────────────── */
export function getAnomalyLogs() {
  // return request({ url: '/scheduler/task/anomaly-logs', method: 'get', params: { limit: 5 } })
  return Promise.resolve([
    { name: 'hrcs_MsgCenterRetryTask2022_SKDJ_S',   time: '0分钟前' },
    { name: 'hcdm_AdjSalaryPushTask_SKDJ_S',        time: '0分钟前' },
    { name: 'aqap_pay_job_SKDJ_S',                  time: '0分钟前' },
    { name: 'aqap_querypay_job_SKDJ_S',             time: '0分钟前' },
    { name: 'aqap_ebgCurAndFixedBizTask_SKDJ_S',    time: '0分钟前' }
  ])
}
