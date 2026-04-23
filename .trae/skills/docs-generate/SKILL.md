---
name: "docs-generate"
description: "Generate complete project documentation, deployment guide, API docs. Invoke when finalizing project deliverables."
---

# 项目文档生成Skill

## 功能说明
生成全套项目文档，包括部署教程、接口文档、开发说明。

## 使用场景
- 项目交付时
- 需要文档说明时
- 教学演示准备时

## 文档清单

### 1. 本地一键启动教程
```markdown
## 本地运行完整教程

### 一、环境准备
1. JDK 17+
2. Node.js 18+
3. MySQL 8.0+
4. Maven 3.8+

### 二、数据库配置
1. 创建数据库: student_management
2. 执行 database/init.sql 脚本
3. 修改 backend/src/main/resources/application.yml

### 三、启动后端
cd backend
mvn spring-boot:run
# 后端地址: http://localhost:8080

### 四、启动前端
cd frontend
npm install
npm run dev
# 前端地址: http://localhost:5173

### 五、登录系统
账号: admin
密码: 123456
```

### 2. 接口文档
```markdown
## API接口文档

### 登录接口
POST /api/admin/login
请求: {username: string, password: string}
响应: {token: string, admin: Admin}

### 学生接口
GET /api/student/list - 分页查询
POST /api/student/add - 新增
PUT /api/student/update - 修改
DELETE /api/student/delete/{id} - 删除
```

### 3. 项目目录树文档
```
student-management/
├── frontend/                 # 前端项目
│   ├── src/
│   │   ├── api/             # 接口
│   │   ├── components/      # 组件
│   │   ├── views/           # 页面
│   │   ├── router/          # 路由
│   │   └── store/           # 状态
├── backend/                  # 后端项目
│   ├── src/main/java/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── mapper/
│   │   └── entity/
├── database/                 # 数据库脚本
├── docs/                     # 项目文档
└── .trae/skills/             # Skill技能
```

## 最佳实践
- 文档图文并茂
- 步骤详细可操作
- 适合学生阅读
- 教学重点标注
