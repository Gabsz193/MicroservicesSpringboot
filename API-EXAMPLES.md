# 🧪 Exemplos de API - Comandos cURL

Este documento contém exemplos práticos de como testar todos os endpoints da API.

---

## 👤 User Service (Porta 8083)

### Criar Usuário

```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"João Silva\",
    \"email\": \"joao@example.com\",
    \"phoneNumber\": \"11-98765-4321\",
    \"address\": \"Rua das Flores, 123\"
  }"
```

### Listar Todos os Usuários

```bash
curl http://localhost:8080/users
```

### Buscar Usuário por ID

```bash
curl http://localhost:8080/users/1
```

### Buscar Usuário por Email

```bash
curl http://localhost:8080/users/email/joao@example.com
```

### Atualizar Usuário

```bash
curl -X PUT http://localhost:8080/users/1 \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"João Silva Santos\",
    \"email\": \"joao.santos@example.com\",
    \"phoneNumber\": \"11-91234-5678\",
    \"address\": \"Av. Paulista, 1000\"
  }"
```

### Deletar Usuário

```bash
curl -X DELETE http://localhost:8080/users/1
```

---

## 🛍️ Product Service (Porta 8081)

### Criar Produto

```bash
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Notebook Dell Inspiron 15\",
    \"description\": \"Intel Core i7, 16GB RAM, 512GB SSD\",
    \"price\": 3500.00,
    \"stock\": 10
  }"
```

### Criar Múltiplos Produtos

```bash
# Produto 2
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Mouse Logitech MX Master 3\",
    \"description\": \"Mouse Wireless de Alta Precisão\",
    \"price\": 350.00,
    \"stock\": 50
  }"

# Produto 3
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Teclado Mecânico Keychron K2\",
    \"description\": \"Teclado Mecânico RGB, Switch Blue\",
    \"price\": 450.00,
    \"stock\": 30
  }"

# Produto 4
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Monitor LG UltraWide 34\"\",
    \"description\": \"Monitor 34 polegadas, 3440x1440, 144Hz\",
    \"price\": 2500.00,
    \"stock\": 15
  }"
```

### Listar Todos os Produtos

```bash
curl http://localhost:8080/products
```

### Buscar Produto por ID

```bash
curl http://localhost:8080/products/1
```

### Buscar Produtos por Nome

```bash
curl "http://localhost:8080/products/search?name=notebook"
```

### Atualizar Produto

```bash
curl -X PUT http://localhost:8080/products/1 \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Notebook Dell Inspiron 15 - PROMOÇÃO\",
    \"description\": \"Intel Core i7, 16GB RAM, 512GB SSD\",
    \"price\": 3200.00,
    \"stock\": 8
  }"
```

### Atualizar Estoque (Adicionar)

```bash
curl -X PATCH "http://localhost:8080/products/1/stock?quantity=5"
```

### Atualizar Estoque (Remover)

```bash
curl -X PATCH "http://localhost:8080/products/1/stock?quantity=-2"
```

### Deletar Produto

```bash
curl -X DELETE http://localhost:8080/products/1
```

---

## 📦 Order Service (Porta 8082)

### Criar Pedido

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d "{
    \"userId\": 1,
    \"productId\": 1,
    \"quantity\": 2
  }"
```

### Criar Múltiplos Pedidos

```bash
# Pedido 2
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d "{
    \"userId\": 1,
    \"productId\": 2,
    \"quantity\": 1
  }"

# Pedido 3
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d "{
    \"userId\": 2,
    \"productId\": 3,
    \"quantity\": 3
  }"
```

### Listar Todos os Pedidos

```bash
curl http://localhost:8080/orders
```

### Buscar Pedido por ID

```bash
curl http://localhost:8080/orders/1
```

### Listar Pedidos de um Usuário

```bash
curl http://localhost:8080/orders/user/1
```

### Atualizar Status do Pedido

#### Status: CONFIRMED

```bash
curl -X PATCH "http://localhost:8080/orders/1/status?status=CONFIRMED"
```

#### Status: SHIPPED

```bash
curl -X PATCH "http://localhost:8080/orders/1/status?status=SHIPPED"
```

#### Status: DELIVERED

```bash
curl -X PATCH "http://localhost:8080/orders/1/status?status=DELIVERED"
```

#### Status: CANCELLED (Restaura o estoque)

```bash
curl -X PATCH "http://localhost:8080/orders/1/status?status=CANCELLED"
```

### Deletar Pedido (Restaura o estoque)

```bash
curl -X DELETE http://localhost:8080/orders/1
```

---

## 🔄 Fluxo Completo de Teste

### 1. Criar Dados Iniciais

```bash
# Criar 2 usuários
curl -X POST http://localhost:8080/users -H "Content-Type: application/json" -d "{\"name\":\"João Silva\",\"email\":\"joao@example.com\",\"phoneNumber\":\"11-98765-4321\",\"address\":\"Rua A, 123\"}"

