export interface MCPResponse<T = any> {
  code: number
  message: string
  data: T
}

export interface PageResult<T> {
  records: T[]
  total: number
  size: number
  current: number
  pages: number
}

export interface Admin {
  id: number
  username: string
  avatar?: string
}

export interface Student {
  id?: number
  sno: string
  name: string
  gender: string
  age?: number
  phone?: string
  email?: string
  address?: string
  clazzId?: number
  clazzName?: string
  createTime?: string
}

export interface Clazz {
  id?: number
  name: string
  grade: string
  major: string
  teacher?: string
  studentCount?: number
}

export interface Score {
  id?: number
  studentId: number
  studentName?: string
  courseId: number
  courseName?: string
  score: number
}
