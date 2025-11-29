# 🛍️ E-commerce Microservices - Spring Boot

Sistema de e-commerce implementado com arquitetura de microserviços usando Spring Boot e Spring Cloud.

## 📋 Arquitetura

Este projeto demonstra uma arquitetura de microserviços completa com os seguintes componentes:

```
┌─────────────────┐
│   API Gateway   │ (Port 8080)
└────────┬────────┘
         │
    ┌────┴────┐
    │ Eureka  │ (Port 8761)
    │ Server  │
    └────┬────┘
         │
    ┌────┴──────────────────┐
    │                       │
┌───┴────┐  ┌──────┴───┐  ┌┴────────┐
│Product │  │  Order   │  │  User   │
│Service │  │ Service  │  │ Service │
│(8081)  │  │  (8082)  │  │ (8083)  │
└────────┘  └──────────┘  └─────────┘
```

## 📚 Documentação Completa

Este projeto inclui documentação abrangente sobre microserviços:

- **[INDEX.md](INDEX.md)** - Índice geral de toda documentação
- **[QUICKSTART.md](QUICKSTART.md)** - Guia de início rápido
- **[CONCEPTS.md](CONCEPTS.md)** - Conceitos de microserviços explicados
- **[MIGRATION-GUIDE.md](MIGRATION-GUIDE.md)** - Como migrar de monolito para microserviços ⭐
- **[MONOLITH-VS-MICROSERVICES.md](MONOLITH-VS-MICROSERVICES.md)** - Comparação completa
- **[API-EXAMPLES.md](API-EXAMPLES.md)** - Exemplos de uso da API
- **[PROJECT-STRUCTURE.md](PROJECT-STRUCTURE.md)** - Estrutura detalhada do projeto

## 🎯 Microserviços

### 1. **Eureka Server** (Service Registry)

- **Porta:** 8761
- **Função:** Registro e descoberta de serviços
- **URL:** http://localhost:8761

### 2. **API Gateway**

- **Porta:** 8080
- **Função:** Ponto de entrada único, roteamento de requisições
- **Rotas:**
  - `/products/**` → Product Service
  - `/orders/**` → Order Service
  - `/users/**` → User Service

### 3. **Product Service**

- **Porta:** 8081
- **Função:** Gerenciamento de produtos
- **Endpoints:**
  - `GET /products` - Lista todos os produtos
  - `GET /products/{id}` - Busca produto por ID
  - `POST /products` - Cria novo produto
  - `PUT /products/{id}` - Atualiza produto
  - `DELETE /products/{id}` - Remove produto

### 4. **Order Service**

- **Porta:** 8082
- **Função:** Gerenciamento de pedidos
- **Endpoints:**
  - `GET /orders` - Lista todos os pedidos
  - `GET /orders/{id}` - Busca pedido por ID
  - `POST /orders` - Cria novo pedido
  - `GET /orders/user/{userId}` - Lista pedidos de um usuário

### 5. **User Service**

- **Porta:** 8083
- **Função:** Gerenciamento de usuários
- **Endpoints:**
  - `GET /users` - Lista todos os usuários
  - `GET /users/{id}` - Busca usuário por ID
  - `POST /users` - Cria novo usuário
  - `PUT /users/{id}` - Atualiza usuário
  - `DELETE /users/{id}` - Remove usuário

## 🚀 Como Executar

### Pré-requisitos

- Java 17 ou superior
- Maven 3.6+

### Ordem de Inicialização

**IMPORTANTE:** Inicie os serviços nesta ordem:

1. **Eureka Server** (primeiro)

```bash
cd eureka-server
mvn spring-boot:run
```

Aguarde até ver: "Started EurekaServerApplication"

2. **Product Service**

```bash
cd product-service
mvn spring-boot:run
```

3. **Order Service**

```bash
cd order-service
mvn spring-boot:run
```

4. **User Service**

```bash
cd user-service
mvn spring-boot:run
```

5. **API Gateway** (último)

```bash
cd api-gateway
mvn spring-boot:run
```

### Verificação

1. Acesse o Eureka Dashboard: http://localhost:8761

   - Você deve ver todos os serviços registrados

2. Teste via API Gateway: http://localhost:8080

## 📝 Exemplos de Uso

### Criar um Usuário

```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "João Silva",
    "email": "joao@example.com"
  }'
```

### Criar um Produto

```bash
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Notebook",
    "description": "Notebook Dell Inspiron",
    "price": 3500.00,
    "stock": 10
  }'
```

### Criar um Pedido

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productId": 1,
    "quantity": 2
  }'
```

### Listar Produtos

```bash
curl http://localhost:8080/products
```

### Listar Pedidos de um Usuário

```bash
curl http://localhost:8080/orders/user/1
```

## 🔧 Tecnologias Utilizadas

- **Spring Boot 3.2.0**
- **Spring Cloud 2023.0.0**
- **Spring Cloud Netflix Eureka** - Service Discovery
- **Spring Cloud Gateway** - API Gateway
- **Spring Data JPA** - Persistência
- **H2 Database** - Banco de dados em memória
- **OpenFeign** - Comunicação entre microserviços
- **Lombok** - Redução de boilerplate
- **Maven** - Gerenciamento de dependências

## 📚 Conceitos Demonstrados

### 1. **Service Discovery**

- Registro automático de serviços no Eureka
- Descoberta dinâmica de serviços
- Health checks automáticos

### 2. **API Gateway**

- Roteamento centralizado
- Load balancing automático
- Ponto único de entrada

### 3. **Comunicação entre Microserviços**

- OpenFeign para chamadas REST
- Circuit Breaker (preparado para implementação)
- Tratamento de erros distribuídos

### 4. **Independência de Serviços**

- Cada serviço tem seu próprio banco de dados
- Deploy independente
- Escalabilidade horizontal

## 🎓 Próximos Passos

Para expandir este projeto, você pode adicionar:

1. **Config Server** - Configuração centralizada
2. **Circuit Breaker (Resilience4j)** - Tolerância a falhas
3. **Distributed Tracing (Zipkin)** - Rastreamento de requisições
4. **Message Broker (RabbitMQ/Kafka)** - Comunicação assíncrona
5. **Security (OAuth2/JWT)** - Autenticação e autorização
6. **Docker & Kubernetes** - Containerização e orquestração
7. **Monitoring (Prometheus/Grafana)** - Métricas e monitoramento

## 📖 Estrutura do Projeto

```
MicroservicesSpringboot/
├── eureka-server/          # Service Registry
├── api-gateway/            # API Gateway
├── product-service/        # Serviço de Produtos
├── order-service/          # Serviço de Pedidos
├── user-service/           # Serviço de Usuários
└── README.md
```

## 🐛 Troubleshooting

### Serviço não aparece no Eureka

- Verifique se o Eureka Server está rodando
- Aguarde 30-60 segundos para registro
- Verifique logs do serviço

### Erro ao chamar serviço via Gateway

- Confirme que todos os serviços estão registrados no Eureka
- Verifique se as rotas estão configuradas corretamente
- Teste diretamente o serviço (sem gateway)

### Porta já em uso

- Altere a porta no `application.properties` do serviço
- Ou finalize o processo que está usando a porta

## 📄 Licença

Este é um projeto educacional para aprendizado de microserviços com Spring Boot.

---

**Desenvolvido para aprendizado de Microserviços com Spring Boot** 🚀
