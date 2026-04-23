-- =============================================
-- 学生信息管理系统 数据库初始化脚本
-- 数据库版本: MySQL 8.0+
-- 创建时间: 2026-04-23
-- 说明: 包含建库、建表、初始化测试数据
-- =============================================

-- ---------------------------------------------
-- 1. 创建数据库
-- ---------------------------------------------
CREATE DATABASE IF NOT EXISTS student_management 
DEFAULT CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE student_management;

-- ---------------------------------------------
-- 2. 创建数据表
-- ---------------------------------------------

-- 2.1 管理员表
CREATE TABLE IF NOT EXISTS `admin` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '管理员账号',
    `password` VARCHAR(100) NOT NULL COMMENT '管理员密码',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 2.2 班级表
CREATE TABLE IF NOT EXISTS `clazz` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '班级名称',
    `grade` VARCHAR(50) NOT NULL COMMENT '年级（如：2024级）',
    `major` VARCHAR(100) NOT NULL COMMENT '专业名称',
    `teacher` VARCHAR(50) DEFAULT NULL COMMENT '班主任',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='班级表';

-- 2.3 学生表
CREATE TABLE IF NOT EXISTS `student` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `sno` VARCHAR(50) NOT NULL COMMENT '学号',
    `name` VARCHAR(50) NOT NULL COMMENT '学生姓名',
    `gender` CHAR(2) DEFAULT '男' COMMENT '性别',
    `age` INT DEFAULT NULL COMMENT '年龄',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `address` VARCHAR(255) DEFAULT NULL COMMENT '家庭住址',
    `clazz_id` BIGINT DEFAULT NULL COMMENT '所属班级ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_sno` (`sno`),
    KEY `idx_clazz_id` (`clazz_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- 2.4 课程表
CREATE TABLE IF NOT EXISTS `course` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '课程名称',
    `credit` DECIMAL(3,1) DEFAULT 0 COMMENT '学分',
    `teacher` VARCHAR(50) DEFAULT NULL COMMENT '授课老师',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- 2.5 成绩表
CREATE TABLE IF NOT EXISTS `score` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `student_id` BIGINT NOT NULL COMMENT '学生ID',
    `course_id` BIGINT NOT NULL COMMENT '课程ID',
    `score` DECIMAL(5,2) DEFAULT 0 COMMENT '考试分数',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_student_id` (`student_id`),
    KEY `idx_course_id` (`course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成绩表';

-- ---------------------------------------------
-- 3. 插入初始化测试数据
-- ---------------------------------------------

-- 3.1 插入管理员账号
INSERT INTO `admin` (`username`, `password`) VALUES 
('admin', '123456');

-- 3.2 插入测试班级数据
INSERT INTO `clazz` (`name`, `grade`, `major`, `teacher`) VALUES 
('计算机1班', '2024级', '计算机应用技术', '张老师'),
('计算机2班', '2024级', '计算机应用技术', '李老师'),
('软件1班', '2024级', '软件工程', '王老师'),
('网络1班', '2023级', '计算机网络技术', '赵老师'),
('大数据1班', '2023级', '大数据技术', '刘老师');

-- 3.3 插入测试学生数据
INSERT INTO `student` (`sno`, `name`, `gender`, `age`, `phone`, `email`, `address`, `clazz_id`) VALUES 
('2024001001', '张三', '男', 18, '13800138001', 'zhangsan@example.com', '北京市朝阳区', 1),
('2024001002', '李四', '女', 17, '13800138002', 'lisi@example.com', '上海市浦东新区', 1),
('2024001003', '王五', '男', 18, '13800138003', 'wangwu@example.com', '广州市天河区', 1),
('2024001004', '赵六', '女', 19, '13800138004', 'zhaoliu@example.com', '深圳市南山区', 1),
('2024001005', '孙七', '男', 18, '13800138005', 'sunqi@example.com', '杭州市西湖区', 2),
('2024001006', '周八', '女', 17, '13800138006', 'zhouba@example.com', '南京市鼓楼区', 2),
('2024001007', '吴九', '男', 18, '13800138007', 'wujiu@example.com', '成都市武侯区', 2),
('2024001008', '郑十', '女', 19, '13800138008', 'zhengshi@example.com', '武汉市洪山区', 3),
('2024001009', '陈一一', '男', 17, '13800138009', 'chenyi@example.com', '西安市雁塔区', 3),
('2024001010', '林二二', '女', 18, '13800138010', 'liner@example.com', '重庆市渝北区', 4),
('2024001011', '黄三三', '男', 19, '13800138011', 'huangsan@example.com', '苏州市工业园区', 4),
('2024001012', '杨四四', '女', 18, '13800138012', 'yangsi@example.com', '青岛市市南区', 5),
('2024001013', '朱五五', '男', 17, '13800138013', 'zhuwu@example.com', '大连市甘井子区', 5),
('2024001014', '秦六六', '女', 18, '13800138014', 'qinliu@example.com', '长沙市岳麓区', 5),
('2024001015', '尤七七', '男', 19, '13800138015', 'youqi@example.com', '厦门市思明区', 5);

-- 3.4 插入测试课程数据
INSERT INTO `course` (`name`, `credit`, `teacher`) VALUES 
('Java程序设计', 4.0, '张老师'),
('Python基础', 3.5, '李老师'),
('数据库原理', 3.0, '王老师'),
('计算机网络', 3.5, '赵老师'),
('Web前端开发', 4.0, '刘老师'),
('数据结构', 3.0, '陈老师'),
('操作系统', 3.5, '周老师'),
('软件工程', 3.0, '吴老师');

-- 3.5 插入测试成绩数据
INSERT INTO `score` (`student_id`, `course_id`, `score`) VALUES 
(1, 1, 85.5), (1, 2, 92.0), (1, 3, 78.0), (1, 4, 88.5),
(2, 1, 95.0), (2, 2, 88.5), (2, 3, 92.5), (2, 4, 90.0),
(3, 1, 72.5), (3, 2, 80.0), (3, 3, 68.5), (3, 4, 75.0),
(4, 1, 88.0), (4, 2, 91.5), (4, 3, 85.0), (4, 4, 89.5),
(5, 1, 78.5), (5, 2, 85.0), (5, 3, 77.0), (5, 4, 82.0),
(6, 1, 92.5), (6, 2, 89.0), (6, 3, 94.0), (6, 4, 91.5),
(7, 1, 68.0), (7, 2, 75.5), (7, 3, 70.0), (7, 4, 72.5),
(8, 1, 85.0), (8, 2, 82.5), (8, 3, 88.0), (8, 4, 86.5),
(9, 1, 90.5), (9, 2, 93.0), (9, 3, 87.5), (9, 4, 91.0),
(10, 1, 76.0), (10, 2, 79.5), (10, 3, 74.0), (10, 4, 77.5),
(11, 1, 82.5), (11, 2, 86.0), (11, 3, 80.5), (11, 4, 84.0),
(12, 1, 94.0), (12, 2, 90.5), (12, 3, 93.5), (12, 4, 95.5),
(13, 1, 70.5), (13, 2, 74.0), (13, 3, 68.0), (13, 4, 71.5),
(14, 1, 87.0), (14, 2, 84.5), (14, 3, 89.5), (14, 4, 85.5),
(15, 1, 80.0), (15, 2, 83.5), (15, 3, 76.5), (15, 4, 81.0);

-- ---------------------------------------------
-- 数据库初始化完成
-- ---------------------------------------------
SELECT '数据库 student_management 初始化完成！' AS message;
SELECT '默认管理员账号: admin / 123456' AS login_info;
