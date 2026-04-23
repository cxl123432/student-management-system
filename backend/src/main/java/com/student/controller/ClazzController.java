package com.student.controller;

import com.student.common.Result;
import com.student.entity.Clazz;
import com.student.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clazz")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    @GetMapping("/all")
    public Result<List<Clazz>> getAll() {
        return Result.success(clazzService.getAllClazzWithCount());
    }

    @GetMapping("/list")
    public Result<List<Clazz>> list() {
        return Result.success(clazzService.list());
    }

    @GetMapping("/{id}")
    public Result<Clazz> getById(@PathVariable Long id) {
        return Result.success(clazzService.getById(id));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Clazz clazz) {
        clazzService.save(clazz);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Clazz clazz) {
        clazzService.updateById(clazz);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        clazzService.removeById(id);
        return Result.success();
    }

}
