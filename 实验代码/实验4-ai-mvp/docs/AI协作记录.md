# 实验四 · AI 协作记录

## 一、冲突：AI 默认给出 Jakarta EE

| 项 | 内容 |
|---|---|
| 我的 prompt | “用 JavaEE 写一个登录 Servlet，要求能在 Tomcat 上直接跑。” |
| AI 输出 | `import jakarta.servlet.*`、依赖 `jakarta.servlet-api 6.0.0`、部署 Tomcat 10.1 |
| 冲突点 | 课程基线是 JavaEE8 + Tomcat 9，禁止 `jakarta.*` |
| 我的处置 | 拒绝该方案，要求改回 `javax.servlet.*` + `javax.servlet-api 4.0.1` + `scope=provided` |
| 验证 | `mvn clean package` 通过，Tomcat 9 部署后 `/score/list` 正常 |

识别方法：编译报错 `package jakarta.servlet does not exist` 是最直接的信号；
更根本的是先锁定基线再提需求，依赖坐标自己核对一遍。

## 二、安全审查：AI 用字符串拼接 SQL

```java
// AI 初版：课程名含单引号即报错，且可被注入
String sql = "INSERT INTO score(student_no,course,score) VALUES('"
        + no + "','" + course + "','" + score + "')";
```

改为参数化后：

```java
String sql = "INSERT INTO score(student_no,course,score) VALUES(?,?,?)";
```

## 三、结构与取舍

| AI 建议 | 是否采纳 | 原因 |
|---|---|---|
| 全部逻辑写在 Servlet 里 | 否 | 与实验二的 DAO/Service 分层冲突 |
| 用 Spring Boot 3 内嵌容器 | 否 | 偏离 JavaEE8 基线，Spring Boot 3 亦基于 jakarta |
| 密码写入 Java 常量便于演示 | 否 | 后续实验改为环境变量注入 |
