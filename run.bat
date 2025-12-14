@echo off
echo Building Online Examination System...
call mvn clean package
if %ERRORLEVEL% NEQ 0 (
    echo Build failed!
    pause
    exit /b %ERRORLEVEL%
)
echo.
echo Starting Online Examination System...
java -jar target\online-examination-system-1.0.0.jar
pause

