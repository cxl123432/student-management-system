---
name: "local-deploy"
description: "Configure local environment and deploy services with one click. Invoke when setting up local development environment."
---

# 本地环境部署运行Skill

## 功能说明
配置本地开发环境，一键启动前后端服务，确保项目在本地完整可运行。

## 使用场景
- 首次本地部署时
- 配置环境变量时
- 启动服务测试时

## 执行步骤

### 1. 前端环境配置
```env
# .env.development
VITE_APP_TITLE = '学生信息管理系统'
VITE_APP_BASE_API = '/api'
VITE_SERVER_URL = 'http://localhost:8080'
```

### 2. 后端环境配置
```yaml
# application.yml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/student_management?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis-plus:
  configuration:
    map-underscore-to-camel-case: true
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
```

### 3. 本地启动命令

**启动后端:**
```bash
cd backend
mvn clean install
mvn spring-boot:run
# 访问: http://localhost:8080
```

**启动前端:**
```bash
cd frontend
npm install
npm run dev
# 访问: http://localhost:5173
```

### 4. 本地数据库导入
```bash
# 方法1: MySQL命令行
mysql -u root -p student_management < database/init.sql

# 方法2: Navicat等可视化工具导入
```

## 最佳实践
- 环境变量分离管理
- 端口冲突检测
- 启动日志输出
- 健康检查接口
