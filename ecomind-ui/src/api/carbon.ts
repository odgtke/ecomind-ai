import request from '@/utils/request'
import type { ApiResponse, CarbonRecord } from '@/types'

export const getCarbonList = (params?: Record<string, unknown>): Promise<ApiResponse<{ list: CarbonRecord[], total: number }>> => {
  return request.get('/carbon/list', { params })
}

export const addCarbonRecord = (data: Partial<CarbonRecord>): Promise<ApiResponse<null>> => {
  return request.post('/carbon', data)
}

export const updateCarbonRecord = (data: Partial<CarbonRecord>): Promise<ApiResponse<null>> => {
  return request.put('/carbon', data)
}

export const deleteCarbonRecord = (id: number): Promise<ApiResponse<null>> => {
  return request.delete(`/carbon/${id}`)
}
