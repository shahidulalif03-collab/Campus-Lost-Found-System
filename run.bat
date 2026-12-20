
@echo off
title Campus Lost and Found
cd /d "%~dp0"

echo ==============================
echo    CAMPUS LOST AND FOUND
echo ==============================
echo.

if not exist out mkdir out

echo Compiling project...

javac -d out -sourcepath src src\main\Main.java

if errorlevel 1 (
    echo.
    echo Compilation Failed!
    pause
    exit /b 1
)

echo.
echo Starting Campus Lost and Found...
echo.

java -cp out main.Main

pause
