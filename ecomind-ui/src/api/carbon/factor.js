import request from '@/utils/request'

// 查询排放因子列表
export function listFactor(query) {
  return request({
    url: '/carbon/emission-factor/list',
    method: 'get',
    params: query
  })
}

// 查询排放因子详细
export function getFactor(factorId) {
  return request({
    url: '/carbon/emission-factor/' + factorId,
    method: 'get'
  })
}

// 按分类树形展示
export function getFactorTree(query) {
  return request({
    url: '/carbon/emission-factor/tree',
    method: 'get',
    params: query
  })
}

// 新增排放因子
export function addFactor(data) {
  return request({
    url: '/carbon/emission-factor',
    method: 'post',
    data: data
  })
}

// 修改排放因子
export function updateFactor(data) {
  return request({
    url: '/carbon/emission-factor',
    method: 'put',
    data: data
  })
}

// 删除排放因子
export function delFactor(factorIds) {
  return request({
    url: '/carbon/emission-factor/' + factorIds,
    method: 'delete'
  })
}
