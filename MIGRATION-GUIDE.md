# 🔄 Migração de Monolito para Microserviços

## 📋 Índice

1. [Visão Geral](#visão-geral)
2. [Quando Migrar?](#quando-migrar)
3. [Estratégias de Migração](#estratégias-de-migração)
4. [Decomposição do Banco de Dados](#decomposição-do-banco-de-dados)
5. [Padrões de Migração](#padrões-de-migração)
6. [Exemplo Prático](#exemplo-prático)
7. [Desafios e Soluções](#desafios-e-soluções)

---

## 🎯 Visão Geral

### Sim, você PODE transformar um monolito em microserviços!

Mas é importante entender que:

- ✅ É um processo **gradual**, não instantâneo
- ✅ Requer **planejamento cuidadoso**
- ✅ Nem sempre é a **melhor solução**
- ✅ Pode levar **meses ou anos** dependendo do tamanho

### Cenário Típico: Monolito com Um Banco de Dados

```
┌─────────────────────────────────────┐
│      APLICAÇÃO MONOLÍTICA           │
│                                     │
│  ┌──────────┐  ┌──────────┐       │
│  │ Usuários │  │ Produtos │       │
│  └──────────┘  └──────────┘       │
│  ┌──────────┐  ┌──────────┐       │
│  │ Pedidos  │  │ Estoque  │       │
│  └──────────┘  └──────────┘       │
└─────────────┬───────────────────────┘
              │
              ▼
    ┌─────────────────────┐
    │   BANCO DE DADOS    │
    │                     │
    │  users              │
    │  products           │
    │  orders             │
    │  inventory          │
    └─────────────────────┘
```

---

## 🤔 Quando Migrar?

### ✅ Sinais de que você DEVE considerar microserviços:

1. **Escalabilidade Limitada**

   - Partes do sistema precisam escalar independentemente
   - Exemplo: Black Friday sobrecarrega módulo de pedidos, mas não de usuários

2. **Times Grandes**

   - Múltiplos times trabalhando no mesmo código causam conflitos
   - Deploy coordenado é difícil

3. **Ciclos de Deploy Lentos**

   - Mudança pequena requer deploy de toda aplicação
   - Testes demoram muito

4. **Tecnologias Diferentes**

   - Partes do sistema se beneficiariam de outras tecnologias
   - Exemplo: Busca com Elasticsearch, Cache com Redis

5. **Manutenção Difícil**
   - Código muito acoplado
   - Mudanças em um módulo quebram outros

### ❌ Quando NÃO migrar:

1. **Aplicação Pequena** - Overhead não compensa
2. **Time Pequeno** - Complexidade operacional é muito alta
3. **Domínio Simples** - Não há necessidade de separação
4. **Startup/MVP** - Foco deve ser em validar produto, não arquitetura
5. **Sem Problemas** - "If it ain't broke, don't fix it"

---

## 🛠️ Estratégias de Migração

### 1. Strangler Fig Pattern (Recomendado) 🌿

**Conceito:** Criar novos microserviços que gradualmente "estrangulam" o monolito.

```
FASE 1: Monolito Original
┌─────────────────────┐
│     MONOLITO        │
│  Users | Products   │
│  Orders | Inventory │
└─────────────────────┘

FASE 2: Extrair Primeiro Serviço
┌─────────────────────┐     ┌──────────────┐
│     MONOLITO        │     │   USER       │
│  Products           │ ←→  │   SERVICE    │
│  Orders | Inventory │     │  (novo)      │
└─────────────────────┘     └──────────────┘

FASE 3: Extrair Mais Serviços
┌─────────────────────┐     ┌──────────────┐
│     MONOLITO        │     │   USER       │
│  Orders | Inventory │ ←→  │   SERVICE    │
└─────────────────────┘     └──────────────┘
                            ┌──────────────┐
                            │   PRODUCT    │
                            │   SERVICE    │
                            └──────────────┘

FASE 4: Monolito Completamente Decomposto
┌──────────────┐  ┌──────────────┐
│   USER       │  │   PRODUCT    │
│   SERVICE    │  │   SERVICE    │
└──────────────┘  └──────────────┘
┌──────────────┐  ┌──────────────┐
│   ORDER      │  │   INVENTORY  │
│   SERVICE    │  │   SERVICE    │
└──────────────┘  └──────────────┘
```

**Vantagens:**

- ✅ Migração gradual e segura
- ✅ Rollback fácil se algo der errado
- ✅ Valor de negócio contínuo
- ✅ Aprendizado incremental

**Como Implementar:**

1. Identifique um módulo de baixo risco para começar
2. Crie o novo microserviço
3. Use API Gateway para rotear requisições
4. Gradualmente migre funcionalidades
5. Quando completo, remova código do monolito

### 2. Big Bang (NÃO Recomendado) 💥

**Conceito:** Reescrever tudo de uma vez.

**Por que evitar:**

- ❌ Alto risco
- ❌ Sem valor de negócio durante meses
- ❌ Difícil estimar tempo
- ❌ Pode falhar completamente

**Quando considerar:**

- Sistema muito pequeno
- Reescrita completa é necessária de qualquer forma
- Time experiente e tempo disponível

### 3. Hybrid Approach (Intermediário)

**Conceito:** Monolito e microserviços coexistem permanentemente.

```
┌─────────────────────┐
│   CORE MONOLITO     │  ← Funcionalidades estáveis
│   (Users, Auth)     │
└─────────────────────┘
         ↕
┌──────────────┐  ┌──────────────┐
│   NEW        │  │   ANALYTICS  │  ← Novos serviços
│   FEATURES   │  │   SERVICE    │
└──────────────┘  └──────────────┘
```

---

## 💾 Decomposição do Banco de Dados

### O Maior Desafio da Migração! 🎯

#### Cenário Inicial: Banco de Dados Monolítico

```sql
-- Banco de Dados Único
DATABASE ecommerce

TABLE users (
    id, name, email, password
)

TABLE products (
    id, name, price, stock
)

TABLE orders (
    id, user_id, product_id, quantity, total
    FOREIGN KEY (user_id) REFERENCES users(id)
    FOREIGN KEY (product_id) REFERENCES products(id)
)
```

**Problemas:**

- ❌ Foreign Keys entre tabelas de diferentes domínios
- ❌ Joins complexos
- ❌ Transações ACID entre múltiplas tabelas
- ❌ Acoplamento forte

---

### Estratégia 1: Database per Service (Ideal)

Cada microserviço tem seu próprio banco de dados.

```
┌──────────────┐     ┌──────────────┐
│ USER SERVICE │     │   userdb     │
│              │ ──→ │  users       │
└──────────────┘     └──────────────┘

┌──────────────┐     ┌──────────────┐
│PRODUCT SVC   │     │  productdb   │
│              │ ──→ │  products    │
└──────────────┘     └──────────────┘

┌──────────────┐     ┌──────────────┐
│ ORDER SERVICE│     │   orderdb    │
│              │ ──→ │  orders      │
└──────────────┘     └──────────────┘
```

**Como Migrar:**

#### Passo 1: Identificar Bounded Contexts

Agrupe tabelas por domínio de negócio:

- **User Context:** users, user_profiles, user_preferences
- **Product Context:** products, categories, inventory
- **Order Context:** orders, order_items, payments

#### Passo 2: Quebrar Foreign Keys

**Antes:**

```sql
CREATE TABLE orders (
    id BIGINT PRIMARY KEY,
    user_id BIGINT,
    product_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);
```

**Depois:**

```sql
-- No Order Service Database
CREATE TABLE orders (
    id BIGINT PRIMARY KEY,
    user_id BIGINT,      -- Apenas ID, sem FK
    product_id BIGINT,   -- Apenas ID, sem FK
    quantity INT,
    total_price DECIMAL
);
```

**Validação agora é feita via API:**

```java
// Order Service
public Order createOrder(Order order) {
    // Valida via chamada HTTP
    User user = userClient.getUserById(order.getUserId());
    Product product = productClient.getProductById(order.getProductId());

    if (user == null || product == null) {
        throw new ValidationException("Invalid user or product");
    }

    return orderRepository.save(order);
}
```

#### Passo 3: Lidar com Joins

**Problema:** Como fazer JOIN entre tabelas de diferentes BDs?

**Antes (Monolito):**

```sql
SELECT o.id, o.quantity, u.name, p.name, p.price
FROM orders o
JOIN users u ON o.user_id = u.id
JOIN products p ON o.product_id = p.id
WHERE u.id = 1;
```

**Depois (Microserviços):**

**Opção A: API Composition (usado neste projeto)**

```java
public OrderResponseDTO getOrderDetails(Long orderId) {
    Order order = orderRepository.findById(orderId);

    // Chamadas separadas
    User user = userClient.getUserById(order.getUserId());
    Product product = productClient.getProductById(order.getProductId());

    // Compor resposta
    return new OrderResponseDTO(
        order.getId(),
        user.getName(),
        product.getName(),
        order.getQuantity()
    );
}
```

**Opção B: CQRS (Command Query Responsibility Segregation)**

```
┌──────────────┐
│ ORDER SVC    │ ──→ Publica evento: "OrderCreated"
└──────────────┘
                     ↓
              ┌──────────────┐
              │ READ MODEL   │ ← Escuta eventos e mantém
              │ (denormalized)│   dados denormalizados
              └──────────────┘
```

**Opção C: Data Replication**

```
┌──────────────┐     ┌──────────────┐
│ USER SERVICE │     │   userdb     │
│              │ ──→ │  users       │
└──────────────┘     └──────────────┘
                            │
                            │ Replica
                            ↓
┌──────────────┐     ┌──────────────┐
│ ORDER SERVICE│     │   orderdb    │
│              │ ──→ │  orders      │
│              │     │  users_cache │ ← Cópia
└──────────────┘     └──────────────┘
```

#### Passo 4: Transações Distribuídas

**Problema:** Como garantir consistência sem transações ACID?

**Antes (Monolito):**

```java
@Transactional
public void createOrder(Order order) {
    orderRepository.save(order);
    productRepository.updateStock(order.getProductId(), -order.getQuantity());
    paymentRepository.createPayment(order.getId());
    // Tudo ou nada - ACID
}
```

**Depois (Microserviços):**

**Saga Pattern - Coreografia**

```
1. Order Service: Cria pedido (status: PENDING)
   ↓ Publica: OrderCreated

2. Product Service: Escuta evento
   → Reduz estoque
   ↓ Publica: StockReduced

3. Payment Service: Escuta evento
   → Processa pagamento
   ↓ Publica: PaymentProcessed

4. Order Service: Escuta evento
   → Atualiza status: CONFIRMED

SE FALHAR:
- Eventos de compensação revertem mudanças
- PaymentFailed → RestoreStock → CancelOrder
```

**Saga Pattern - Orquestração**

```java
public class OrderSaga {
    public void execute(Order order) {
        try {
            // 1. Criar pedido
            orderService.createOrder(order);

            // 2. Reduzir estoque
            productService.reduceStock(order.getProductId(), order.getQuantity());

            // 3. Processar pagamento
            paymentService.processPayment(order);

            // 4. Confirmar pedido
            orderService.confirmOrder(order.getId());

        } catch (Exception e) {
            // Compensação
            compensate(order);
        }
    }

    private void compensate(Order order) {
        paymentService.refund(order);
        productService.restoreStock(order.getProductId(), order.getQuantity());
        orderService.cancelOrder(order.getId());
    }
}
```

---

### Estratégia 2: Shared Database (Temporário)

Durante a migração, serviços podem compartilhar o BD temporariamente.

```
┌──────────────┐
│ USER SERVICE │ ──┐
└──────────────┘   │
                   ├──→ ┌──────────────┐
┌──────────────┐   │    │  SHARED DB   │
│PRODUCT SVC   │ ──┤    │  (monolito)  │
└──────────────┘   │    └──────────────┘
                   │
┌──────────────┐   │
│ ORDER SERVICE│ ──┘
└──────────────┘
```

**Vantagens:**

- ✅ Migração mais rápida
- ✅ Mantém FKs e transações
- ✅ Menos mudanças iniciais

**Desvantagens:**

- ❌ Ainda acoplado
- ❌ Não é verdadeiro microserviço
- ❌ Deve ser temporário

---

## 🎯 Padrões de Migração

### 1. Branch by Abstraction

Criar abstração que permite trocar implementação gradualmente.

```java
// Interface abstrata
public interface UserRepository {
    User findById(Long id);
}

// Implementação antiga (monolito)
public class MonolithUserRepository implements UserRepository {
    // Acessa BD monolítico
}

// Implementação nova (microserviço)
public class MicroserviceUserRepository implements UserRepository {
    // Chama User Service via HTTP
}

// Código usa interface
@Service
public class OrderService {
    private final UserRepository userRepository;

    // Pode trocar implementação via configuração
}
```

### 2. Parallel Run

Executar ambas implementações e comparar resultados.

```java
public Order createOrder(Order order) {
    // Executa no monolito
    Order monolithResult = monolithOrderService.create(order);

    // Executa no microserviço
    Order microserviceResult = microserviceOrderService.create(order);

    // Compara resultados
    if (!monolithResult.equals(microserviceResult)) {
        log.error("Discrepancy detected!");
    }

    // Retorna resultado do monolito (ainda é fonte da verdade)
    return monolithResult;
}
```

### 3. Dark Launch

Novo serviço recebe tráfego real mas não afeta usuários.

```java
public Order createOrder(Order order) {
    // Produção (monolito)
    Order result = monolithOrderService.create(order);

    // Dark launch (microserviço) - assíncrono
    CompletableFuture.runAsync(() -> {
        try {
            microserviceOrderService.create(order);
        } catch (Exception e) {
            log.error("Dark launch failed", e);
            // Não afeta usuário
        }
    });

    return result;
}
```

---

## 📝 Exemplo Prático: E-commerce Monolítico

### Sistema Original

```java
// MONOLITO - Tudo em uma aplicação

@Entity
public class User {
    @Id private Long id;
    private String name;
    private String email;
}

@Entity
public class Product {
    @Id private Long id;
    private String name;
    private BigDecimal price;
    private Integer stock;
}

@Entity
public class Order {
    @Id private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;  // FK no BD

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;  // FK no BD

    private Integer quantity;
}

@Service
public class OrderService {
    @Transactional
    public Order createOrder(Long userId, Long productId, int quantity) {
        User user = userRepository.findById(userId);
        Product product = productRepository.findById(productId);

        // Tudo na mesma transação
        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(quantity);

        return orderRepository.save(order);
    }
}
```

### Migração Passo a Passo

#### FASE 1: Extrair User Service

```java
// USER SERVICE (novo microserviço)
@Entity
public class User {
    @Id private Long id;
    private String name;
    private String email;
}

@RestController
public class UserController {
    @GetMapping("/users/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }
}

// MONOLITO (modificado)
@Service
public class OrderService {
    @Autowired
    private UserClient userClient;  // Feign client

    @Transactional
    public Order createOrder(Long userId, Long productId, int quantity) {
        // Agora chama via HTTP
        User user = userClient.getUserById(userId);

        Product product = productRepository.findById(productId);
        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        Order order = new Order();
        order.setUserId(userId);  // Apenas ID, não objeto
        order.setProduct(product);
        order.setQuantity(quantity);

        return orderRepository.save(order);
    }
}
```

#### FASE 2: Extrair Product Service

```java
// PRODUCT SERVICE (novo microserviço)
@Entity
public class Product {
    @Id private Long id;
    private String name;
    private BigDecimal price;
    private Integer stock;
}

@RestController
public class ProductController {
    @PutMapping("/products/{id}/stock")
    public void updateStock(@PathVariable Long id, @RequestParam int quantity) {
        productService.updateStock(id, quantity);
    }
}

// MONOLITO (agora só Order)
@Service
public class OrderService {
    @Autowired
    private UserClient userClient;
    @Autowired
    private ProductClient productClient;

    public Order createOrder(Long userId, Long productId, int quantity) {
        // Validações via HTTP
        User user = userClient.getUserById(userId);
        Product product = productClient.getProductById(productId);

        if (product.getStock() < quantity) {
            throw new InsufficientStockException();
        }

        // Atualiza estoque via HTTP
        productClient.updateStock(productId, -quantity);

        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setQuantity(quantity);

        return orderRepository.save(order);
    }
}
```

#### FASE 3: Extrair Order Service

Agora o monolito está completamente decomposto!

---

## ⚠️ Desafios e Soluções

### 1. Consistência de Dados

**Desafio:** Sem transações ACID distribuídas  
**Solução:**

- Saga Pattern
- Event Sourcing
- Eventual Consistency

### 2. Latência

**Desafio:** Chamadas HTTP são mais lentas que chamadas locais  
**Solução:**

- Cache (Redis)
- Data Replication
- CQRS com read models

### 3. Debugging

**Desafio:** Rastrear requisições entre múltiplos serviços  
**Solução:**

- Distributed Tracing (Zipkin, Jaeger)
- Correlation IDs
- Centralized Logging (ELK)

### 4. Testes

**Desafio:** Testar interações entre serviços  
**Solução:**

- Contract Testing (Pact)
- Integration Tests
- Consumer-Driven Contracts

### 5. Deployment

**Desafio:** Coordenar deploy de múltiplos serviços  
**Solução:**

- CI/CD Pipeline
- Blue-Green Deployment
- Feature Flags

---

## 🎓 Recomendações

### Ordem de Migração (do mais fácil para o mais difícil)

1. **Serviços de Leitura** (read-only)

   - Baixo risco
   - Sem transações complexas
   - Exemplo: Relatórios, Analytics

2. **Serviços Periféricos**

   - Pouco acoplamento
   - Exemplo: Notificações, Email

3. **Serviços de Negócio**

   - Domínios bem definidos
   - Exemplo: Catálogo de Produtos

4. **Serviços Core**
   - Alto acoplamento
   - Exemplo: Pedidos, Pagamentos

### Checklist de Migração

- [ ] Identificar bounded contexts
- [ ] Mapear dependências entre módulos
- [ ] Definir APIs entre serviços
- [ ] Criar testes de integração
- [ ] Implementar observabilidade (logs, métricas)
- [ ] Planejar estratégia de dados
- [ ] Configurar CI/CD
- [ ] Treinar time
- [ ] Migrar gradualmente
- [ ] Monitorar e ajustar

---

## 📚 Recursos

- **Livro:** "Monolith to Microservices" - Sam Newman
- **Padrão:** Strangler Fig Pattern - Martin Fowler
- **Curso:** Microservices Migration - Udemy
- **Ferramenta:** Mono2Micro (IBM) - Análise automática de monolitos

---

**A migração é uma jornada, não um destino!** 🚀
