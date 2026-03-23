import request from '@/utils/request'

// 查询售后列表
export function listSale(query) {
  return request({
    url: '/biz/sale/list',
    method: 'get',
    params: query
  })
}

// 查询售后详细
export function getSale(id) {
  return request({
    url: '/biz/sale/' + id,
    method: 'get'
  })
}

// 新增售后
export function addSale(data) {
  return request({
    url: '/biz/sale',
    method: 'post',
    data: data
  })
}

// 修改售后
export function updateSale(data) {
  return request({
    url: '/biz/sale',
    method: 'put',
    data: data
  })
}

// 删除售后
export function delSale(id) {
  return request({
    url: '/biz/sale/' + id,
    method: 'delete'
  })
}
