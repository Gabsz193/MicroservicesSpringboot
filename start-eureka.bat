@echo off
REM ========================================
REM Start Eureka Server
REM ========================================

echo.
echo ========================================
echo  Starting Eureka Server
echo ========================================
echo.

cd eureka-server
call mvn spring-boot:run
