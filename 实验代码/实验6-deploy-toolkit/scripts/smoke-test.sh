#!/usr/bin/env bash
# 冒烟检查：轮询登录页，直到返回 200 或超时
set -euo pipefail

BASE_URL="${BASE_URL:-http://127.0.0.1:8080}"
APP_NAME="${APP_NAME:-score}"
URL="${BASE_URL}/${APP_NAME}/login.jsp"

for i in $(seq 1 30); do
    code="$(curl -s -o /dev/null -w '%{http_code}' "${URL}" || true)"
    if [ "${code}" = "200" ]; then
        echo "OK: ${URL} 返回 200（第 ${i} 次探测，间隔 2s）"
        exit 0
    fi
    sleep 2
done

echo "FAILED: ${URL} 未在 60 秒内返回 200，请查看 catalina.out"
exit 1
