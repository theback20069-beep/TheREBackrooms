@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo === TheREBackrooms build ===
java -version
if errorlevel 1 (
  echo Java 21 is required. Install JDK 21 first.
  pause
  exit /b 1
)
gradle build --no-daemon --stacktrace
if errorlevel 1 (
  echo Build failed. Copy the full terminal output when reporting the bug.
) else (
  echo Build successful. JAR: build\libs\therebackrooms-1.0.0.jar
)
pause
