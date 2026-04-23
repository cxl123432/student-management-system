package com.student;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.student.mapper")
public class StudentManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentManagementApplication.class, args);
        System.out.println("========================================");
        System.out.println("  学生信息管理系统 后端启动成功!");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("========================================");
    }

}
