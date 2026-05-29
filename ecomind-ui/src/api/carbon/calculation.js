import request from '@/utils/request'

// 执行碳核算
export function executeCalculation(data) {
  return request({
    url: '/carbon/calculate',
    method: 'post',
    data: data
  })
}

// 查询核算任务状态
export function getCalculationStatus(taskId) {
  return request({
    url: '/carbon/calculate/status/' + taskId,
    method: 'get'
  })
}

// 查询核算结果列表
export function listCalculationResult(query) {
  return request({
    url: '/carbon/calculation-result/list',
    method: 'get',
    params: query
  })
}

// 查询核算结果详情
export function getCalculationResult(resultId) {
  return request({
    url: '/carbon/calculation-result/' + resultId,
    method: 'get'
  })
}

// 查询核算明细
export function getCalculationDetails(resultId) {
  return request({
    url: '/carbon/calculation-result/' + resultId + '/details',
    method: 'get'
  })
}
