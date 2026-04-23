---
name: "backend-dev"
description: "Develop SpringBoot backend, create RESTful APIs and service layers. Invoke when building Java backend services."
---

# 后端SpringBoot开发Skill

## 功能说明
标准化开发SpringBoot后端应用，创建完整的Controller/Service/Mapper/Entity分层架构。

## 使用场景
- 后端接口开发时
- 需要标准化代码分层时
- 统一接口返回格式时

## 执行步骤

### 1. 核心基础类开发
- 统一响应结果封装: Result.java
- 全局异常处理: GlobalExceptionHandler.java
- 分页请求封装: PageQuery.java
- 业务状态码枚举: ResultCode.java

### 2. 实体类开发
```java
@Data
@TableName("student")
public class Student {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String sno;
    private String name;
    // ... 其他字段
}
```

### 3. Mapper层开发
- 继承BaseMapper<T>
- 自定义查询方法XML

### 4. Service层开发
- 接口+实现类模式
- 业务逻辑封装

### 5. Controller层开发
```java
@RestController
@RequestMapping("/api/student")
public class StudentController {
    @GetMapping("/list")
    public Result<Page<Student>> list() {
        // 分页查询逻辑
    }
}
```

### 6. 配置类开发
- MyBatisPlus配置
- 跨域CORS配置
- 静态资源配置

## 最佳实践
- RESTful API设计规范
- 统一异常拦截处理
- 请求参数校验
- 接口日志记录
