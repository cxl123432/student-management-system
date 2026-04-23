---
name: "git-manage"
description: "Initialize Git repository, manage commits and versions. Invoke when managing source code version control."
---

# Git版本控制Skill

## 功能说明
初始化本地Git仓库，规范提交记录，管理代码版本。

## 使用场景
- 项目首次提交时
- 代码版本管理时
- 规范提交记录时

## 执行步骤

### 1. 初始化本地仓库
```bash
# 进入项目根目录
cd StudentManagemet

# 初始化Git仓库
git init
```

### 2. 配置.gitignore文件
```
# Java
target/
*.class
*.jar

# Node
node_modules/
dist/

# IDE
.idea/
.vscode/
*.iml

# Environment
.env.local
*.log
```

### 3. 规范提交记录
```bash
# 提交格式: type(scope): message
# type: feat, fix, docs, style, refactor, test, chore

git add .
git commit -m "feat: 初始化项目结构"
git commit -m "feat: 完成学生管理后端接口"
git commit -m "feat: 完成登录页面开发"
git commit -m "fix: 修复分页查询bug"
git commit -m "docs: 完善项目文档"
```

### 4. 分批提交策略
1. 项目基础配置提交
2. 后端核心功能提交
3. 前端核心页面提交
4. 联调优化提交
5. 文档和配置提交

## 最佳实践
- commit message清晰规范
- 按功能模块分批提交
- 保留完整提交历史
- 敏感信息不提交
