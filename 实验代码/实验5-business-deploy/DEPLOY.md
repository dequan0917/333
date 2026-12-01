# 部署说明（实验五）

目标：把 WAR 部署到云服务器，脱离 IDE 也能访问。

## 一、环境前提

- 云服务器 Ubuntu 22.04，已装 Docker 24+ 与 docker compose v2
- 安全组放行 8080（应用）与 3306（数据库，仅调试时临时放行）

## 二、构建

```bash
mvn clean package -DskipTests
# 产物：target/score-app.war
```

## 三、一键启动

```bash
cp .env.example .env      # 修改 DB_ROOT_PWD
docker compose up -d --build
docker compose ps
docker logs --tail 50 score-app
```

首次启动会执行 `sql/init.sql`，自动建库、建表、写入 teacher/123456 与 5 条成绩。

## 四、验证

1. 浏览器访问 `http://<公网IP>:8080/score-app/login.jsp`
2. 用 teacher / 123456 登录
3. 录入一条成绩，列表应立即可见
4. 用手机 4G 网络访问同一地址，确认不依赖本机环境

## 五、常见问题

| 现象 | 原因 | 处理 |
|---|---|---|
| 500 且日志报 Communications link failure | 应用启动早于 MySQL 就绪；或连接串仍写 localhost | 等 30 秒重试；连接串主机名改 `mysql` |
| 访问 404 | 上下文路径与 WAR 名不一致 | 路径为 `/score-app/...` |
| 页面中文乱码 | 连接串缺 `characterEncoding=utf8` | 补参数并重启容器 |
| 启动报 jakarta 相关错误 | 误用了 Tomcat 10 镜像 | 镜像固定 `tomcat:9.0-jdk8-temurin` |
