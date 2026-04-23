---
name: "mcp-integration"
description: "Integrate frontend and backend via MCP protocol, unify API communication. Invoke when connecting frontend and backend."
---

# 前后端MCP接口联调Skill

## 功能说明
基于MCP协议标准化前后端接口通信，统一请求响应格式，实现模块解耦调用。

## 使用场景
- 前后端接口联调时
- 统一通信协议时
- 模块间服务调用时

## MCP协议规范

### 1. 统一响应格式
```typescript
interface MCPResponse<T = any> {
  code: number      // 状态码: 200成功, 400参数错误, 401未授权, 500服务错误
  message: string   // 提示信息
  data: T          // 返回数据
}
```

### 2. 请求封装
```typescript
// axios请求拦截器
service.interceptors.request.use(config => {
  // 添加token
  config.headers.Authorization = `Bearer ${token}`
  return config
})

// 响应拦截器
service.interceptors.response.use(
  response => {
    const { code, message, data } = response.data
    if (code === 200) return data
    ElMessage.error(message)
    return Promise.reject(new Error(message))
  }
)
```

### 3. 接口定义规范
```typescript
// api/student.ts
export function getStudentList(params: PageParams) {
  return request.get<MCPResponse<PageResult<Student>>>('/api/student/list', { params })
}

export function addStudent(data: StudentForm) {
  return request.post<MCPResponse<void>>('/api/student/add', data)
}
```

## 最佳实践
- 接口类型定义与后端对齐
- 错误统一处理机制
- 加载状态全局管理
- 接口版本控制
