@echo off
REM ========================================
REM Start Product Service
REM ========================================

echo.
echo ========================================
echo  Starting Product Service
echo ========================================
echo.

cd product-service
call mvn spring-boot:run
