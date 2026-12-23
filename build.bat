@echo off
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle is not installed or not on PATH. Install Gradle 8.14.3+ and try again.
  exit /b 1
)
gradle build
