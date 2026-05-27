import request from '@/utils/request'
import type { ApiResponse, SupplierItem } from '@/types'

export const getSupplierList = (): Promise<ApiResponse<SupplierItem[]>> => {
  return request.get('/supply/list')
}

export const addSupplier = (data: Partial<SupplierItem>): Promise<ApiResponse<null>> => {
  return request.post('/supply', data)
}
