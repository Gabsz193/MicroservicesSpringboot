# 📖 Conceitos de Microserviços - Guia Educacional

Este documento explica os principais conceitos de microserviços implementados neste projeto.

## 🏗️ Arquitetura de Microserviços

### O que são Microserviços?

Microserviços são uma abordagem arquitetural onde uma aplicação é construída como um conjunto de **serviços pequenos e independentes**, cada um executando em seu próprio processo e se comunicando através de APIs leves (geralmente HTTP/REST).

### Vantagens

✅ **Escalabilidade Independente** - Cada serviço pode ser escalado separadamente  
✅ **Desenvolvimento Paralelo** - Times diferentes podem trabalhar em serviços diferentes  
✅ **Tecnologias Diversas** - Cada serviço pode usar a tecnologia mais adequada  
✅ **Resiliência** - Falha em um serviço não derruba todo o sistema  
✅ **Deploy Independente** - Atualizar um serviço sem afetar outros

### Desafios

⚠️ **Complexidade Distribuída** - Mais componentes para gerenciar  
⚠️ **Comunicação entre Serviços** - Latência de rede  
⚠️ **Consistência de Dados** - Transações distribuídas são complexas  
⚠️ **Testes** - Testar interações entre serviços é mais difícil  
⚠️ **Monitoramento** - Precisa rastrear múltiplos serviços

---

## 🔍 Service Discovery (Eureka)

### O que é?

Service Discovery é um padrão onde os serviços se **registram automaticamente** em um servidor central (Eureka) e podem **descobrir outros serviços** dinamicamente.

### Como Funciona?

1. **Registro**: Quando um serviço inicia, ele se registra no Eureka Server
2. **Heartbeat**: O serviço envia sinais periódicos para o Eureka
3. **Descoberta**: Outros serviços consultam o Eureka para encontrar serviços disponíveis
4. **Load Balancing**: Eureka fornece informações sobre todas as instâncias disponíveis

### Benefícios

- ✅ Não precisa hardcoded IPs/portas
- ✅ Suporta múltiplas instâncias do mesmo serviço
- ✅ Detecta automaticamente serviços que caem
- ✅ Facilita escalabilidade horizontal

### Configuração no Projeto

```properties
# Eureka Client (nos serviços)
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
eureka.instance.prefer-ip-address=true
```

---

## 🌐 API Gateway

### O que é?

API Gateway é um **ponto de entrada único** para todos os clientes. Ele roteia requisições para os serviços apropriados.

### Responsabilidades

1. **Roteamento** - Direciona requisições para o serviço correto
2. **Load Balancing** - Distribui carga entre instâncias
3. **Autenticação/Autorização** - Ponto central de segurança
4. **Rate Limiting** - Controle de taxa de requisições
5. **Logging/Monitoring** - Rastreamento centralizado

### Padrão de Roteamento

```
Cliente → API Gateway → Serviço Específico
```

### Configuração no Projeto

```properties
# Rota para Product Service
spring.cloud.gateway.routes[0].id=product-service
spring.cloud.gateway.routes[0].uri=lb://product-service
spring.cloud.gateway.routes[0].predicates[0]=Path=/products/**
```

O prefixo `lb://` indica **load balancing** via Eureka.

---

## 🔗 Comunicação entre Microserviços

### OpenFeign

OpenFeign é um **cliente HTTP declarativo** que simplifica chamadas entre serviços.

### Como Funciona?

1. Você define uma **interface** com anotações
2. Feign cria a **implementação automaticamente**
3. Usa **Eureka** para descobrir o serviço
4. Faz **load balancing** automaticamente

### Exemplo no Projeto

```java
@FeignClient(name = "product-service")
public interface ProductClient {
    @GetMapping("/products/{id}")
    ProductDTO getProductById(@PathVariable("id") Long id);
}
```

### Vantagens

- ✅ Código limpo e declarativo
- ✅ Integração com Eureka
- ✅ Load balancing automático
- ✅ Tratamento de erros
- ✅ Retry automático (configurável)

---

## 💾 Database per Service

### Princípio

Cada microserviço tem seu **próprio banco de dados**. Serviços não compartilham bancos de dados.

### Por quê?

- ✅ **Independência** - Mudanças no schema não afetam outros serviços
- ✅ **Escalabilidade** - Cada banco pode ser escalado independentemente
- ✅ **Tecnologia** - Cada serviço pode usar o BD mais adequado (SQL, NoSQL, etc.)
- ✅ **Isolamento** - Falhas em um BD não afetam outros

### No Projeto

```
product-service → productdb (H2)
order-service   → orderdb (H2)
user-service    → userdb (H2)
```

### Desafio: Consistência de Dados

Como manter consistência quando dados estão em BDs diferentes?

**Soluções:**

