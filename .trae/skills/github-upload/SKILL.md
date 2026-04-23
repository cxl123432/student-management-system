---
name: "github-upload"
description: "Create GitHub repository and upload complete project. Invoke when publishing project to GitHub."
---

# GitHub仓库上传Skill

## 功能说明
创建GitHub远程仓库，关联本地仓库，完整上传项目所有源码和文档。

## 使用场景
- 项目开源发布时
- 代码远程备份时
- 项目交付展示时

## 执行步骤

### 1. 创建README.md项目文档
```markdown
# 学生信息管理系统

## 项目介绍
高职教学专用前后端分离全栈项目

## 技术栈
- 前端: Vue3 + Vite5 + TypeScript + Element Plus
- 后端: SpringBoot 3.x + MyBatis-Plus
- 数据库: MySQL 8.0

## 本地运行
1. 导入database/init.sql到MySQL
2. 修改后端application.yml数据库配置
3. 后端启动: mvn spring-boot:run
4. 前端启动: npm install && npm run dev
```

### 2. GitHub仓库创建
```bash
# 1. 在GitHub创建新仓库: student-management-system

# 2. 关联远程仓库
git remote add origin https://github.com/yourname/student-management-system.git

# 3. 切换到main分支
git branch -M main

# 4. 推送全部代码
git push -u origin main
```

### 3. 必须上传的文件
- 所有前端源代码
- 所有后端源代码
- 数据库SQL脚本
- .trae/skills 技能文件
- 所有配置文件
- README.md项目文档
- spec.md / tasks.md / checklist.md

### 4. 仓库开源配置
- 设置仓库为Public
- 添加项目描述
- 设置项目主题
- 添加开源协议

## 最佳实践
- 仓库名称清晰有意义
- README文档完整详细
- 项目截图展示效果
- 开源协议规范
