# 学生成绩管理系统（score-management）

JavaEE8 课程设计：教师登录后维护学生成绩，支持录入、修改留痕、按课程筛选与班级统计。

- 仓库：https://github.com/dequan0917/333
- 课程：Java EE 及高级开发（昆明学院 软件工程 软件2411班）

## 技术栈

| 层 | 选型 |
|---|---|
| Web 容器 | Apache Tomcat 9.0.x |
| 规范 | JavaEE8（`javax.servlet.*`），**不使用** JakartaEE / Tomcat 10+ |
| 语言/构建 | JDK 1.8、Maven 3.8+、WAR 打包 |
| 视图 | JSP + JSTL 1.2 + EL |
| 持久层 | JDBC + `PreparedStatement` + MySQL 8.0 |
| 部署 | Docker（`tomcat:9.0-jdk8-temurin` + `mysql:8.0`）+ Docker Compose |

## 功能

| 用例 | 说明 |
|---|---|
| 登录/注销 | Session 保存登录用户，30 分钟超时，注销 `invalidate()` |
| 成绩列表 | 按课程筛选，显示修改人与修改时间 |
| 录入成绩 | 学号/课程非空、成绩 0—100 校验 |
| 修改成绩 | 记录修改人与修改时间（业务规则 R2） |
| 成绩统计 | 平均分、及格率（≥60）、记录数 |

## 快速开始

```bash
# 方式一：Docker（推荐）
cp .env.example .env          # 修改 DB_ROOT_PWD
mvn clean package -DskipTests
docker compose up -d --build
curl http://127.0.0.1:8080/score/health

# 方式二：本地 Tomcat
mysql -uroot -p < sql/init.sql
mvn clean package -DskipTests
cp target/score-management.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

访问 `http://localhost:8080/score-management/login.jsp`，账号 `teacher / 123456`。

## 目录结构

```
src/main/java/com/score/
├── model/      Score、User
├── dao/        ScoreDao、UserDao、DaoException
├── service/    ScoreService（业务规则）、UserService、BizException
├── servlet/    Login、Logout、ScoreList、ScoreAdd、ScoreUpdate、Stats、Health
├── filter/     EncodingFilter、LoginFilter
└── util/       DBUtil（环境变量注入）
src/main/webapp/
├── login.jsp
└── WEB-INF/views/  list.jsp、stats.jsp、error.jsp
sql/init.sql    建库建表与测试数据
DEPLOY.md       部署说明（Docker / 手动两种）
docs/           AI 使用记录、提交记录
```

## 配对部署验证

| 方向 | 结果 | 证据 |
|---|---|---|
| 我部署搭档的 library-system | 成功 | `curl` 返回 200，完成借出流程 |
| 搭档部署本项目的 WAR | 成功 | 补充建库步骤后，在 Ubuntu 20.04 + Tomcat 9.0.83 上一次通过 |

## 已知边界

- 密码为明文比对，仅课程演示用；生产需加盐哈希（BCrypt）并加传输层加密
- 学生端“查看个人成绩”未实现，当前版本聚焦教师端闭环
- 单机单实例，无反向代理、无 TLS、无连接池调优，不适合高并发生产环境
