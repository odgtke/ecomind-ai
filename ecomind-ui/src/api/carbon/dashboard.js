import request from '@/utils/request'

// 获取碳核算汇总数据
export function getDashboardSummary(enterpriseId, periodType = 'monthly') {
  return request({
    url: '/carbon/dashboard/summary',
    method: 'get',
    params: { enterpriseId, periodType }
  })
}

// 获取排放趋势分析
export function getDashboardTrend(enterpriseId, periodType = 'monthly', limit = 12) {
  return request({
    url: '/carbon/dashboard/trend',
    method: 'get',
    params: { enterpriseId, periodType, limit }
  })
}

// 获取 Scope 1/2/3 排放结构
export function getScopeStructure(enterpriseId, periodType = 'monthly') {
  return request({
    url: '/carbon/dashboard/scope-structure',
    method: 'get',
    params: { enterpriseId, periodType }
  })
}

// 获取数据质量评分
export function getDataQuality() {
  return request({
    url: '/carbon/dashboard/data-quality',
    method: 'get'
  })
}

// 获取异常数据列表
export function getAnomalies() {
  return request({
    url: '/carbon/dashboard/anomalies',
    method: 'get'
  })
}
