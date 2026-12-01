# 实验7 deploy-hardening：部署加固与健康检查

## 本工程做什么

在实验5 已经能跑的基础上做三件事：换端口、加健康检查、写冒烟脚本，让部署结果可自证。

## 三项加固

1. **端口**：8080 被本机其他服务占用，Tomcat 的 Connector 改为 18080，并在文档里写明“不改既有服务，只改本项目”；
2. **/health 探针**：StatusServlet 同时映射 /hello 与 /health，返回服务器时间、Servlet 初始化时间、
   上下文路径、Java 版本、Tomcat 版本以及数据库连接状态（UP / DOWN），排错时先看这一页；
3. **冒烟脚本**：scripts/smoke.ps1 四项断言——health-200、db-up、anonymous-302、student-403，
   任一失败即非零退出，可用于每次部署后的快速回归。

## 实测

/health 返回 200 且“数据库连接正常”；未登录访问教师页 302 到 login.jsp?expired=1；
学生 20230001 访问教师页 403；四项断言全部 PASS。

## 备份

部署前用 mysqldump 导出 score_management，得到 5,560 字节的 score_management_backup.sql，
回滚时直接 source 该文件即可。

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
