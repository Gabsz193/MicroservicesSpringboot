# 🚀 Guia de Início Rápido

## Pré-requisitos

Antes de começar, certifique-se de ter instalado:

- **Java 17** ou superior
- **Maven 3.6+**
- **curl** (para testar a API)

## Verificar Instalação

```bash
java -version
mvn -version
```

## Passo a Passo para Executar

### 1️⃣ Abrir 5 Terminais/Prompts de Comando

Você precisará de **5 janelas de terminal separadas**, uma para cada serviço.

### 2️⃣ Iniciar os Serviços na Ordem Correta

**IMPORTANTE:** Inicie os serviços nesta ordem específica!

#### Terminal 1 - Eureka Server (PRIMEIRO)

```bash
cd c:\Users\senaa\IdeaProjects\MicroservicesSpringboot
start-eureka.bat
```

⏳ **Aguarde** até ver a mensagem: "Started EurekaServerApplication"

#### Terminal 2 - Product Service

```bash
cd c:\Users\senaa\IdeaProjects\MicroservicesSpringboot
start-product-service.bat
```

#### Terminal 3 - User Service

```bash
cd c:\Users\senaa\IdeaProjects\MicroservicesSpringboot
start-user-service.bat
```

#### Terminal 4 - Order Service

```bash
cd c:\Users\senaa\IdeaProjects\MicroservicesSpringboot
start-order-service.bat
```

#### Terminal 5 - API Gateway (ÚLTIMO)

```bash
cd c:\Users\senaa\IdeaProjects\MicroservicesSpringboot
start-gateway.bat
```

### 3️⃣ Verificar se Todos os Serviços Estão Rodando

Abra seu navegador e acesse:

**Eureka Dashboard:** http://localhost:8761

Você deve ver 4 serviços registrados:

- ✅ PRODUCT-SERVICE
- ✅ USER-SERVICE
- ✅ ORDER-SERVICE
- ✅ API-GATEWAY

### 4️⃣ Testar a API

Abra um **novo terminal** e execute:

```bash
cd c:\Users\senaa\IdeaProjects\MicroservicesSpringboot
test-api.bat
```

Este script irá:

1. Criar usuários
2. Criar produtos
3. Criar pedidos
4. Listar dados
5. Atualizar status de pedidos

## 🎯 Testando Manualmente

### Criar um Usuário

```bash
curl -X POST http://localhost:8080/users -H "Content-Type: application/json" -d "{\"name\":\"João Silva\",\"email\":\"joao@example.com\"}"
```

### Criar um Produto

```bash
curl -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Notebook\",\"description\":\"Dell Inspiron\",\"price\":3500.00,\"stock\":10}"
```

### Criar um Pedido

```bash
curl -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "{\"userId\":1,\"productId\":1,\"quantity\":2}"
```

### Listar Produtos

```bash
curl http://localhost:8080/products
```

### Listar Pedidos de um Usuário

```bash
curl http://localhost:8080/orders/user/1
```

## 🔍 URLs Importantes

| Serviço          | URL                            | Porta |
| ---------------- | ------------------------------ | ----- |
| Eureka Dashboard | http://localhost:8761          | 8761  |
| API Gateway      | http://localhost:8080          | 8080  |
| Product Service  | http://localhost:8081/products | 8081  |
| Order Service    | http://localhost:8082/orders   | 8082  |
| User Service     | http://localhost:8083/users    | 8083  |

## ❓ Problemas Comuns

### Serviço não aparece no Eureka

- Aguarde 30-60 segundos após iniciar o serviço
- Verifique se o Eureka Server está rodando
- Verifique os logs do serviço

### Erro "Connection refused"

- Certifique-se de que o Eureka Server foi iniciado primeiro
- Aguarde o Eureka Server estar completamente inicializado

### Porta já em uso

- Verifique se não há outro processo usando as portas 8080, 8081, 8082, 8083, 8761
- Use `netstat -ano | findstr :<porta>` para verificar

## 🛑 Para Parar os Serviços

Pressione `Ctrl+C` em cada terminal para parar os serviços.

## 📚 Próximos Passos

Agora que você tem um sistema de microserviços funcionando, explore:

1. **Adicionar mais endpoints** aos serviços existentes
2. **Implementar Circuit Breaker** com Resilience4j
3. **Adicionar Config Server** para configuração centralizada
4. **Implementar Distributed Tracing** com Zipkin
5. **Adicionar autenticação** com Spring Security e JWT
6. **Containerizar** com Docker
7. **Adicionar mensageria** com RabbitMQ ou Kafka

## 🎓 Conceitos que Você Aprendeu

✅ **Service Discovery** - Eureka Server  
✅ **API Gateway** - Roteamento centralizado  
✅ **Inter-service Communication** - OpenFeign  
✅ **Load Balancing** - Automático via Eureka  
✅ **Microservices Architecture** - Serviços independentes  
✅ **RESTful APIs** - CRUD completo  
✅ **Spring Data JPA** - Persistência de dados

---

**Boa sorte com seus estudos de microserviços!** 🚀
