# 📁 Estrutura do Projeto

```
MicroservicesSpringboot/
│
├── 📄 README.md                    # Documentação principal do projeto
├── 📄 QUICKSTART.md                # Guia de início rápido
├── 📄 CONCEPTS.md                  # Conceitos de microserviços explicados
├── 📄 API-EXAMPLES.md              # Exemplos de uso da API
├── 📄 .gitignore                   # Arquivos ignorados pelo Git
│
├── 🚀 start-eureka.bat             # Script para iniciar Eureka Server
├── 🚀 start-product-service.bat    # Script para iniciar Product Service
├── 🚀 start-user-service.bat       # Script para iniciar User Service
├── 🚀 start-order-service.bat      # Script para iniciar Order Service
├── 🚀 start-gateway.bat            # Script para iniciar API Gateway
├── 🧪 test-api.bat                 # Script de testes automatizados
│
├── 📦 eureka-server/               # Service Registry (Porta 8761)
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/microservices/eureka/
│       │   │   └── EurekaServerApplication.java
│       │   └── resources/
│       │       └── application.properties
│       └── test/
│
├── 🌐 api-gateway/                 # API Gateway (Porta 8080)
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/microservices/gateway/
│       │   │   └── ApiGatewayApplication.java
│       │   └── resources/
│       │       └── application.properties
│       └── test/
│
├── 🛍️ product-service/             # Product Microservice (Porta 8081)
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/microservices/product/
│       │   │   ├── ProductServiceApplication.java
│       │   │   ├── controller/
│       │   │   │   └── ProductController.java
│       │   │   ├── service/
│       │   │   │   └── ProductService.java
│       │   │   ├── repository/
│       │   │   │   └── ProductRepository.java
│       │   │   └── model/
│       │   │       └── Product.java
│       │   └── resources/
│       │       └── application.properties
│       └── test/
│
├── 👤 user-service/                # User Microservice (Porta 8083)
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/microservices/user/
│       │   │   ├── UserServiceApplication.java
│       │   │   ├── controller/
│       │   │   │   └── UserController.java
│       │   │   ├── service/
│       │   │   │   └── UserService.java
│       │   │   ├── repository/
│       │   │   │   └── UserRepository.java
│       │   │   └── model/
│       │   │       └── User.java
│       │   └── resources/
│       │       └── application.properties
│       └── test/
│
└── 📦 order-service/               # Order Microservice (Porta 8082)
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/microservices/order/
        │   │   ├── OrderServiceApplication.java
        │   │   ├── controller/
        │   │   │   └── OrderController.java
        │   │   ├── service/
        │   │   │   └── OrderService.java
        │   │   ├── repository/
        │   │   │   └── OrderRepository.java
        │   │   ├── model/
        │   │   │   └── Order.java
        │   │   ├── dto/
        │   │   │   ├── ProductDTO.java
        │   │   │   ├── UserDTO.java
        │   │   │   └── OrderResponseDTO.java
        │   │   └── client/
        │   │       ├── ProductClient.java
        │   │       └── UserClient.java
        │   └── resources/
        │       └── application.properties
        └── test/
```

---

## 🎯 Componentes Principais

### 1. **Eureka Server** (Service Registry)

- **Porta:** 8761
- **Função:** Registro e descoberta de serviços
- **Tecnologia:** Spring Cloud Netflix Eureka
- **Dashboard:** http://localhost:8761

### 2. **API Gateway**

- **Porta:** 8080
- **Função:** Ponto de entrada único, roteamento
- **Tecnologia:** Spring Cloud Gateway
- **Rotas:**
  - `/products/**` → Product Service
  - `/orders/**` → Order Service
  - `/users/**` → User Service

### 3. **Product Service**

- **Porta:** 8081
- **Função:** Gerenciamento de produtos
- **Banco de Dados:** H2 (productdb)
- **Endpoints:** CRUD de produtos + busca + atualização de estoque

### 4. **User Service**

- **Porta:** 8083
- **Função:** Gerenciamento de usuários
- **Banco de Dados:** H2 (userdb)
- **Endpoints:** CRUD de usuários + busca por email

### 5. **Order Service**

- **Porta:** 8082
- **Função:** Gerenciamento de pedidos
- **Banco de Dados:** H2 (orderdb)
- **Comunicação:** Usa Feign para chamar Product e User Services
- **Endpoints:** CRUD de pedidos + listagem por usuário + atualização de status

---

## 🔗 Fluxo de Comunicação

### Exemplo: Criar um Pedido