curl -X POST http://localhost:8080/users -H "Content-Type: application/json" -d "{\"name\":\"Maria Santos\",\"email\":\"maria@example.com\",\"phoneNumber\":\"11-91234-5678\",\"address\":\"Av. B, 456\"}"

# Criar 3 produtos
curl -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Notebook Dell\",\"description\":\"Intel i7, 16GB\",\"price\":3500.00,\"stock\":10}"

curl -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Mouse Logitech\",\"description\":\"Wireless MX Master\",\"price\":350.00,\"stock\":50}"

curl -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Teclado Mecânico\",\"description\":\"RGB, Switch Blue\",\"price\":450.00,\"stock\":30}"
```

### 2. Verificar Dados Criados

```bash
curl http://localhost:8080/users
curl http://localhost:8080/products
```

### 3. Criar Pedidos

```bash
# João compra 2 notebooks
curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"userId\":1,\"productId\":1,\"quantity\":2}"

# Maria compra 3 mouses
curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"userId\":2,\"productId\":2,\"quantity\":3}"

# João compra 1 teclado
curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"userId\":1,\"productId\":3,\"quantity\":1}"
```

### 4. Verificar Pedidos

```bash
# Todos os pedidos
curl http://localhost:8080/orders

# Pedidos do João
curl http://localhost:8080/orders/user/1

# Pedidos da Maria
curl http://localhost:8080/orders/user/2
```

### 5. Verificar Estoque Atualizado

```bash
# Notebook deve ter 8 unidades (10 - 2)
curl http://localhost:8080/products/1

# Mouse deve ter 47 unidades (50 - 3)
curl http://localhost:8080/products/2

# Teclado deve ter 29 unidades (30 - 1)
curl http://localhost:8080/products/3
```

### 6. Atualizar Status dos Pedidos

```bash
# Confirmar pedido 1
curl -X PATCH "http://localhost:8080/orders/1/status?status=CONFIRMED"

# Enviar pedido 1
curl -X PATCH "http://localhost:8080/orders/1/status?status=SHIPPED"

# Entregar pedido 1
curl -X PATCH "http://localhost:8080/orders/1/status?status=DELIVERED"
```

### 7. Cancelar um Pedido (Testa Restauração de Estoque)

```bash
# Cancelar pedido 2
curl -X PATCH "http://localhost:8080/orders/2/status?status=CANCELLED"

# Verificar que o estoque foi restaurado
curl http://localhost:8080/products/2
# Mouse deve voltar para 50 unidades
```

---

## 🧪 Testes de Validação

### Teste 1: Pedido com Estoque Insuficiente

```bash
# Tentar comprar mais do que tem em estoque
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d "{
    \"userId\": 1,
    \"productId\": 1,
    \"quantity\": 100
  }"

# Deve retornar erro: "Insufficient stock"
```

### Teste 2: Pedido com Usuário Inexistente

```bash
# Tentar criar pedido com usuário que não existe
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d "{
    \"userId\": 999,
    \"productId\": 1,
    \"quantity\": 1
  }"

# Deve retornar erro: "User or Product not found"
```

### Teste 3: Pedido com Produto Inexistente

```bash
# Tentar criar pedido com produto que não existe
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d "{
    \"userId\": 1,
    \"productId\": 999,
    \"quantity\": 1
  }"

# Deve retornar erro: "User or Product not found"
```

### Teste 4: Email Duplicado

```bash
# Tentar criar usuário com email já existente
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d "{
    \"name\": \"Outro João\",
    \"email\": \"joao@example.com\"
  }"

# Deve retornar erro: "Email already exists"
```

---

## 📊 Monitoramento

### Verificar Serviços Registrados no Eureka

Abra no navegador:

```
http://localhost:8761
```

### Acessar Console H2 (Banco de Dados)

#### Product Service Database

```
http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:productdb
Username: sa
Password: (deixe em branco)
```

#### Order Service Database

```
http://localhost:8082/h2-console
JDBC URL: jdbc:h2:mem:orderdb
Username: sa
Password: (deixe em branco)
```

#### User Service Database

```
http://localhost:8083/h2-console
JDBC URL: jdbc:h2:mem:userdb
Username: sa
Password: (deixe em branco)
```

---

## 💡 Dicas

### Formatar JSON no Windows

Use PowerShell para formatar a saída:

```powershell
curl http://localhost:8080/products | ConvertFrom-Json | ConvertTo-Json
```

### Salvar Resposta em Arquivo

```bash
curl http://localhost:8080/products > products.json
```

### Ver Headers da Resposta

```bash
curl -i http://localhost:8080/products
```

### Verbose Mode (Debug)

```bash
curl -v http://localhost:8080/products
```

---

**Bons testes!** 🚀
