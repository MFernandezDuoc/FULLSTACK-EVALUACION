@echo off
setlocal
set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
cd /d "%DIRNAME%"

if exist "%DIRNAME%\.mvn\wrapper\maven-wrapper.jar" (
  if not "%JAVA_HOME%"=="" if exist "%JAVA_HOME%\bin\java.exe" (
    "%JAVA_HOME%\bin\java.exe" -cp "%DIRNAME%\.mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %*
  ) else (
    java -cp "%DIRNAME%\.mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain %*
  )
) else (
  where mvn >nul 2>nul
  if %ERRORLEVEL% EQU 0 (
    mvn %*
  ) else (
    echo Maven not found in PATH
    exit /b 1
  )
)
