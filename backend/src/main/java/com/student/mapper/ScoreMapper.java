package com.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.student.entity.Score;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface ScoreMapper extends BaseMapper<Score> {

    @Select("SELECT sc.*, s.name as student_name, c.name as course_name FROM score sc " +
            "LEFT JOIN student s ON sc.student_id = s.id " +
            "LEFT JOIN course c ON sc.course_id = c.id " +
            "ORDER BY sc.id DESC LIMIT #{offset}, #{size}")
    List<Score> selectScoreList(@Param("offset") Integer offset, @Param("size") Integer size);

}
