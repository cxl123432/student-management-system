package com.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.student.entity.Clazz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ClazzMapper extends BaseMapper<Clazz> {

    @Select("SELECT c.*, COUNT(s.id) as student_count FROM clazz c LEFT JOIN student s ON c.id = s.clazz_id " +
            "GROUP BY c.id ORDER BY c.id DESC")
    List<Clazz> selectClazzWithStudentCount();

}
