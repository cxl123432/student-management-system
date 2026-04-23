---
name: "code-quality"
description: "Check code standards, optimize structure, and complete comments. Invoke when reviewing and optimizing code quality."
---

# 代码规范校验优化Skill

## 功能说明
检查代码规范，完善注释，优化代码分层结构，确保代码符合教学标准。

## 使用场景
- 代码开发完成后
- 需要优化代码结构时
- 完善注释文档时

## 校验标准

### 1. Java代码规范（遵循阿里规范）
- 类名使用大驼峰命名
- 方法名使用小驼峰命名
- 常量全大写下划线分隔
- 每行代码不超过80字符
- 方法不超过50行

### 2. 注释规范
```java
/**
 * 学生管理Controller
 * 
 * @author 系统自动生成
 * @since 2026-01-01
 */
@RestController
@RequestMapping("/api/student")
public class StudentController {
    
    /**
     * 分页查询学生列表
     * 
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param name 学生姓名（模糊搜索）
     * @return 学生分页数据
     */
    @GetMapping("/list")
    public Result<Page<Student>> list(
        @RequestParam(defaultValue = "1") Integer pageNum,
        @RequestParam(defaultValue = "10") Integer pageSize,
        String name
    ) {
        // 业务逻辑
    }
}
```

### 3. Vue代码规范
- 组件名使用大驼峰
- props定义完整类型
- 组合式API使用setup语法糖
- TypeScript类型定义完整

### 4. 代码优化
- 删除控制台输出
- 移除无用导入
- 抽取公共方法
- 简化复杂逻辑

## 最佳实践
- 逐行中文注释
- 变量命名语义化
- 代码分层清晰
- 无重复冗余代码
