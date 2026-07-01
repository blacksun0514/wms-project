import request from '../utils/request'

export const getInventoryList = (params) => {
  return request({
    url: '/inventory/list',
    method: 'get',
    params
  })
}

export const getInventoryById = (id) => {
  return request({
    url: `/inventory/${id}`,
    method: 'get'
  })
}

export const updateInventory = (id, data) => {
  return request({
    url: `/inventory/${id}`,
    method: 'put',
    data
  })
}

export const deleteInventory = (id) => {
  return request({
    url: `/inventory/${id}`,
    method: 'delete'
  })
}

export const getInventoryStatistics = () => {
  return request({
    url: '/inventory/statistics',
    method: 'get'
  })
}