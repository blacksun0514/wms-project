import request from '../utils/request'

export const getInboundList = (params) => {
  return request({
    url: '/inbound/list',
    method: 'get',
    params
  })
}

export const getInboundById = (id) => {
  return request({
    url: `/inbound/${id}`,
    method: 'get'
  })
}

export const createInbound = (data) => {
  return request({
    url: '/inbound',
    method: 'post',
    data
  })
}

export const updateInbound = (id, data) => {
  return request({
    url: `/inbound/${id}`,
    method: 'put',
    data
  })
}

export const deleteInbound = (id) => {
  return request({
    url: `/inbound/${id}`,
    method: 'delete'
  })
}

export const approveInbound = (id) => {
  return request({
    url: `/inbound/${id}/approve`,
    method: 'post'
  })
}