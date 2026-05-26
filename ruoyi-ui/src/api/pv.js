import request from '@/utils/request'

// 获取光伏数据
export function getDataOfPV(time) {
  const data = {
    time
  }

  return request({
    url: '/getDataOfPV',
    method: 'post',
    data: data
  })
}

// 获取热力图数据
export function listOfR() {

  return request({
    url: '/listOfR',
    method: 'get'
  })
}

export function getDataOfPV_point(time, name) {
  const data = {
    time,
    name
  }
  return request({
    url: '/getDataOfPV_point',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}
export function getDataOfPVvvvvvv(time, name) {
  const data = {
    time,
    name
  }
  return request({
    url: '/getDataOfPVvvvvvv',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}
export function PowerGenerationPlan(time) {
  const data = {
    time
  }
  return request({
    url: '/PowerGenerationPlan',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

export function getMapOfHistoryDataOfPv(time) {
  const data = {
    time
  }
  return request({
    url: '/getMapOfHistoryDataOfPv',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

export function getOptimizeScheduling(time, method) {
  const data = {
    time,
    method
  }
  return request({
    url: '/getOptimizeScheduling',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

export function getMapOfForecastDataOfPv(time, method) {
  const data = {
    time,
    method
  }
  return request({
    url: '/getMapOfForecastDataOfPv',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}
