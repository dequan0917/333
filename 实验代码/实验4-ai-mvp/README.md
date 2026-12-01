# 实验4 ai-mvp：AI 辅助下的最小可用闭环

## 本工程做什么

把 AI 给出的初稿收敛成一个能跑的最小闭环：登录 → 看列表 → 新增一条成绩 → 列表刷新。
重点不在功能多少，而在“AI 写的代码哪些能直接用、哪些必须改”。

## 本工程相对实验3 的变化

- 新增成绩的写操作改为 PreparedStatement 参数绑定，科目不再拼进 SQL；
- 校验从 Servlet 里抽到 ScoreService，Servlet 只负责取参数和转发；
- 保留一个已知不足：DAO 每次调用新建连接、用完即关，没有连接池（教学演示够用，并发下会频繁握手）。

## 三条被核查纠正的 AI 偏差

1. AI 初稿写 JDK 1.8.0_202、MySQL 8.0.36，实机是 1.8.0_261、8.0.45；
2. AI 假定工程里一定有一个 score_db 库，实际是 score_management；
3. AI 用了 2024001—2024005 五条演示数据，库里实际是 20230001—20230003 三个学生共 9 条。

## 相关文档

- docs/MVP范围.md：本次做什么、不做什么
- docs/AI审查记录.md：逐条审查结论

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
