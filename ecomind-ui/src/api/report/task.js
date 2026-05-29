import request from '@/utils/request'

// ==================== 报告任务管理 ====================

// 查询报告任务列表
export function listReportTask(query) {
  return request({
    url: '/ai/report-tasks',
    method: 'get',
    params: query
  })
}

// 查询报告任务详情
export function getReportTask(taskId) {
  return request({
    url: `/ai/report-tasks/${taskId}`,
    method: 'get'
  })
}

// 创建报告生成任务
export function createReportTask(data) {
  return request({
    url: '/ai/report-tasks',
    method: 'post',
    data: data
  })
}

// 删除报告任务
export function delReportTask(taskIds) {
  return request({
    url: `/ai/report-tasks/${taskIds}`,
    method: 'delete'
  })
}

// ==================== 报告内容管理 ====================

// 获取报告内容快照
export function getReportContent(taskId) {
  return request({
    url: `/ai/report-content/${taskId}`,
    method: 'get'
  })
}

// ==================== 报告模板管理 ====================

// 查询报告模板列表
export function listReportTemplate(query) {
  return request({
    url: '/ai/report-templates',
    method: 'get',
    params: query
  })
}

// 查询报告模板详情
export function getReportTemplate(templateId) {
  return request({
    url: `/ai/report-templates/${templateId}`,
    method: 'get'
  })
}

// 新增报告模板
export function addReportTemplate(data) {
  return request({
    url: '/ai/report-templates',
    method: 'post',
    data: data
  })
}

// 修改报告模板
export function updateReportTemplate(templateId, data) {
  return request({
    url: `/ai/report-templates/${templateId}`,
    method: 'put',
    data: data
  })
}

// 删除报告模板
export function delReportTemplate(templateIds) {
  return request({
    url: `/ai/report-templates/${templateIds}`,
    method: 'delete'
  })
}

// ==================== 报告审核管理 ====================

// 获取报告审核记录
export function getReportReview(taskId) {
  return request({
    url: `/ai/report-review/${taskId}`,
    method: 'get'
  })
}

// 提交报告审核
export function submitReportReview(data) {
  return request({
    url: '/ai/report-review',
    method: 'post',
    data: data
  })
}

// ==================== 报告数据填充 ====================

// 获取报告数据填充列表
export function getReportDataFill(taskId) {
  return request({
    url: `/ai/report-data-fill/${taskId}`,
    method: 'get'
  })
}
