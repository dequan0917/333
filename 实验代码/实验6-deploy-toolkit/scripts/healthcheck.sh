#!/usr/bin/env bash
# 调用应用健康检查接口，判断应用与数据库状态
set -uo pipefail

BASE_URL="${BASE_URL:-http://127.0.0.1:8080}"
APP_NAME="${APP_NAME:-score}"

body="$(curl -s -m 5 "${BASE_URL}/${APP_NAME}/health" || true)"
echo "${body}"

if echo "${body}" | grep -q '"status":"UP"'; then
    echo "HEALTH: UP"
    exit 0
fi

echo "HEALTH: DOWN（应用未启动或数据库不可用）"
exit 2
