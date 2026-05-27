// 通用类型定义

export interface ApiResponse<T = unknown> {
  code: number
  msg: string
  data: T
}

export interface UserInfo {
  userId: number
  username: string
  nickname: string
  avatar?: string
  roles: string[]
  permissions: string[]
}

export interface LoginForm {
  username: string
  password: string
  code?: string
  uuid?: string
}

export interface KpiData {
  title: string
  value: string | number
  unit: string
  trend: number
  trendType: 'up' | 'down' | 'neutral'
  color?: string
}

export interface CarbonRecord {
  id: number
  enterprise: string
  scope: string
  period: string
  emission: number
  status: '已核算' | '核算中' | '待审核'
  createTime: string
}

export interface ReportItem {
  id: number
  name: string
  standard: string
  status: '已完成' | '生成中' | '草稿'
  createTime: string
  updateTime: string
}

export interface SupplierItem {
  id: number
  name: string
  industry: string
  rating: 'A' | 'B' | 'C' | 'D'
  co2e: number
  progress: number
  contact: string
}

export interface ChartData {
  name: string
  value: number
}

export interface TrendData {
  date: string
  value: number
  target?: number
}
