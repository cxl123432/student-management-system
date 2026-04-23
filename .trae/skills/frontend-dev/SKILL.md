---
name: "frontend-dev"
description: "Develop Vue3 pages and components with Element Plus. Invoke when building frontend UI pages."
---

# 前端Vue3页面开发Skill

## 功能说明
标准化开发Vue3页面组件，实现响应式后台管理界面。

## 使用场景
- 前端页面开发时
- 创建公共组件时
- 状态管理实现时

## 执行步骤

### 1. 核心基础配置
- Element Plus自动导入配置
- Pinia状态管理Store创建
- Vue Router路由配置
- Axios请求响应拦截器

### 2. 布局组件开发
```vue
<!-- Layout整体布局 -->
<template>
  <el-container class="layout">
    <el-aside>侧边栏导航</el-aside>
    <el-container>
      <el-header>顶部导航</el-header>
      <el-main><router-view /></el-main>
    </el-container>
  </el-container>
</template>
```

### 3. 页面组件开发模板
```vue
<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { getStudentList } from '@/api/student'

const tableData = ref([])
const loading = ref(false)

const fetchData = async () => {
  loading.value = true
  const res = await getStudentList()
  tableData.value = res.data
  loading.value = false
}

onMounted(() => fetchData())
</script>

<template>
  <div class="page-container">
    <el-table :data="tableData" v-loading="loading">
      <!-- 表格列定义 -->
    </el-table>
    <el-pagination />
  </div>
</template>
```

### 4. 表单弹窗组件
- 新增/编辑复用弹窗
- 表单校验规则
- 删除确认弹窗

## 最佳实践
- Composition API + setup语法糖
- TypeScript类型定义完整
- 组件逻辑复用抽离
- 样式模块化管理
