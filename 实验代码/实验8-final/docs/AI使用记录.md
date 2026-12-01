# AI 使用记录（实验四—实验八）

记录格式统一为四段：prompt 摘要 → AI 输出 → 人工修改 → 运行验证。

## 1. 版本冲突：jakarta 与 javax

| 项 | 内容 |
|---|---|
| prompt | “用 JavaEE 写一个登录 Servlet，能在 Tomcat 上直接跑” |
| AI 输出 | `import jakarta.servlet.*`、`jakarta.servlet-api 6.0.0`、Tomcat 10.1 |
| 修改 | 全部改回 `javax.servlet.*`，依赖 4.0.1 且 `scope=provided`，容器固定 Tomcat 9.0.85 |
| 验证 | 编译通过；Tomcat 9 部署后登录链路正常 |
| 结论 | 不让 AI 决定版本，先锁定基线再提需求 |

## 2. 安全：字符串拼接 SQL

| 项 | 内容 |
|---|---|
| AI 输出 | `"INSERT ... VALUES('" + no + "','" + course + "')"` |
| 问题 | 课程名含单引号即语法错误，且可被注入 |
| 修改 | 改为 `PreparedStatement` 参数化，参数只传值不参与语法解析 |
| 验证 | 课程名 `C++ '基础'` 可正常入库 |

## 3. 业务规则：修改留痕被漏掉

| 项 | 内容 |
|---|---|
| AI 输出 | `update score set score = ? where id = ?` |
| 问题 | 违反规则 R2，改分不可追溯 |
| 修改 | 增加 `modify_by = ?`、`update_time = NOW()`，由 Service 传入当前登录人 |
| 验证 | 列表“修改人/修改时间”两列随修改更新 |

## 4. 采纳与拒绝汇总

| AI 建议 | 判断 | 理由 |
|---|---|---|
| 固定 `tomcat:9.0-jdk8-temurin`，不用 latest | 采纳 | latest 可能升到 10/11，`javax.*` 直接不可用 |
| 用 Spring Boot 3 内嵌容器 | 拒绝 | 偏离 JavaEE8 基线，且 Spring Boot 3 基于 jakarta |
| 用 Actuator 做健康检查 | 拒绝 | 纯 Servlet 项目引入整套 Spring 依赖不划算，手写 20 行即可 |
| MySQL 增加 healthcheck 并用 `service_healthy` | 采纳 | 解决启动顺序问题，与框架无关 |
