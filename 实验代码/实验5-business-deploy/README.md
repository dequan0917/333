# 实验5 business-deploy：核心业务闭环与首次独立部署

## 本工程做什么

教师端的完整闭环：登录 → 成绩列表与三科统计 → 新增 / 修改 / 删除 → 学生端只看本人记录。
同时把 WAR 部署到脱离 IDE 的独立 Tomcat（端口 18080），并留下可复现的部署文档。

## 五条业务规则

| 编号 | 规则 | 实现位置 |
|---|---|---|
| R1 | 分数必须在 0—100 之间 | ScoreService.checkScoreRange |
| R2 | 科目不能为空、长度不超过 100 | ScoreService.checkSubject |
| R3 | 及格线 60 分，按科目统计平均分与及格率 | ScoreService.buildSubjectStats |
| R4 | 同一学生、同一科目、同一考试日期不得重复录入 | 数据库唯一键 uk_score_student_subject_date |
| R5 | 越权访问按角色拒绝 | AuthFilter |

## 实测数字

库中 9 条记录：Java程序设计 3 人、均分 81.33、及格率 100.00%（最高 92、最低 64）；
数据库原理 3 人、79.50、66.67%（95/58）；高等数学 3 人、58.33、33.33%（78/42）。
WAR 4,331,308 字节，独立 Tomcat 部署耗时 1,831 ms，容器启动 4,954 ms。

## 部署说明

工程里带了 Dockerfile 与 docker-compose.yml，但本机没有安装 Docker，容器路径未验证，
本次只验证了“WAR 放进标准 Tomcat”这一条路径。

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
