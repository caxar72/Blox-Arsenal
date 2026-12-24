@echo off
setlocal
where java >nul 2>nul
if errorlevel 1 (
  echo Java 21 is required. Install JDK 21 and try again.
  pause
  exit /b 1
)
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle 9.2.1 is required but was not found in PATH.
  echo You can build this project with GitHub Actions instead.
  pause
  exit /b 1
)
gradle build
if errorlevel 1 (
  echo Build failed. Check the error messages above.
  pause
  exit /b 1
)
echo Build complete. Check build\libspause
