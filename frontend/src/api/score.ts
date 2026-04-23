import request from '@/utils/request'
import type { Score, PageResult, MCPResponse } from '@/types'

export const getScoreList = (params: {
  pageNum: number
  pageSize: number
}): Promise<MCPResponse<PageResult<Score>>> => {
  return request.get('/score/list', { params })
}

export const addScore = (data: Score): Promise<MCPResponse<void>> => {
  return request.post('/score/add', data)
}

export const updateScore = (data: Score): Promise<MCPResponse<void>> => {
  return request.put('/score/update', data)
}

export const deleteScore = (id: number): Promise<MCPResponse<void>> => {
  return request.delete(`/score/delete/${id}`)
}
