---
name: "bug-fix"
description: "Diagnose and fix project bugs, resolve runtime issues. Invoke when project has errors or runtime problems."
---

# Bug排查修复Skill

## 功能说明
快速定位项目运行中的问题，修复Bug，确保系统稳定运行。

## 使用场景
- 服务启动失败时
- 功能运行异常时
- 接口调用报错时

## 常见问题排查

### 1. 数据库连接问题
**症状:** 后端启动报错: Communications link failure
**排查:**
```
1. 检查MySQL服务是否启动
2. 检查3306端口是否被占用
3. 验证application.yml用户名密码
4. 确认数据库已创建
```
**修复:**
```bash
# Windows启动MySQL
net start mysql80

# 修改application.yml正确配置
```

### 2. 前端跨域问题
**症状:** 浏览器控制台 CORS error
**排查:**
```
1. 后端是否配置@CrossOrigin
2. 代理配置是否正确
3. 请求地址端口是否正确
```
**修复:**
```java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
            .allowedOriginPatterns("*")
            .allowedMethods("*");
    }
}
```

### 3. 依赖安装问题
**症状:** npm install 失败
**排查:**
```
1. Node版本是否兼容
2. 是否使用国内镜像源
3. node_modules是否需要删除重装
```
**修复:**
```bash
npm config set registry https://registry.npmmirror.com
rm -rf node_modules package-lock.json
npm install
```

### 4. 端口占用问题
**症状:** Address already in use
**修复:**
```bash
# 查找占用进程
netstat -ano | findstr :8080
taskkill /PID 进程ID /F
```

## 最佳实践
- 查看详细错误日志
- 分步定位问题范围
- 修复后完整回归测试
- 记录问题解决方案
