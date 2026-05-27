import request from '@/utils/request'
import type { ApiResponse, ReportItem } from '@/types'

export const getReportList = (): Promise<ApiResponse<ReportItem[]>> => {
  return request.get('/report/list')
}

export const createReport = (data: Partial<ReportItem>): Promise<ApiResponse<null>> => {
  return request.post('/report', data)
}

export const deleteReport = (id: number): Promise<ApiResponse<null>> => {
  return request.delete(`/report/${id}`)
}
