@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -d out src\*.java
if errorlevel 1 goto fail
java -cp out Main
if errorlevel 1 goto fail
exit /b 0
:fail
pause
exit /b 1
