package com.student.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.student.common.Result;
import com.student.entity.Student;
import com.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public Result<IPage<Student>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String sno
    ) {
        IPage<Student> page = studentService.getStudentPage(pageNum, pageSize, name, sno);
        return Result.success(page);
    }

    @GetMapping("/{id}")
    public Result<Student> getById(@PathVariable Long id) {
        return Result.success(studentService.getById(id));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Student student) {
        studentService.save(student);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Student student) {
        studentService.updateById(student);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        studentService.removeById(id);
        return Result.success();
    }

}
