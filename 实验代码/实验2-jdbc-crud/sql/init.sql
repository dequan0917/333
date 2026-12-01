-- 实验二/四：成绩表（无登录、无修改留痕）
CREATE DATABASE IF NOT EXISTS score_db DEFAULT CHARSET utf8mb4;
USE score_db;

DROP TABLE IF EXISTS score;
CREATE TABLE score (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_no  VARCHAR(20)  NOT NULL,
    course      VARCHAR(50)  NOT NULL,
    score       DECIMAL(5,1) NOT NULL,
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO score(student_no, course, score) VALUES
('2024001', 'Java程序设计', 85.5),
('2024002', 'Java程序设计', 72.0),
('2024003', 'Java程序设计', 91.0);
