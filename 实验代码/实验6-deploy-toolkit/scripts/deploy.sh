#!/usr/bin/env bash
# 通用 WAR 部署：构建 -> 备份 -> 停服 -> 部署 -> 启动 -> 冒烟检查
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
# shellcheck disable=SC1091
source "${SCRIPT_DIR}/../config/deploy.env" 2>/dev/null || true

APP_NAME="${APP_NAME:-score}"
WAR_PATH="${WAR_PATH:-target/${APP_NAME}.war}"
TOMCAT_HOME="${TOMCAT_HOME:-/opt/tomcat9}"
BACKUP_DIR="${BACKUP_DIR:-/opt/backup}"

echo "[1/5] 构建 ${WAR_PATH}"
mvn clean package -DskipTests

echo "[2/5] 备份旧版本到 ${BACKUP_DIR}"
mkdir -p "${BACKUP_DIR}"
if [ -f "${TOMCAT_HOME}/webapps/${APP_NAME}.war" ]; then
    cp "${TOMCAT_HOME}/webapps/${APP_NAME}.war" \
       "${BACKUP_DIR}/${APP_NAME}-$(date +%Y%m%d%H%M%S).war"
fi

echo "[3/5] 停止 Tomcat"
"${TOMCAT_HOME}/bin/shutdown.sh" || true
sleep 3

echo "[4/5] 部署并启动"
rm -rf "${TOMCAT_HOME}/webapps/${APP_NAME}"
cp "${WAR_PATH}" "${TOMCAT_HOME}/webapps/${APP_NAME}.war"
"${TOMCAT_HOME}/bin/startup.sh"

echo "[5/5] 冒烟检查"
APP_NAME="${APP_NAME}" bash "${SCRIPT_DIR}/smoke-test.sh"
