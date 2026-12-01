# 实验三 · 会话、过滤器、JSTL 与分层重构

> 对应课程实验：实验3（登录/Session/过滤器/JSTL）
> 技术栈：JavaEE8、HttpSession、Filter、JSTL 1.2 + EL、JDBC、MySQL 8

## 功能

1. **登录/注销**：`HttpSession` 存 `loginUser`，`invalidate()` 注销，Session 超时 30 分钟
2. **EncodingFilter**：`/*`，统一 UTF-8，解决 POST 中文乱码
3. **LoginFilter**：`/score/*`，白名单 `/login`、`/login.jsp`、`/health`，未登录 302 回登录页
4. **分层重构**：抽出 `DBUtil`、`DaoException`、`BizException`，DAO 只做 SQL，Service 只做业务

## 运行步骤

1. `mysql -uroot -p < sql/init.sql`（内置 teacher/123456）
2. `mvn clean package`，部署 `target/score.war` 到 Tomcat 9
3. 访问 `http://localhost:8080/score/`，未登录会被重定向到登录页

## 说明

过滤器链顺序按类名字母序：EncodingFilter → LoginFilter，先解决编码再判权限。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
