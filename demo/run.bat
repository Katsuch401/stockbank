@echo off
setlocal

set PORT=%1
if "%PORT%"=="" set PORT=8081

set IMAGE_NAME=spring-boot-app

echo Building Docker image...
docker build -t %IMAGE_NAME% .

if errorlevel 1 (
    echo Docker build failed.
    exit /b 1
)

echo Starting application on http://localhost:%PORT%
docker run --rm -e SERVER_PORT=%PORT% -p %PORT%:%PORT% %IMAGE_NAME%

endlocal