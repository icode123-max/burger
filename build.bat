@echo off
setlocal EnableExtensions
cd /d "%~dp0"
title KALI CLIENT - Local Build
color 0C

echo.
echo ========================================
echo       KALI CLIENT 1.1.0 BUILD
echo ========================================
echo.

where java >nul 2>nul
if errorlevel 1 (
    echo [ERROR] Java was not found. Install Java 21 and try again.
    pause
    exit /b 1
)

echo [INFO] Java version:
java -version

echo.
set "KALI_GRADLE_DIR=%LOCALAPPDATA%\KALI-CLIENT\gradle-9.2.1"
set "KALI_GRADLE_EXE=%KALI_GRADLE_DIR%\bin\gradle.bat"
if exist "%KALI_GRADLE_EXE%" goto USE_LOCAL_GRADLE

echo [INFO] Gradle was not found. Downloading Gradle 9.2.1...
set "KALI_GRADLE_PARENT=%LOCALAPPDATA%\KALI-CLIENT"
if not exist "%KALI_GRADLE_PARENT%" mkdir "%KALI_GRADLE_PARENT%"
powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $zip=Join-Path $env:TEMP 'kali-gradle-9.2.1-bin.zip'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-9.2.1-bin.zip' -OutFile $zip; Expand-Archive -LiteralPath $zip -DestinationPath '%KALI_GRADLE_PARENT%' -Force; Remove-Item $zip -Force"
if errorlevel 1 (
    echo [ERROR] Could not download Gradle. Check your internet connection and retry.
    pause
    exit /b 1
)

:USE_LOCAL_GRADLE
if not exist "%KALI_GRADLE_EXE%" (
    echo [ERROR] Gradle installation could not be found.
    pause
    exit /b 1
)
echo [INFO] Building with Gradle 9.2.1...
call "%KALI_GRADLE_EXE%" clean build --no-daemon

:BUILD_RESULT
if errorlevel 1 (
    echo.
    echo [FAILED] Build failed. Copy the error text above so the source can be fixed.
    pause
    exit /b 1
)

echo.
echo [SUCCESS] Build completed.
echo JAR files are in: %CD%\build\libs
echo.
if exist "build\libs" explorer "build\libs"
pause
exit /b 0
