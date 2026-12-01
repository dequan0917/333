# 实验6 deploy-toolkit：部署工具包

本目录不是 Maven 工程，而是把一个已经构建好的 score-management.war 部署到独立 Tomcat 的脚本与文档集合。
应用源码在实验5 与实验7 的工程里，本目录只解决“怎么装、怎么验、怎么回滚”。

包含：DEPLOY.md（六节部署文档）、scripts/deploy.ps1（一键部署）、scripts/smoke.ps1（四项冒烟断言）、
scripts/rollback.ps1（回滚上一版）、config/deploy.env.example（端口、路径、库名等参数）、sql/score_management.sql。
