package com.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.student.entity.Admin;

public interface AdminService extends IService<Admin> {

    Admin login(String username, String password);

}
