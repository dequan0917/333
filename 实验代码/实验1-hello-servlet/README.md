# 实验一 · 开发环境搭建与 Servlet 基础

> 对应课程实验：实验1（环境搭建 + Servlet 基础）
> 技术栈：JavaEE8（javax.servlet.*）、Tomcat 9.0.x、JDK 1.8、Maven 3.8+、WAR 打包

## 功能

1. **HelloServlet**：`@WebServlet("/hello")` 注解映射，`init/service/destroy` 三段日志可观察生命周期
2. **请求参数**：读取 `name`，为空时给默认值，避免输出 `null`
3. **编码设置**：请求 `setCharacterEncoding` + 响应 `charset=UTF-8`，解决中文乱码
4. **首页 index.jsp**：两个入口，分别验证带参与不带参访问

## 运行步骤

1. `mvn clean package`，得到 `target/hello.war`
2. 复制到 `%CATALINA_HOME%\webapps`，启动 Tomcat 9
3. 访问 `http://localhost:8080/hello/hello?name=李应平`

也可以用 IDE 的 Tomcat 配置部署 war exploded，上下文路径手动设为 `/hello`。

## 说明

本实验不使用 AI 编程助手；pom 中 servlet-api 为 `provided`，由 Tomcat 提供，不打入 WAR。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
