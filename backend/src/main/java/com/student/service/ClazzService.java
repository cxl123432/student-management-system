package com.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.student.entity.Clazz;
import java.util.List;

public interface ClazzService extends IService<Clazz> {

    List<Clazz> getAllClazzWithCount();

}
