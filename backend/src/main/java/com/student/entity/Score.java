package com.student.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("score")
public class Score {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long studentId;

    @TableField(exist = false)
    private String studentName;

    private Long courseId;

    @TableField(exist = false)
    private String courseName;

    private BigDecimal score;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}
