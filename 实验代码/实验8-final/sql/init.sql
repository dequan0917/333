-- 实验三/五/七/八：用户表 + 带修改留痕的成绩表
CREATE DATABASE IF NOT EXISTS score_db DEFAULT CHARSET utf8mb4;
USE score_db;

DROP TABLE IF EXISTS score;
DROP TABLE IF EXISTS sys_user;

CREATE TABLE sys_user (
    id        BIGINT PRIMARY KEY AUTO_INCREMENT,
    username  VARCHAR(30)  NOT NULL UNIQUE,
    password  VARCHAR(64)  NOT NULL,
    real_name VARCHAR(30)  NOT NULL,
    role      VARCHAR(20)  NOT NULL DEFAULT 'teacher',
    create_time DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE score (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_no  VARCHAR(20)  NOT NULL,
    course      VARCHAR(50)  NOT NULL,
    score       DECIMAL(5,1) NOT NULL,
    modify_by   VARCHAR(30)  NOT NULL DEFAULT 'system',
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
                                ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 课程作业简化：密码明文存储，生产环境必须改为加盐哈希
INSERT INTO sys_user(username, password, real_name, role) VALUES
('teacher', '123456', '张老师', 'teacher'),
('admin',   '123456', '管理员', 'admin');

INSERT INTO score(student_no, course, score, modify_by) VALUES
('2024001', 'Java程序设计', 85.5, '张老师'),
('2024002', 'Java程序设计', 72.0, '张老师'),
('2024003', 'Java程序设计', 91.0, '张老师'),
('2024004', 'Java程序设计', 58.0, '张老师'),
('2024005', 'Java程序设计', 88.0, '张老师');
