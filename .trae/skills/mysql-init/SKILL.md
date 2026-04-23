---
name: "mysql-init"
description: "Create MySQL database, tables, and initialize test data. Invoke when setting up database for student management system."
---

# MySQL数据库初始化Skill

## 功能说明
自动创建数据库、数据表结构、字段注释，并插入标准化测试数据，确保数据库可直接投入使用。

## 使用场景
- 项目首次部署时
- 数据库环境重建时
- 需要初始化测试数据时

## 执行步骤

### 1. 创建数据库
```sql
CREATE DATABASE IF NOT EXISTS student_management 
DEFAULT CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE student_management;
```

### 2. 创建核心数据表
- 管理员表: admin (id, username, password, create_time)
- 学生表: student (id, sno, name, gender, age, phone, clazz_id, create_time)
- 班级表: clazz (id, name, grade, major, create_time)
- 课程表: course (id, name, credit, teacher, create_time)
- 成绩表: score (id, student_id, course_id, score, create_time)

### 3. 插入初始化数据
```sql
-- 默认管理员账号
INSERT INTO admin (username, password) VALUES ('admin', '123456');

-- 插入测试班级、学生、成绩数据
```

## 最佳实践
- 所有字段添加中文注释
- 主键统一使用BIGINT自增
- 时间戳字段默认值设置
- 外键关联建立索引
