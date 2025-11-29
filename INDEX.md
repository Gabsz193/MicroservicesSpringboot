# 📚 Índice Geral da Documentação

Bem-vindo ao projeto de **Microserviços com Spring Boot**! Este é um guia completo para aprender sobre arquitetura de microserviços.

---

## 🚀 Começando

### 1. [README.md](README.md) - Visão Geral do Projeto

- Arquitetura completa do sistema
- Descrição de cada microserviço
- Tecnologias utilizadas
- Como executar o projeto
- Exemplos de uso básicos

### 2. [QUICKSTART.md](QUICKSTART.md) - Guia de Início Rápido

- **COMECE AQUI!** ⭐
- Pré-requisitos necessários
- Passo a passo para executar
- Ordem correta de inicialização
- URLs importantes
- Troubleshooting básico

---

## 📖 Documentação Técnica

### 3. [PROJECT-STRUCTURE.md](PROJECT-STRUCTURE.md) - Estrutura do Projeto

- Organização de diretórios
- Componentes principais
- Fluxo de comunicação
- Modelo de dados
- Tecnologias detalhadas

### 4. [API-EXAMPLES.md](API-EXAMPLES.md) - Exemplos de API

- Comandos curl para todos os endpoints
- Exemplos de criação de dados
- Fluxo completo de teste
- Testes de validação
- Acesso aos consoles H2

### 5. [CONCEPTS.md](CONCEPTS.md) - Conceitos de Microserviços

- O que são microserviços
- Service Discovery (Eureka)
- API Gateway
- Comunicação entre serviços (OpenFeign)
- Database per Service
- Padrões de comunicação
- Resiliência e Circuit Breaker
- Observabilidade
- Segurança
- Boas práticas

---

## 🎓 Guias Avançados

### 6. [MIGRATION-GUIDE.md](MIGRATION-GUIDE.md) - Migração de Monolito para Microserviços

- **RESPONDE SUA PERGUNTA!** ⭐
- Quando migrar de monolito para microserviços
- Estratégias de migração (Strangler Fig Pattern)
- Decomposição do banco de dados
- Como lidar com Foreign Keys
- Como fazer JOINs entre serviços
- Transações distribuídas (Saga Pattern)
- Padrões de migração
- Exemplo prático completo
- Desafios e soluções

### 7. [MONOLITH-VS-MICROSERVICES.md](MONOLITH-VS-MICROSERVICES.md) - Comparação Completa

- Monolito vs Microserviços
- Vantagens e desvantagens de cada
- Quando usar cada arquitetura
- Evolução típica de projetos
- Perguntas para tomar decisão
- Casos reais (Amazon, Netflix, Uber)
- Recomendações práticas

---

## 🛠️ Scripts Utilitários

### Scripts de Inicialização

- **start-eureka.bat** - Inicia o Eureka Server (porta 8761)
- **start-product-service.bat** - Inicia o Product Service (porta 8081)
- **start-user-service.bat** - Inicia o User Service (porta 8083)
- **start-order-service.bat** - Inicia o Order Service (porta 8082)
- **start-gateway.bat** - Inicia o API Gateway (porta 8080)

### Script de Teste

- **test-api.bat** - Executa testes automatizados completos

---

## 🎯 Microserviços Implementados

### 1. Eureka Server (Porta 8761)

- Service Registry
- Dashboard de monitoramento
- Health checks automáticos

### 2. API Gateway (Porta 8080)

- Ponto de entrada único
- Roteamento para serviços
- Load balancing

### 3. Product Service (Porta 8081)

- Gerenciamento de produtos
- CRUD completo
- Controle de estoque
- Banco de dados: H2 (productdb)

### 4. User Service (Porta 8083)

- Gerenciamento de usuários
- CRUD completo
- Validação de email único
- Banco de dados: H2 (userdb)

### 5. Order Service (Porta 8082)

- Gerenciamento de pedidos
- Comunicação com Product e User Services via Feign
- Atualização automática de estoque
- Controle de status de pedidos
- Banco de dados: H2 (orderdb)

