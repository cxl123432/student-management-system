import request from '@/utils/request'
import type { Admin, MCPResponse } from '@/types'

interface LoginData {
  username: string
  password: string
}

interface LoginResult {
  id: number
  username: string
}

export const loginApi = (data: LoginData): Promise<MCPResponse<LoginResult>> => {
  return request.post('/admin/login', data)
}

export const getAdminById = (id: number): Promise<MCPResponse<Admin>> => {
  return request.get(`/admin/${id}`)
}
