package com.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.student.entity.Clazz;
import com.student.mapper.ClazzMapper;
import com.student.service.ClazzService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClazzServiceImpl extends ServiceImpl<ClazzMapper, Clazz> implements ClazzService {

    @Override
    public List<Clazz> getAllClazzWithCount() {
        return this.baseMapper.selectClazzWithStudentCount();
    }

}
