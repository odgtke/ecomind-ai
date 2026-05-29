import request from '@/utils/request'

// 查询能耗数据列表
export function listEnergyData(query) {
  return request({
    url: '/carbon/energy-data/list',
    method: 'get',
    params: query
  })
}

// 查询能耗数据详细
export function getEnergyData(dataId) {
  return request({
    url: '/carbon/energy-data/' + dataId,
    method: 'get'
  })
}

// 新增能耗数据
export function addEnergyData(data) {
  return request({
    url: '/carbon/energy-data',
    method: 'post',
    data: data
  })
}

// 修改能耗数据
export function updateEnergyData(data) {
  return request({
    url: '/carbon/energy-data',
    method: 'put',
    data: data
  })
}

// 删除能耗数据
export function delEnergyData(dataIds) {
  return request({
    url: '/carbon/energy-data/' + dataIds,
    method: 'delete'
  })
}

// 批量导入能耗数据
export function importEnergyData(enterpriseId, dataList, createBy) {
  return request({
    url: '/carbon/energy-data/import',
    method: 'post',
    params: { enterpriseId, createBy },
    data: dataList
  })
}

// 下载导入模板
export function getImportTemplate() {
  return request({
    url: '/carbon/energy-data/import/template',
    method: 'get'
  })
}

// IoT数据推送
export function pushIotData(data) {
  return request({
    url: '/carbon/energy-data/iot/push',
    method: 'post',
    data: data
  })
}
