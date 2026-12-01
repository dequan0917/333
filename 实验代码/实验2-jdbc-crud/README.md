# 实验二 · JSP/Servlet MVC 与 JDBC CRUD

> 对应课程实验：实验2（DAO/Service/View 分层 + 列表与新增）
> 技术栈：JavaEE8、JDBC、MySQL 8.0、JSP（脚本片段）、Maven WAR

## 功能

1. **列表查询**：`ScoreDao.findAll()` 用 `PreparedStatement` + `ResultSet` 映射
2. **新增成绩**：表单 POST 到 `/score/add`，成功后重定向回列表（避免刷新重复提交）
3. **业务校验**：学号/课程非空、成绩 0—100，校验放在 `ScoreService`
4. **异常分层**：DAO 抛 `DaoException`，Service 抛 `BizException`，页面统一提示

## 运行步骤

1. 建库建表：`mysql -uroot -p < sql/init.sql`
2. 按本机账号改 `DBUtil` 中的 `USER / PASSWORD`
3. `mvn clean package`，部署 `target/score.war` 到 Tomcat 9
4. 访问 `http://localhost:8080/score/score/list`

## 说明

本实验按课程要求使用脚本片段（`<%= %>`）输出，实验三再改写为 JSTL/EL；DAO 中没有任何拼接 SQL。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
