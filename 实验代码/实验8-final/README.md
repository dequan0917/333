# 实验8 final：交付版

## 本工程做什么

交付版本体：与搭档的 score-management 工程结构一致（com.score 包，14 个 Java 文件），
额外带验收清单与复现步骤，用于课程最终验收。

## 交付物清单

| 项目 | 状态 |
|---|---|
| 8 份实验报告 | 已完成，放在仓库 实验报告/ 目录 |
| 8 套实验工程 | 已完成，本目录下 8 个子目录 |
| 数据库脚本可重复执行 | 是，CREATE DATABASE IF NOT EXISTS + ON DUPLICATE KEY UPDATE |
| 未使用 jakarta.* 包名 | 是，全量 javax.servlet |
| 可复现构建 | mvn clean package，实测 BUILD SUCCESS |

## 复现六步

1. 启动 MySQL（服务名 MySQL_WJKJ），确认 3306 可连；
2. 执行 sql/score_management.sql，得到 4 个账号、9 条成绩；
3. 确认 JAVA_HOME 指向 JDK 1.8，Tomcat 9.0.85 的 Connector 为 18080；
4. mvn clean package，得到 target/score-management.war；
5. 复制到 webapps 并启动，日志出现 Server startup；
6. 访问 /score-management/，教师 teacher/123456 登录，看到指标卡 9/6/3/3。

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