```
1. Cliente
   ↓ POST /orders
2. API Gateway (8080)
   ↓ Roteia para order-service
3. Order Service (8082)
   ├─→ Feign Client → User Service (8083)
   │   └─→ Valida se usuário existe
   └─→ Feign Client → Product Service (8081)
       ├─→ Valida se produto existe
       ├─→ Verifica estoque
       └─→ Atualiza estoque
   ↓
4. Salva pedido no banco
   ↓
5. Retorna resposta com dados agregados
   (informações do usuário + produto + pedido)
```

---

## 📊 Tecnologias Utilizadas

| Componente        | Tecnologia           | Versão   |
| ----------------- | -------------------- | -------- |
| Framework         | Spring Boot          | 3.2.0    |
| Cloud             | Spring Cloud         | 2023.0.0 |
| Service Discovery | Netflix Eureka       | -        |
| API Gateway       | Spring Cloud Gateway | -        |
| HTTP Client       | OpenFeign            | -        |
| Persistência      | Spring Data JPA      | -        |
| Banco de Dados    | H2 Database          | -        |
| Build Tool        | Maven                | 3.6+     |
| Java              | OpenJDK              | 17+      |
| Lombok            | Lombok               | -        |

---

## 🗄️ Modelo de Dados

### Product (product-service)

```java
{
  "id": Long,
  "name": String,
  "description": String,
  "price": BigDecimal,
  "stock": Integer,
  "createdAt": Long
}
```

### User (user-service)

```java
{
  "id": Long,
  "name": String,
  "email": String (unique),
  "phoneNumber": String,
  "address": String,
  "createdAt": Long
}
```

### Order (order-service)

```java
{
  "id": Long,
  "userId": Long,
  "productId": Long,
  "quantity": Integer,
  "totalPrice": BigDecimal,
  "status": OrderStatus (PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED),
  "createdAt": Long
}
```

### OrderResponseDTO (resposta enriquecida)

```java
{
  "orderId": Long,
  "userId": Long,
  "userName": String,
  "userEmail": String,
  "productId": Long,
  "productName": String,
  "productPrice": BigDecimal,
  "quantity": Integer,
  "totalPrice": BigDecimal,
  "status": OrderStatus,
  "createdAt": Long
}
```

---

## 🎓 Conceitos Implementados

✅ **Microservices Architecture** - Serviços independentes e desacoplados  
✅ **Service Discovery** - Eureka Server para registro de serviços  
✅ **API Gateway Pattern** - Ponto único de entrada  
✅ **Client-Side Load Balancing** - Ribbon (integrado no Eureka)  
✅ **Inter-Service Communication** - OpenFeign para chamadas REST  
✅ **Database per Service** - Cada serviço tem seu próprio BD  
✅ **RESTful APIs** - Endpoints REST padronizados  
✅ **DTO Pattern** - Objetos de transferência de dados  
✅ **Repository Pattern** - Spring Data JPA  
✅ **Layered Architecture** - Controller → Service → Repository

---

## 📈 Escalabilidade

### Como Escalar

Cada serviço pode ser escalado independentemente:

```bash
# Iniciar segunda instância do Product Service na porta 8084
cd product-service
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8084
```

O Eureka automaticamente:

- ✅ Registra a nova instância
- ✅ Faz load balancing entre as instâncias
- ✅ Detecta se uma instância cai

---

## 🔍 Monitoramento e Debug

### Logs

Cada serviço gera logs no console mostrando:

- Requisições recebidas
- Chamadas para outros serviços
- Operações no banco de dados
- Erros e exceções

### Eureka Dashboard

- Visualize todos os serviços registrados
- Status de saúde de cada instância
- Número de instâncias por serviço

### H2 Console

- Acesse o banco de dados de cada serviço
- Execute queries SQL
- Visualize dados em tempo real

---

## 🚀 Próximas Melhorias

### Funcionalidades

- [ ] Paginação nas listagens
- [ ] Filtros avançados
- [ ] Validação de dados com Bean Validation
- [ ] Exception Handling global
- [ ] API Documentation com Swagger

### Infraestrutura

- [ ] Config Server para configuração centralizada
- [ ] Circuit Breaker com Resilience4j
- [ ] Distributed Tracing com Zipkin
- [ ] Containerização com Docker
- [ ] Orquestração com Kubernetes

### Segurança

- [ ] Autenticação com JWT
- [ ] Autorização baseada em roles
- [ ] HTTPS/TLS
- [ ] Rate Limiting

### Qualidade

- [ ] Testes Unitários
- [ ] Testes de Integração
- [ ] Testes End-to-End
- [ ] Code Coverage
- [ ] CI/CD Pipeline

---

**Estrutura criada para aprendizado de Microserviços com Spring Boot** 📚
