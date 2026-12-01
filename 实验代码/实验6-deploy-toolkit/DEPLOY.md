# 部署文档：score-management on Tomcat 9 + MySQL 8

本文按“陌生人照着能跑”的标准写，六节缺一不可。

## 1 环境前提

- JDK 8（本机 1.8.0_261），JAVA_HOME 指向它；
- Maven 3.8.6，用于 building war；
- Tomcat 9.0.85（不要用 10+，10 开始是 jakarta.*，本项目是 javax.servlet）；
- MySQL 8.0.45，服务名 MySQL_WJKJ，端口 3306；
- 端口约定：Tomcat 用 18080，原因见第 6 节。

## 2 建库

执行 sql/score_management.sql。脚本自带 CREATE DATABASE IF NOT EXISTS score_management，
字符集 utf8mb4；演示数据用 INSERT ... ON DUPLICATE KEY UPDATE，重复执行不会重复插入。
执行后应有 4 个账号（teacher、20230001、20230002、20230003）和 9 条成绩。

## 3 构建

mvn clean package，产物 target/score-management.war，实测 4,331,308 字节。
finalName 决定访问路径：score-management.war 对应上下文 /score-management。

## 4 部署

把 war 复制到 Tomcat 的 webapps 目录后启动容器，日志出现“的部署已在 [1832]ms 内完成”
和“服务器启动”即为成功。修改 db.properties 后必须重新打包，配置文件是被打进 WEB-INF/classes 的。

## 5 验证

访问 http://localhost:18080/score-management/ 应看到登录页；
/health 应显示数据库 UP；未登录访问 /teacher/score 应 302 到 login.jsp?expired=1；
学生账号访问教师页应 403。也可以直接跑 scripts/smoke.ps1。

## 6 故障分支

- 端口占用：BindException: Address already in use，用 netstat 找到占用进程，或把 Connector 改成 18080；
- 库不存在：Unknown database 'score_management'，说明脚本没执行或执行到了别的实例；
- 账号错误：Access denied for user，检查 db.properties 与本机账号是否一致；
- 中文乱码：确认连接串带 characterEncoding=UTF-8，且请求侧设置 setCharacterEncoding；
- WAR 未解压：看 catalina 日志是否报部署失败，常见原因是 JDK 版本与编译目标不一致。
