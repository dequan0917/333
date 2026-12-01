# 实验五 · 核心业务闭环与首次外部部署

> 对应课程实验：实验5（业务规则 + Docker 部署）
> 技术栈：JavaEE8、JSP/JSTL、JDBC、MySQL 8、Tomcat 9、Docker + Docker Compose

## 功能

| 编号 | 业务规则 | 实现位置 |
|---|---|---|
| R1 | 成绩必须在 0—100 之间，越界拒绝 | `ScoreService.checkScore` |
| R2 | 修改成绩必须记录修改人与修改时间 | `ScoreDao.update`（`modify_by`、`update_time`） |
| R3 | 及格线 60，及格率与平均分可统计 | `ScoreDao.passRate / average` |

功能：登录 → 成绩列表（可按课程筛选）→ 录入成绩 → 修改成绩（留痕）→ 统计页查看平均分与及格率。

## 运行步骤

1. 建库（Docker 方式自动执行 `sql/init.sql`；本机方式手动导入）
2. `mvn clean package -DskipTests` → `target/score-app.war`
3. `docker compose up -d --build`，访问 `http://<IP>:8080/score-app/login.jsp`
4. 账号 teacher / 123456

## 说明

本实验的重点不是加功能，而是把“能跑”变成“别人也能跑”：固定镜像版本、初始化脚本随仓库、DEPLOY.md 写清失败分支。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
