# 实验六 · 部署工具与检查清单

> 对应课程实验：实验6（配对部署搭档项目 / 自己项目被搭档部署）
> 技术栈：Bash、curl、Apache Tomcat 9、Maven

## 功能

1. **deploy.sh**：一条命令完成构建→备份→停服→部署→启动→冒烟检查，失败即中断
2. **smoke-test.sh**：轮询登录页 30 次（每次 2 秒），避免“容器起了但应用还没解压完”的误判
3. **rollback.sh**：取最近一次备份回滚，先保可用再查原因
4. **healthcheck.sh**：区分“进程在”和“应用可用”
5. **DEPLOY-CHECKLIST.md**：部署前/中/后三段的逐项确认清单

## 运行步骤

```bash
cp config/deploy.env.example config/deploy.env   # 改成本机路径
bash scripts/deploy.sh          # 构建、备份、部署、冒烟检查
bash scripts/healthcheck.sh     # 查看健康状态（对应实验七的 /health）
bash scripts/rollback.sh        # 出问题时回滚到上一版
```

脚本默认部署 `score` 应用到 `/opt/tomcat9`，用 `deploy.env` 覆盖路径与端口。

## 说明

这套脚本来自实验六的两次部署实践：部署搭档的图书借阅项目时因缺建库语句卡住，自己的项目被搭档部署时因文档只覆盖 Docker 路径卡住，两处都补进了清单与文档。

---
昆明学院 软件工程 软件2411班 李应平 24110741045