1. **Saga Pattern** - Transações distribuídas com compensação
2. **Event Sourcing** - Eventos para sincronização
3. **CQRS** - Separação de leitura e escrita
4. **Eventual Consistency** - Aceitar inconsistência temporária

---

## 🔄 Padrões de Comunicação

### 1. Síncrona (REST/HTTP)

**Usado neste projeto com OpenFeign**

```
Order Service → (HTTP) → Product Service
```

**Vantagens:**

- ✅ Simples de implementar
- ✅ Resposta imediata

**Desvantagens:**

- ⚠️ Acoplamento temporal (ambos devem estar disponíveis)
- ⚠️ Latência acumulada

### 2. Assíncrona (Mensageria)

**Não implementado, mas recomendado para produção**

```
Order Service → (Message) → Queue → Product Service
```

**Tecnologias:** RabbitMQ, Apache Kafka, AWS SQS

**Vantagens:**

- ✅ Desacoplamento
- ✅ Resiliência
- ✅ Processamento em lote

---

## 🛡️ Resiliência

### Circuit Breaker

**Não implementado neste projeto, mas essencial para produção**

Previne cascata de falhas quando um serviço está indisponível.

**Estados:**

1. **Closed** - Tudo funcionando normalmente
2. **Open** - Muitas falhas, bloqueia requisições
3. **Half-Open** - Testa se o serviço voltou

**Biblioteca:** Resilience4j

### Retry

Tenta novamente em caso de falha temporária.

### Timeout

Define tempo máximo de espera por resposta.

### Fallback

Resposta alternativa quando serviço está indisponível.

---

## 📊 Observabilidade

### Logs Distribuídos

**Desafio:** Como rastrear uma requisição que passa por múltiplos serviços?

**Solução:** Distributed Tracing

**Ferramentas:**

- **Zipkin** - Rastreamento de requisições
- **Sleuth** - Adiciona IDs de correlação
- **ELK Stack** - Elasticsearch, Logstash, Kibana

### Métricas

**Ferramentas:**

- **Prometheus** - Coleta de métricas
- **Grafana** - Visualização de métricas
- **Spring Boot Actuator** - Endpoints de métricas

---

## 🔐 Segurança

### Autenticação e Autorização

**Padrões comuns:**

1. **API Gateway Authentication**

   - Gateway valida token
   - Passa informações para serviços

2. **OAuth2/JWT**

   - Token JWT contém claims
   - Serviços validam token

3. **mTLS (Mutual TLS)**
   - Certificados para comunicação entre serviços

### Service-to-Service Security

**Opções:**

- API Keys
- JWT Tokens
- mTLS
- Service Mesh (Istio)

---

## 📦 Deployment

### Containerização (Docker)

Cada microserviço em um container:

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/product-service.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

### Orquestração (Kubernetes)

Gerencia containers em produção:

- **Pods** - Containers
- **Services** - Descoberta de serviços
- **Deployments** - Gerenciamento de versões
- **ConfigMaps** - Configurações
- **Secrets** - Dados sensíveis

---

## 🎯 Boas Práticas

### 1. Design

✅ **Single Responsibility** - Cada serviço faz uma coisa bem  
✅ **Domain-Driven Design** - Serviços baseados em domínios de negócio  
✅ **API First** - Defina contratos antes de implementar

### 2. Desenvolvimento

✅ **Versionamento de API** - `/v1/products`, `/v2/products`  
✅ **Health Checks** - Endpoints para verificar saúde do serviço  
✅ **Graceful Shutdown** - Finalizar requisições antes de parar

### 3. Operação

✅ **Monitoring** - Métricas e alertas  
✅ **Logging** - Logs estruturados e centralizados  
✅ **CI/CD** - Pipeline automatizado  
✅ **Blue-Green Deployment** - Deploy sem downtime

---

## 🚀 Evolução do Projeto

### Próximos Passos Sugeridos

1. **Config Server** - Configuração centralizada
2. **Circuit Breaker** - Resilience4j
3. **Distributed Tracing** - Zipkin + Sleuth
4. **Message Broker** - RabbitMQ ou Kafka
5. **Security** - Spring Security + OAuth2/JWT
6. **Docker** - Containerização
7. **Kubernetes** - Orquestração
8. **Monitoring** - Prometheus + Grafana
9. **API Documentation** - Swagger/OpenAPI
10. **Integration Tests** - Testcontainers

---

## 📚 Recursos para Aprender Mais

### Livros

- "Building Microservices" - Sam Newman
- "Microservices Patterns" - Chris Richardson
- "Spring Microservices in Action" - John Carnell

### Cursos

- Spring Academy
- Udemy - Microservices with Spring Boot
- Pluralsight - Microservices Architecture

### Documentação

- [Spring Cloud](https://spring.io/projects/spring-cloud)
- [Netflix OSS](https://netflix.github.io/)
- [Microservices.io](https://microservices.io/)

---

**Desenvolvido para aprendizado de Microserviços com Spring Boot** 🎓
