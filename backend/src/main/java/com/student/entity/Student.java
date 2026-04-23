package com.student.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student")
public class Student {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String sno;

    private String name;

    private String gender;

    private Integer age;

    private String phone;

    private String email;

    private String address;

    private Long clazzId;

    @TableField(exist = false)
    private String clazzName;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}
