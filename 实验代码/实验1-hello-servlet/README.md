# 实验1 hello-servlet：开发环境搭建与 Servlet 基础

## 本工程做什么

只做环境验证与 Servlet 生命周期实验，**不连接数据库**：一个 HelloServlet 处理 `/hello`，
读取 `name` 参数并回显问候语、服务器时间与运行环境。

## 实测版本

JDK 1.8.0_261、Maven 3.8.6、Tomcat 9.0.85（8080 被其他服务占用，本项目统一改用 18080）、
MySQL 8.0.45（本实验只验证客户端可用，尚未建库建表）。

## 目录

```
src/main/java/com/javaee/hello/HelloServlet.java   唯一的 Servlet
src/main/webapp/index.jsp                          入口页
src/main/webapp/WEB-INF/web.xml                    3.1 规范部署描述符
```

## 构建与部署

`mvn clean package` 后得到 target/hello.war，复制到 Tomcat 的 webapps 下启动，
访问 http://localhost:18080/hello/hello?name=姓名 即可。

## 与后续实验的关系

数据库层从实验2开始引入（score_management 库，user 与 score 两张表），
本工程保持无数据库依赖，便于单独验证容器与编码配置是否正确。
