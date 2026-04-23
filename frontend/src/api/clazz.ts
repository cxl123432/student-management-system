import request from '@/utils/request'
import type { Clazz, MCPResponse } from '@/types'

export const getClazzAll = (): Promise<MCPResponse<Clazz[]>> => {
  return request.get('/clazz/all')
}

export const getClazzList = (): Promise<MCPResponse<Clazz[]>> => {
  return request.get('/clazz/list')
}

export const addClazz = (data: Clazz): Promise<MCPResponse<void>> => {
  return request.post('/clazz/add', data)
}

export const updateClazz = (data: Clazz): Promise<MCPResponse<void>> => {
  return request.put('/clazz/update', data)
}

export const deleteClazz = (id: number): Promise<MCPResponse<void>> => {
  return request.delete(`/clazz/delete/${id}`)
}
