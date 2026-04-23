package com.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.student.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    @Select("SELECT s.*, c.name as clazz_name FROM student s LEFT JOIN clazz c ON s.clazz_id = c.id " +
            "WHERE s.name LIKE CONCAT('%', #{name}, '%') AND s.sno LIKE CONCAT('%', #{sno}, '%') " +
            "ORDER BY s.id DESC LIMIT #{offset}, #{size}")
    List<Student> selectStudentList(@Param("offset") Integer offset, @Param("size") Integer size,
                                    @Param("name") String name, @Param("sno") String sno);

    @Select("SELECT COUNT(*) FROM student s WHERE s.name LIKE CONCAT('%', #{name}, '%') AND s.sno LIKE CONCAT('%', #{sno}, '%')")
    Long selectStudentCount(@Param("name") String name, @Param("sno") String sno);

}