---

## 📊 Fluxo de Aprendizado Recomendado

### Para Iniciantes:

1. **Leia:** [QUICKSTART.md](QUICKSTART.md)
2. **Execute:** Siga o passo a passo para rodar o projeto
3. **Teste:** Use [API-EXAMPLES.md](API-EXAMPLES.md) para testar
4. **Explore:** Acesse o Eureka Dashboard (http://localhost:8761)
5. **Entenda:** Leia [CONCEPTS.md](CONCEPTS.md)

### Para Intermediários:

1. **Revise:** [PROJECT-STRUCTURE.md](PROJECT-STRUCTURE.md)
2. **Compare:** [MONOLITH-VS-MICROSERVICES.md](MONOLITH-VS-MICROSERVICES.md)
3. **Modifique:** Adicione novos endpoints aos serviços
4. **Experimente:** Crie um novo microserviço

### Para Avançados:

1. **Estude:** [MIGRATION-GUIDE.md](MIGRATION-GUIDE.md)
2. **Implemente:** Circuit Breaker com Resilience4j
3. **Adicione:** Config Server
4. **Configure:** Distributed Tracing com Zipkin
5. **Containerize:** Docker e Kubernetes

---

## 🎓 Conceitos Cobertos

### Fundamentos

- ✅ Arquitetura de Microserviços
- ✅ Service Discovery
- ✅ API Gateway Pattern
- ✅ RESTful APIs
- ✅ Database per Service

### Comunicação

- ✅ Síncrona (HTTP/REST)
- ✅ OpenFeign Client
- ✅ Load Balancing
- ✅ Service-to-Service Communication

### Dados

- ✅ Spring Data JPA
- ✅ H2 Database
- ✅ Repository Pattern
- ✅ DTO Pattern

### Arquitetura

- ✅ Layered Architecture (Controller → Service → Repository)
- ✅ Bounded Contexts
- ✅ Domain-Driven Design (básico)

### Migração

- ✅ Strangler Fig Pattern
- ✅ Database Decomposition
- ✅ Saga Pattern
- ✅ API Composition

---

## 🚀 Próximos Passos

### Funcionalidades para Adicionar:

1. **Config Server**

   - Configuração centralizada
   - Refresh dinâmico

2. **Circuit Breaker**

   - Resilience4j
   - Fallback methods
   - Retry logic

3. **Distributed Tracing**

   - Zipkin
   - Spring Cloud Sleuth
   - Correlation IDs

4. **Security**

   - Spring Security
   - OAuth2/JWT
   - API Keys

5. **Mensageria**

   - RabbitMQ ou Kafka
   - Event-Driven Architecture
   - Async Communication

6. **Containerização**

   - Docker
   - Docker Compose
   - Kubernetes

7. **Monitoring**

   - Prometheus
   - Grafana
   - Spring Boot Actuator

8. **API Documentation**
   - Swagger/OpenAPI
   - API versioning

---

## 📝 Estrutura de Arquivos

```
MicroservicesSpringboot/
│
├── 📄 README.md                          # Visão geral
├── 📄 QUICKSTART.md                      # Início rápido ⭐
├── 📄 PROJECT-STRUCTURE.md               # Estrutura do projeto
├── 📄 API-EXAMPLES.md                    # Exemplos de API
├── 📄 CONCEPTS.md                        # Conceitos
├── 📄 MIGRATION-GUIDE.md                 # Migração de monolito ⭐
├── 📄 MONOLITH-VS-MICROSERVICES.md       # Comparação
├── 📄 INDEX.md                           # Este arquivo
│
├── 🚀 start-eureka.bat                   # Scripts de
├── 🚀 start-product-service.bat          # inicialização
├── 🚀 start-user-service.bat             # dos serviços
├── 🚀 start-order-service.bat
├── 🚀 start-gateway.bat
├── 🧪 test-api.bat                       # Testes
│
├── 📦 eureka-server/                     # Service Registry
├── 🌐 api-gateway/                       # API Gateway
├── 🛍️ product-service/                   # Product MS
├── 👤 user-service/                      # User MS
└── 📦 order-service/                     # Order MS
```

---

## 🔗 Links Rápidos

### Documentação

- [Começar Agora](QUICKSTART.md)
- [Migração de Monolito](MIGRATION-GUIDE.md)
- [Exemplos de API](API-EXAMPLES.md)
- [Conceitos](CONCEPTS.md)

### URLs do Sistema

- Eureka Dashboard: http://localhost:8761
- API Gateway: http://localhost:8080
- Product Service: http://localhost:8081
- Order Service: http://localhost:8082
- User Service: http://localhost:8083

### Recursos Externos

- [Spring Cloud](https://spring.io/projects/spring-cloud)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Microservices.io](https://microservices.io/)
- [Martin Fowler - Microservices](https://martinfowler.com/articles/microservices.html)

---

## ❓ FAQ - Perguntas Frequentes

### 1. Por onde começar?

**R:** Leia o [QUICKSTART.md](QUICKSTART.md) e execute o projeto.

### 2. Como transformar um monolito em microserviços?

**R:** Leia o [MIGRATION-GUIDE.md](MIGRATION-GUIDE.md) - tem um guia completo!

### 3. Quando devo usar microserviços?

**R:** Veja [MONOLITH-VS-MICROSERVICES.md](MONOLITH-VS-MICROSERVICES.md) para decidir.

### 4. Como testar a API?

**R:** Use os exemplos em [API-EXAMPLES.md](API-EXAMPLES.md).

### 5. O que é Service Discovery?

**R:** Explicado em detalhes em [CONCEPTS.md](CONCEPTS.md).

### 6. Como os serviços se comunicam?

**R:** Via OpenFeign (HTTP/REST) - veja [CONCEPTS.md](CONCEPTS.md).

### 7. Posso usar bancos de dados diferentes?

**R:** Sim! Cada serviço pode ter seu próprio tipo de BD.

### 8. Como lidar com transações distribuídas?

**R:** Saga Pattern - explicado em [MIGRATION-GUIDE.md](MIGRATION-GUIDE.md).

---

## 🎯 Objetivos de Aprendizado

Ao completar este projeto, você será capaz de:

- ✅ Entender arquitetura de microserviços
- ✅ Implementar Service Discovery com Eureka
- ✅ Configurar API Gateway
- ✅ Criar microserviços com Spring Boot
- ✅ Implementar comunicação entre serviços
- ✅ Gerenciar bancos de dados separados
- ✅ Migrar de monolito para microserviços
- ✅ Tomar decisões arquiteturais informadas
- ✅ Entender trade-offs de microserviços
- ✅ Aplicar padrões de microserviços

---

## 📚 Recursos Adicionais

### Livros Recomendados

- "Building Microservices" - Sam Newman
- "Microservices Patterns" - Chris Richardson
- "Spring Microservices in Action" - John Carnell
- "Monolith to Microservices" - Sam Newman

### Cursos Online

- Spring Academy - Microservices
- Udemy - Master Microservices with Spring Boot
- Pluralsight - Microservices Architecture

### Blogs e Artigos

- Martin Fowler - Microservices Resource Guide
- Netflix Tech Blog
- Uber Engineering Blog

---

## 🤝 Contribuindo

Este é um projeto educacional. Sinta-se livre para:

- Adicionar novos microserviços
- Implementar novos padrões
- Melhorar a documentação
- Criar exemplos adicionais

---

## 📄 Licença

Projeto educacional para aprendizado de microserviços com Spring Boot.

---

## 🎓 Conclusão

Este projeto fornece uma base sólida para entender microserviços. Use-o como:

- 📖 **Referência** - Consulte quando precisar
- 🛠️ **Base** - Expanda com novos recursos
- 🎓 **Aprendizado** - Experimente e modifique
- 💼 **Portfolio** - Demonstre suas habilidades

**Boa sorte na sua jornada de aprendizado de microserviços!** 🚀

---

**Última atualização:** 2025-11-29
