---
name: "project-init"
description: "Initialize project directory structure and configuration files. Invoke when starting a new full-stack project or setting up project scaffolding."
---

# 项目初始化搭建Skill

## 功能说明
本技能用于快速搭建前后端分离项目的基础目录结构和配置文件，为后续开发奠定标准化的工程基础。

## 使用场景
- 新项目启动时
- 需要标准化项目目录结构时
- 搭建前后端分离项目骨架时

## 执行步骤

### 1. 创建前端项目结构
```bash
# 创建Vite + Vue3 + TypeScript项目
npm create vite@latest frontend -- --template vue-ts
cd frontend
npm install
```

### 2. 创建后端项目结构
```
student-management-backend/
├── src/
│   ├── main/
│   │   ├── java/com/student/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── mapper/
│   │   │   ├── entity/
│   │   │   ├── config/
│   │   │   ├── common/
│   │   │   └── StudentApplication.java
│   │   └── resources/
│   │       └── application.yml
└── pom.xml
```

### 3. 基础配置文件
- 前端: package.json, tsconfig.json, vite.config.ts
- 后端: pom.xml, application.yml
- 通用: .gitignore, README.md

## 最佳实践
- 严格遵循前后端分离架构
- 目录结构标准化命名
- 配置文件模板化管理
