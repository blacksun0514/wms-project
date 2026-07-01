import request from '../utils/request'

export const getOutboundList = (params) => {
  return request({
    url: '/outbound/list',
    method: 'get',
    params
  })
}

export const getOutboundById = (id) => {
  return request({
    url: `/outbound/${id}`,
    method: 'get'
  })
}

export const createOutbound = (data) => {
  return request({
    url: '/outbound',
    method: 'post',
    data
  })
}

export const updateOutbound = (id, data) => {
  return request({
    url: `/outbound/${id}`,
    method: 'put',
    data
  })
}

export const deleteOutbound = (id) => {
  return request({
    url: `/outbound/${id}`,
    method: 'delete'
  })
}

export const approveOutbound = (id) => {
  return request({
    url: `/outbound/${id}/approve`,
    method: 'post'
  })
}