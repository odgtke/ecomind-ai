import request from '@/utils/request'
import type { ApiResponse, KpiData, TrendData, ChartData } from '@/types'

export const getKpiData = (): Promise<ApiResponse<KpiData[]>> => {
  return request.get('/dashboard/kpi')
}

export const getEmissionTrend = (): Promise<ApiResponse<TrendData[]>> => {
  return request.get('/dashboard/emission-trend')
}

export const getEmissionStructure = (): Promise<ApiResponse<ChartData[]>> => {
  return request.get('/dashboard/emission-structure')
}

export const getReductionProgress = (): Promise<ApiResponse<ChartData[]>> => {
  return request.get('/dashboard/reduction-progress')
}
