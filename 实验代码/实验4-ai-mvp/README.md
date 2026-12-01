# 实验四 · AI 辅助编程入门与 MVP

> 对应课程实验：实验4（AI 协作 + 最小可用版本）
> 技术栈：JavaEE8、JDBC、MySQL 8、Maven WAR

## 功能

1. **MVP 范围**：只做“成绩列表 + 新增”两条链路，其余功能留到实验五
2. **AI 生成后人工修改**：DAO 的字符串拼接改为 `PreparedStatement`，逻辑从 Servlet 拆到 Service
3. **协作记录**：`docs/AI协作记录.md` 记录 prompt、AI 输出、修改理由与验证结果

## 运行步骤

1. `mysql -uroot -p < sql/init.sql`
2. `mvn clean package`，部署 `target/score-mvp.war`
3. 访问 `http://localhost:8080/score-mvp/score/list`

## 说明

本实验起允许使用 AI，但每段 AI 代码都必须经过“读—改—跑—记”四步，未跑通的不写进结论。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
