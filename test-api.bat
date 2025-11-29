@echo off
REM ========================================
REM E-commerce Microservices Test Script
REM ========================================

echo.
echo ========================================
echo  Testing E-commerce Microservices
echo ========================================
echo.

REM Wait for services to be ready
echo Waiting for services to register with Eureka...
timeout /t 5 /nobreak > nul

echo.
echo ========================================
echo 1. Creating Users
echo ========================================
echo.

curl -X POST http://localhost:8080/users ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"João Silva\",\"email\":\"joao@example.com\",\"phoneNumber\":\"11-98765-4321\",\"address\":\"Rua A, 123\"}"

echo.

curl -X POST http://localhost:8080/users ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Maria Santos\",\"email\":\"maria@example.com\",\"phoneNumber\":\"11-91234-5678\",\"address\":\"Av. B, 456\"}"

echo.
echo.
echo ========================================
echo 2. Creating Products
echo ========================================
echo.

curl -X POST http://localhost:8080/products ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Notebook Dell\",\"description\":\"Dell Inspiron 15 - Intel i7, 16GB RAM\",\"price\":3500.00,\"stock\":10}"

echo.

curl -X POST http://localhost:8080/products ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Mouse Logitech\",\"description\":\"Mouse Wireless MX Master 3\",\"price\":350.00,\"stock\":50}"

echo.

curl -X POST http://localhost:8080/products ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Teclado Mecânico\",\"description\":\"Teclado Mecânico RGB\",\"price\":450.00,\"stock\":30}"

echo.
echo.
echo ========================================
echo 3. Listing All Users
echo ========================================
echo.

curl http://localhost:8080/users

echo.
echo.
echo ========================================
echo 4. Listing All Products
echo ========================================
echo.

curl http://localhost:8080/products

echo.
echo.
echo ========================================
echo 5. Creating Orders
echo ========================================
echo.

curl -X POST http://localhost:8080/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"userId\":1,\"productId\":1,\"quantity\":2}"

echo.

curl -X POST http://localhost:8080/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"userId\":2,\"productId\":2,\"quantity\":3}"

echo.

curl -X POST http://localhost:8080/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"userId\":1,\"productId\":3,\"quantity\":1}"

echo.
echo.
echo ========================================
echo 6. Listing All Orders
echo ========================================
echo.

curl http://localhost:8080/orders

echo.
echo.
echo ========================================
echo 7. Getting Orders for User 1
echo ========================================
echo.

curl http://localhost:8080/orders/user/1

echo.
echo.
echo ========================================
echo 8. Updating Order Status
echo ========================================
echo.

curl -X PATCH "http://localhost:8080/orders/1/status?status=CONFIRMED"

echo.
echo.
echo ========================================
echo 9. Checking Updated Product Stock
echo ========================================
echo.

curl http://localhost:8080/products/1

echo.
echo.
echo ========================================
echo  Test Completed!
echo ========================================
echo.
echo Check the results above to verify:
echo - Users were created
echo - Products were created
echo - Orders were placed successfully
echo - Product stock was updated
echo - Order details include user and product information
echo.
echo Open Eureka Dashboard: http://localhost:8761
echo.

pause
