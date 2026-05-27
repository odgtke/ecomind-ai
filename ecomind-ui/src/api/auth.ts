import request from '@/utils/request'
import type { ApiResponse, LoginForm, UserInfo } from '@/types'

export const login = (data: LoginForm): Promise<ApiResponse<{ token: string }>> => {
  return request.post('/auth/login', data)
}

export const getUserInfo = (): Promise<ApiResponse<UserInfo>> => {
  return request.get('/auth/info')
}

export const logout = (): Promise<ApiResponse<null>> => {
  return request.post('/auth/logout')
}
