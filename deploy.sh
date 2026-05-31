#!/bin/bash
set -e

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
JAVA_HOME="${JAVA_HOME:-/home/kosmos/.jdks/ms-21.0.11}"
TOMCAT_HOME="${TOMCAT_HOME:-/opt/tomcat9}"
APP_NAME="kindergarten"

OUT_DIR="$PROJECT_DIR/out/classes"
WEBAPP_DIR="$TOMCAT_HOME/webapps/$APP_NAME"

CP="$PROJECT_DIR/lib/servlet-api.jar"
CP="$CP:$PROJECT_DIR/web/WEB-INF/lib/postgresql-42.7.4.jar"
CP="$CP:$PROJECT_DIR/web/WEB-INF/lib/jstl-1.2.jar"
CP="$CP:$PROJECT_DIR/web/WEB-INF/lib/standard-1.1.2.jar"

echo "==> Компиляция..."
mkdir -p "$OUT_DIR"
find "$PROJECT_DIR/src" -name "*.java" > /tmp/kg_sources.txt
"$JAVA_HOME/bin/javac" -encoding UTF-8 -cp "$CP" -d "$OUT_DIR" @/tmp/kg_sources.txt
echo "    OK"

echo "==> Деплой в $WEBAPP_DIR..."
rm -rf "$WEBAPP_DIR"
mkdir -p "$WEBAPP_DIR/WEB-INF/classes"
cp -r "$PROJECT_DIR/web/"* "$WEBAPP_DIR/"
cp -r "$OUT_DIR/"* "$WEBAPP_DIR/WEB-INF/classes/"
echo "    OK"

echo ""
echo "Готово! Открыть: http://localhost:8080/$APP_NAME/"
