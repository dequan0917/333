# 实验2 jdbc-crud：数据库设计与数据访问层

## 本工程做什么

只做数据层，没有登录、没有 JSP 视图：用 DBUtil 读 classpath 下的 db.properties，
DAO 用 PreparedStatement 访问 score_management 库，`/scores` 把成绩明细和按科目统计直接打印成 HTML。

导入脚本后访问 http://localhost:18080/score-management/scores 即可看到 9 条成绩与三科统计。

## 两张表的设计

| 表 | 关键列 | 约束 |
|---|---|---|
| user | id、username、password、real_name、role | username 唯一；role 只允许 TEACHER / STUDENT |
| score | id、student_id、subject、score、exam_date | 外键指向 user(id) 且 ON DELETE CASCADE；唯一键 (student_id, subject, exam_date)；score 为 DECIMAL(5,2) 且 CHECK 0—100 |

三个取舍：教师和学生共用一张 user 表、用 role 区分；分数用 DECIMAL(5,2) 而不是 FLOAT，避免比较误差；
唯一键放在数据库层，重复录入由数据库兜底，而不是只靠页面判断。

## 代码分层

- `util/DBUtil`：唯一接触 DriverManager 的类，负责读配置、加载驱动、提供连接、统一关闭；
- `dao/UserDao`、`dao/ScoreDao`：只写 SQL，不写业务判断；
- `service/ScoreService`：业务规则与统计（本实验用来算按科目的平均分和及格率）；
- `servlet/ScoreListServlet`：只做参数搬运和输出，不含 SQL。

## 环境基线（与实验报告一致）

| 组件 | 版本 | 说明 |
|---|---|---|
| JDK | 1.8.0_261 | `javax.servlet.*` 体系，不用 jakarta |
| Maven | 3.8.6 | 打包出 score-management.war |
| Tomcat | 9.0.85 | 端口 18080（本机 8080 被其他服务占用） |
| MySQL | 8.0.45 | 库名 score_management，账号 root/123456 |

数据库脚本见 sql/score_management.sql，可重复执行：脚本自带 `CREATE DATABASE IF NOT EXISTS`，
数据用 `INSERT ... ON DUPLICATE KEY UPDATE`，重复导入不会产生重复记录。

导入后应有 4 个账号、9 条成绩：

| 账号 | 姓名 | 角色 |
|---|---|---|
| teacher | 张老师 | TEACHER |
| 20230001 | 李小明 | STUDENT |
| 20230002 | 王小华 | STUDENT |
| 20230003 | 赵小雨 | STUDENT |

## 部署方式

1. `mvn clean package`，产物是 target/score-management.war；
2. 复制到 Tomcat 的 webapps 目录，启动容器；
3. 访问 http://localhost:18080/score-management/ ，教师账号 teacher/123456。
