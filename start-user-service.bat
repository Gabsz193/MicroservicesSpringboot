@echo off
REM ========================================
REM Start User Service
REM ========================================

echo.
echo ========================================
echo  Starting User Service
echo ========================================
echo.

cd user-service
call mvn spring-boot:run
