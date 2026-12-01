#!/usr/bin/env bash
# 回滚到最近一次备份
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${SCRIPT_DIR}/../config/deploy.env" 2>/dev/null || true

APP_NAME="${APP_NAME:-score}"
TOMCAT_HOME="${TOMCAT_HOME:-/opt/tomcat9}"
BACKUP_DIR="${BACKUP_DIR:-/opt/backup}"

LATEST="$(ls -1t "${BACKUP_DIR}"/${APP_NAME}-*.war 2>/dev/null | head -n 1 || true)"
if [ -z "${LATEST}" ]; then
    echo "没有可用备份：${BACKUP_DIR}"
    exit 1
fi

echo "回滚到 ${LATEST}"
"${TOMCAT_HOME}/bin/shutdown.sh" || true
sleep 3
cp "${LATEST}" "${TOMCAT_HOME}/webapps/${APP_NAME}.war"
"${TOMCAT_HOME}/bin/startup.sh"
bash "${SCRIPT_DIR}/smoke-test.sh"
