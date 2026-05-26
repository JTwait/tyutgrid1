import request from '@/utils/request'

// 获取风电数据
export function getDataOfWind() {

  return request({
    url: '/getDataOfWind',
    method: 'post'
  })
}
// 获取热力图数据
export function list3() {

  return request({
    url: '/list3',
    method: 'get'
  })
}
export function list2() {

  return request({
    url: '/list2',
    method: 'get'
  })
}

export function getDataOfWindInterval() {

  return request({
    url: '/getDataOfWindInterval',
    method: 'post',
    timeout: 50000000000000000
  })
}

export function getDataOfWindPoint() {

  return request({
    url: '/getDataOfWindPoint',
    method: 'post',
    timeout: 50000000000000000
  })
}

export function getMapOfHistoryDataOfWind(time) {
  const data = {
    time
  }
  return request({
    url: '/getMapOfHistoryDataOfWind',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}

export function getMapOfForecastDataOfWind(time) {
  const data = {
    time
  }
  return request({
    url: '/getMapOfForecastDataOfWind',
    method: 'post',
    data: data,
    timeout: 50000000000000000
  })
}
