#!/bin/bash

set -e

APP_NAME="jenkins-hello-web"
JAR_NAME="${APP_NAME}-1.0.0.jar"
PID=$(ps -ef | grep "${JAR_NAME}" | grep -v grep | awk '{print $2}')

if [ -n "${PID}" ]; then
  echo "Stopping old process: ${PID}"
  kill -9 "${PID}"
else
  echo "No old process found"
fi

echo "Starting ${JAR_NAME}"
nohup java -jar "target/${JAR_NAME}" > app.log 2>&1 &

echo "Started successfully"
