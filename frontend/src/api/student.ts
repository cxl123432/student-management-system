import request from '@/utils/request'
import type { Student, PageResult, MCPResponse } from '@/types'

export const getStudentList = (params: {
  pageNum: number
  pageSize: number
  name?: string
  sno?: string
}): Promise<MCPResponse<PageResult<Student>>> => {
  return request.get('/student/list', { params })
}

export const getStudentById = (id: number): Promise<MCPResponse<Student>> => {
  return request.get(`/student/${id}`)
}

export const addStudent = (data: Student): Promise<MCPResponse<void>> => {
  return request.post('/student/add', data)
}

export const updateStudent = (data: Student): Promise<MCPResponse<void>> => {
  return request.put('/student/update', data)
}

export const deleteStudent = (id: number): Promise<MCPResponse<void>> => {
  return request.delete(`/student/delete/${id}`)
}
