import request from '@/utils/request'
import type { ApiResponse, TrendData, ChartData } from '@/types'

export const getRealtimeEmission = (): Promise<ApiResponse<TrendData[]>> => {
  return request.get('/visual/realtime')
}

export const getHeatmapData = (): Promise<ApiResponse<ChartData[]>> => {
  return request.get('/visual/heatmap')
}

export const getTargetProgress = (): Promise<ApiResponse<ChartData[]>> => {
  return request.get('/visual/target-progress')
}
