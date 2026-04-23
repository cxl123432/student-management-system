package com.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.student.entity.Admin;
import com.student.mapper.AdminMapper;
import com.student.service.AdminService;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    @Override
    public Admin login(String username, String password) {
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admin::getUsername, username).eq(Admin::getPassword, password);
        Admin admin = this.getOne(wrapper);
        if (admin == null) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        admin.setPassword(null);
        return admin;
    }

}
