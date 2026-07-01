import request from '../utils/request'

export const getSupplierList = (params) => {
  return request({
    url: '/supplier/list',
    method: 'get',
    params
  })
}

export const getSupplierById = (id) => {
  return request({
    url: `/supplier/${id}`,
    method: 'get'
  })
}

export const createSupplier = (data) => {
  return request({
    url: '/supplier',
    method: 'post',
    data
  })
}

export const updateSupplier = (id, data) => {
  return request({
    url: `/supplier/${id}`,
    method: 'put',
    data
  })
}

export const deleteSupplier = (id) => {
  return request({
    url: `/supplier/${id}`,
    method: 'delete'
  })
}