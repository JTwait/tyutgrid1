import request from '@/utils/request'

// 查询参数列表
export function dataDisplay(query) {
  return request({
    url: '/dataDisplay',
    method: 'get',
    params: query
  })
}
// 光伏预测
export function pvButton(method) {
  return request({
    url: '/pvButton',
    method: 'post',
    data: { method },
    timeout: 50000000000000000
  })
}
// 风电预测
export function windButton(method) {
  return request({
    url: '/windButton',
    method: 'post',
    data: { method },
    timeout: 50000000000000000
  })
}
// 负荷预测
export function loadButton(method) {
  return request({
    url: '/loadButton',
    method: 'post',
    data: { method },
    timeout: 50000000000000000
  })
}
