# 实验七 · 双向部署确认与部署加固

> 对应课程实验：实验7（配置外置 + 健康检查）
> 技术栈：JavaEE8、JDBC、MySQL 8、Docker Compose（healthcheck）、Tomcat 9

## 功能

加固项一：**配置外置**——数据库地址、账号、密码全部从环境变量读取（`DBUtil` 的
`setting()` 先读环境变量再读 `-D` 参数，最后回落到默认值），换环境不改代码、不重打包。

加固项二：**健康检查**——新增 `/health`，返回应用与数据库状态；compose 中 MySQL 增加
`healthcheck`，应用改为 `depends_on: condition: service_healthy`，消除启动顺序问题。

## 运行步骤

1. `cp .env.example .env`，修改数据库密码
2. `mvn clean package -DskipTests`
3. `docker compose up -d --build`
4. `curl http://127.0.0.1:8080/score/health` 应返回 `status":"UP`

## 说明

本实验的两次部署（我部署搭档的、搭档部署我的）都成功了；加固项正是从这两次失败里提炼的：前者暴露文档缺建库步骤，后者暴露硬编码地址换环境即失效。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
