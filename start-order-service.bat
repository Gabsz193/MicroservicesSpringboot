@echo off
REM ========================================
REM Start Order Service
REM ========================================

echo.
echo ========================================
echo  Starting Order Service
echo ========================================
echo.

cd order-service
call mvn spring-boot:run
