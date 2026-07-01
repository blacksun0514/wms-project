import request from '../utils/request'

export const getWarehouseList = (params) => {
  return request({
    url: '/warehouse/list',
    method: 'get',
    params
  })
}

export const getWarehouseById = (id) => {
  return request({
    url: `/warehouse/${id}`,
    method: 'get'
  })
}

export const createWarehouse = (data) => {
  return request({
    url: '/warehouse',
    method: 'post',
    data
  })
}

export const updateWarehouse = (id, data) => {
  return request({
    url: `/warehouse/${id}`,
    method: 'put',
    data
  })
}

export const deleteWarehouse = (id) => {
  return request({
    url: `/warehouse/${id}`,
    method: 'delete'
  })
}