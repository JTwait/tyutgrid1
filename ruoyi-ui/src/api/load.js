import request from '@/utils/request'

// 获取负荷数据
export function getDataOfLoad(time) {
  const data = {
    time
  }
  return request({
    url: '/getDataOfLoad',
    method: 'post',
    data: data
  })
}


//获取负荷点预测
export function getDataOfLoad_point(time, name) {
  const data = {
    time,
    name
  }
  return request({
    url: '/getDataOfLoad_point',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}
//获取负荷区间预测
export function getDataOfLoad_Interval(time, name) {
  const data = {
    time,
    name
  }
  return request({
    url: '/getDataOfLoad_Interval',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

export function getMapOfHistoryDataOfLoad(time) {
  const data = {
    time
  }
  return request({
    url: '/getMapOfHistoryDataOfLoad',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

export function getMapOfForecastDataOfLoad(time) {
  const data = {
    time
  }
  return request({
    url: '/getMapOfForecastDataOfLoad',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

