import request from '@/utils/request'
import type { MCPResponse } from '@/types'

export interface StatsData {
  studentCount: number
  clazzCount: number
}

export const getStats = (): Promise<MCPResponse<StatsData>> => {
  return request.get('/dashboard/stats')
}
