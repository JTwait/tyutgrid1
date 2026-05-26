import request from '@/utils/request'

// 查询用户数量
export function getUserListTotal() {
  return request({
    url: '/getUserListTotal',
    method: 'get'
  })
}
