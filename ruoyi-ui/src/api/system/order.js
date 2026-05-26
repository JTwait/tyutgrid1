import request from '@/utils/request'

//订单列表分页查询
export function selectModuleOrderList(query) {
  return request({
    url: 'selectModuleOrderList',
    method: 'get',
    params: query
  })
}

//订单列表条件查询
export function selectModuleOrderListOfCondition(number, date) {
  const data = {
    number,
    date
  }
  return request({
    url: 'selectModuleOrderListOfCondition',
    method: 'post',
    data: data
  })
}

//我的能源信息列表查询
export function selectModuleCommodityByUserName() {
  return request({
    url: 'selectModuleCommodityByUserName',
    method: 'get',
  })
}

//增加库存
export function insertModuleCommodityOfStock(stock) {
  const data = {
    stock
  }
  return request({
    url: 'insertModuleCommodityOfStock',
    method: 'post',
    data: data
  })
}

//上架
export function putOnShelves(number, price, address, sellTime) {
  const data = {
    number,
    price,
    address,
    sellTime
  }
  return request({
    url: 'putOnShelves',
    method: 'post',
    data: data
  })
}
//下架
export function outOnShelves() {
  return request({
    url: 'outOnShelves',
    method: 'post',
  })
}

//在售能源界面分页查询
export function selectModuleCommodityList() {
  return request({
    url: 'selectModuleCommodityList',
    method: 'get',
  })
}

//购买
export function buyModuleCommodity(id, number) {
  const data = {
    id,
    number
  }
  return request({
    url: 'buyModuleCommodity',
    method: 'post',
    data: data
  })
}
