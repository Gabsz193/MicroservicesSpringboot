@echo off
REM ========================================
REM Start API Gateway
REM ========================================

echo.
echo ========================================
echo  Starting API Gateway
echo ========================================
echo.

cd api-gateway
call mvn spring-boot:run
