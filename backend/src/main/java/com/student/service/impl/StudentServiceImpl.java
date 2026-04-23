package com.student.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.student.entity.Student;
import com.student.mapper.StudentMapper;
import com.student.service.StudentService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {

    @Override
    public IPage<Student> getStudentPage(Integer pageNum, Integer pageSize, String name, String sno) {
        if (name == null) name = "";
        if (sno == null) sno = "";

        Integer offset = (pageNum - 1) * pageSize;
        List<Student> records = this.baseMapper.selectStudentList(offset, pageSize, name, sno);
        Long total = this.baseMapper.selectStudentCount(name, sno);

        Page<Student> page = new Page<>(pageNum, pageSize);
        page.setRecords(records);
        page.setTotal(total);
        return page;
    }

}
