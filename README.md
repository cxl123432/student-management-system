# 学生信息管理系统

<div align="center">

![SpringBoot](https://img.shields.io/badge/SpringBoot-3.2.5-green.svg)
![Vue](https://img.shields.io/badge/Vue-3.4-blue.svg)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange.svg)
![License](https://img.shields.io/badge/license-MIT-blue.svg)

**高职教学专用 前后端分离全栈项目**

</div>

## 项目介绍

本项目为高职计算机课程教学专用全栈项目，提供一套完整可运行的学生信息管理系统，用于课堂教学演示和学生实训实践。代码规范、注释完整，非常适合作为课程设计和毕业设计的参考项目。

## 技术栈

### 前端技术栈
| 技术 | 版本 | 说明 |
|------|------|------|
| Vue | 3.4 | 渐进式JavaScript框架 |
| Vite | 5.2 | 前端构建工具 |
| TypeScript | 5.4 | 类型安全 |
| Element Plus | 2.6 | UI组件库 |
| Pinia | 2.1 | 状态管理 |
| Vue Router | 4.3 | 路由管理 |
| Axios | 1.6 | HTTP请求封装 |
| ECharts | 5.5 | 数据可视化 |

### 后端技术栈
| 技术 | 版本 | 说明 |
|------|------|------|
| SpringBoot | 3.2.5 | Java后端框架 |
| MyBatis-Plus | 3.5.5 | ORM框架 |
| MySQL | 8.0 | 关系型数据库 |
| Maven | 3.8 | 项目构建工具 |

## 项目功能

- ✅ **系统登录**: 账号密码登录、路由守卫、状态缓存、退出登录
- ✅ **首页看板**: 数据统计、快捷操作、系统介绍
- ✅ **学生管理**: 分页查询、多条件搜索、新增/编辑/删除、表单校验
- ✅ **班级管理**: 班级列表、新增/编辑/删除、学生人数统计
- ✅ **成绩管理**: 成绩录入、修改、删除、分数等级展示
- ✅ **全局功能**: 请求拦截、响应拦截、错误提示、加载状态

## 项目目录结构

```
student-management/
├── frontend/                 # 前端项目
│   ├── src/
│   │   ├── api/             # 接口请求封装
│   │   ├── assets/          # 静态资源
│   │   ├── components/      # 公共组件
│   │   ├── router/          # 路由配置
│   │   ├── store/           # Pinia状态管理
│   │   ├── types/           # TypeScript类型定义
│   │   ├── utils/           # 工具函数
│   │   ├── views/           # 页面组件
│   │   │   ├── login/       # 登录页面
│   │   │   ├── layout/      # 布局组件
│   │   │   ├── dashboard/   # 首页看板
│   │   │   ├── student/     # 学生管理
│   │   │   ├── clazz/       # 班级管理
│   │   │   └── score/       # 成绩管理
│   │   ├── App.vue
│   │   └── main.ts
│   ├── index.html
│   ├── package.json
│   ├── tsconfig.json
│   └── vite.config.ts
├── backend/                  # 后端项目
│   ├── src/main/java/com/student/
│   │   ├── controller/       # 控制层（API接口）
│   │   ├── service/          # 业务层（接口+实现）
│   │   ├── mapper/           # 数据访问层
│   │   ├── entity/           # 实体类
│   │   ├── config/           # 配置类（跨域、MyBatisPlus）
│   │   ├── common/           # 通用类（统一响应、异常处理）
│   │   └── StudentManagementApplication.java
│   ├── src/main/resources/
│   │   └── application.yml   # 配置文件
│   └── pom.xml
├── database/                 # 数据库脚本
│   └── init.sql              # 建库、建表、初始化数据
├── .trae/skills/             # Skill技能工程
│   ├── project-init/
│   ├── mysql-init/
│   ├── backend-dev/
│   ├── frontend-dev/
│   ├── mcp-integration/
│   ├── local-deploy/
│   ├── code-quality/
│   ├── git-manage/
│   ├── github-upload/
│   ├── bug-fix/
│   └── docs-generate/
├── spec.md                   # 需求规格说明书
├── tasks.md                  # 开发任务清单
├── checklist.md              # 验收检查清单
├── .gitignore
└── README.md
```

## 本地运行教程

### 一、环境准备

| 软件 | 版本要求 | 下载地址 |
|------|----------|----------|
| JDK | 17+ | https://adoptium.net/ |
| Node.js | 18+ | https://nodejs.org/ |
| MySQL | 8.0+ | https://dev.mysql.com/downloads/ |
| Maven | 3.8+ | https://maven.apache.org/ |

### 二、数据库配置

1. 启动MySQL服务
2. 创建数据库并导入初始化脚本：
```sql
mysql -u root -p
source database/init.sql
```

3. 修改后端配置文件 `backend/src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root      # 修改为你的数据库账号
    password: root      # 修改为你的数据库密码
```

### 三、启动后端服务

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端启动成功后访问：http://localhost:8080

### 四、启动前端服务

```bash
cd frontend
npm install
npm run dev
```

前端启动成功后访问：http://localhost:5173

### 五、登录系统

- 默认账号: `admin`
- 默认密码: `123456`

## MCP协议规范

### 统一响应格式
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

### 状态码说明
| 状态码 | 说明 |
|--------|------|
| 200 | 操作成功 |
| 400 | 请求参数错误 |
| 401 | 未授权 |
| 500 | 服务器内部错误 |

## Skill技能工程

本项目完整实现了Skill技能工程体系，包含：

1. **project-init** - 项目初始化搭建
2. **mysql-init** - MySQL数据库初始化
3. **backend-dev** - 后端SpringBoot开发
4. **frontend-dev** - 前端Vue3页面开发
5. **mcp-integration** - 前后端MCP接口联调
6. **local-deploy** - 本地环境部署运行
7. **code-quality** - 代码规范校验优化
8. **git-manage** - Git版本控制管理
9. **github-upload** - GitHub仓库上传
10. **bug-fix** - Bug排查修复
11. **docs-generate** - 项目文档生成

## 开发规范

### Java代码规范
- 严格遵循阿里巴巴Java开发规范
- 逐行中文注释，适合教学讲解
- 清晰的分层架构（Controller/Service/Mapper/Entity）
- 统一的异常处理和响应封装

### Vue代码规范
- 使用Composition API + setup语法糖
- TypeScript类型定义完整
- 组件逻辑复用抽离
- 样式模块化管理

## 教学亮点

1. **代码注释完整**：所有关键代码都有详细中文注释
2. **分层清晰**：严格遵循MVC架构，职责明确
3. **技术主流**：采用最新最流行的技术栈
4. **功能完整**：涵盖CRUD、分页、搜索、表单验证等常用功能
5. **界面美观**：现代化UI设计，适合演示展示

## 开源协议

MIT License
