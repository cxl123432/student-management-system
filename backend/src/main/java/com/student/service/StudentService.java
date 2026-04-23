package com.student.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.student.entity.Student;

public interface StudentService extends IService<Student> {

    IPage<Student> getStudentPage(Integer pageNum, Integer pageSize, String name, String sno);

}
