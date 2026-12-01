# 实验3 session-filter-jstl：登录、会话与权限过滤

## 本工程做什么

在实验2 的数据层之上加一整套 Web 层：LoginServlet 校验账号并写 Session，
AuthFilter 按 URL 前缀做角色控制，页面用 JSTL 渲染列表与提示。

## 关键实现

- 登录成功后把 User 对象放进 session，键名统一用 `AuthFilter.LOGIN_USER`，避免各处字符串写错；
- 教师跳 `/teacher/score?action=list`，学生跳 `/student/score`；
- web.xml 里过滤器顺序是 encodingFilter 在前、authFilter 在后（按声明顺序执行，不是按类名字母序）；
- 白名单放行 `/login.jsp`、`/login`、`/error.jsp`、`/hello`、`/health`、`/css`、`/js`、`/images`；
- 未登录访问受保护地址 → 302 到 `login.jsp?expired=1`；角色不符 → 403 并转发 error.jsp；
- 过滤器里取路径用 `getServletPath()`，不能用 `getRequestURI()`（后者带上下文路径，前缀匹配会失效）。

## 实测

未登录访问 /teacher/score 返回 302；学生账号 20230001 访问教师页返回 403，
页面提示“当前账号是学生，无权访问教师功能”；教师访问学生页同样 403。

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
