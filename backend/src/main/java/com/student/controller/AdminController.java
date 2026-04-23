package com.student.controller;

import com.student.common.Result;
import com.student.entity.Admin;
import com.student.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public Result<Admin> login(@RequestBody Admin admin) {
        Admin loginAdmin = adminService.login(admin.getUsername(), admin.getPassword());
        return Result.success(loginAdmin);
    }

    @GetMapping("/{id}")
    public Result<Admin> getById(@PathVariable Long id) {
        Admin admin = adminService.getById(id);
        admin.setPassword(null);
        return Result.success(admin);
    }

}
