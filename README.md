# ORM Abstraction - Sistema de Gestão de Condomínio

Projeto de pesquisa demonstrando **abstração de ORMs e databases** através do padrão Repository. O objetivo é poder **trocar o ORM e o banco de dados sem alterar o código da aplicação**.

## Conceito Principal

A interface `ApartamentoRepository` define um contrato único. O código da aplicação sempre usa essa interface, e a implementação concreta (JPA, MyBatis, JDBC ou R2DBC) pode ser trocada sem alterar uma linha de código na camada de serviço!

```java
// Interface única no módulo core
public interface ApartamentoRepository {
    Optional<Apartamento> findById(Long id);
    List<Apartamento> findAll();
    // ...
}

// Service usa APENAS a interface
@Service
public class ApartamentoService {
    @Autowired
    private ApartamentoRepository repository;  // Implementação injetada!
}
```

## Estrutura do Projeto

```
ORM/
├── core/                   # Interfaces + Entidades (SEM dependências)
├── orm-jpa/                # Implementação JPA/Hibernate
├── orm-mybatis/            # Implementação MyBatis
├── orm-jdbc/               # Implementação JDBC puro
├── orm-r2dbc/              # Implementação R2DBC reativo
├── app-javaee/             # Aplicação Java EE (CDI + JAX-RS)
├── app-spring/             # Aplicação Spring Boot (bloqueante)
└── app-webflux/            # Aplicação Spring WebFlux (reativo)
```

Cada módulo tem seu próprio **README.md** com detalhes específicos!

## Pré-requisitos

- Java 11+
- Maven 3.6+
- (Opcional) PostgreSQL ou MySQL para testar com databases reais

## Como Executar Cada Projeto

### 1. Build Geral (Obrigatório primeiro!)

```bash
cd /home/n-teixeira/Documentos/projects/ORM
mvn clean install
```

### 2. Aplicação Spring Boot (Bloqueante)

**Localização:** `app-spring/`  
**Porta:** 8080  
**Stack:** Spring MVC + JPA/MyBatis/JDBC  

```bash
# Usando JPA (padrão)
cd app-spring
mvn spring-boot:run

# Usando MyBatis
mvn spring-boot:run -Dspring-boot.run.profiles=mybatis

# Usando JDBC puro
mvn spring-boot:run -Dspring-boot.run.profiles=jdbc
```

**Testar:**
```bash
curl http://localhost:8080/api/apartamentos
```

**Quando usar:** Aplicações tradicionais, baixa/média concorrência, time sem experiência em reativo.

---

### 3. Aplicação Spring WebFlux (Reativo)

**Localização:** `app-webflux/`  
**Porta:** 8081  
**Stack:** Spring WebFlux + R2DBC  

```bash
cd app-webflux
mvn spring-boot:run
```

**Testar:**
```bash
curl http://localhost:8081/api/apartamentos
```

**Quando usar:** Alta concorrência (milhares de requisições simultâneas), streaming de dados, microserviços modernos.

---

### 4. Aplicação Java EE (Legado)

**Localização:** `app-javaee/`  
**Stack:** CDI + JAX-RS + JPA/MyBatis/JDBC  

```bash
# Build do WAR
cd app-javaee
mvn package

# Deploy em servidor Java EE (JBoss, WildFly, TomEE, Payara)
cp target/condominio-javaee.war $JBOSS_HOME/standalone/deployments/
```

**Trocar ORM:** Editar `app-javaee/src/main/java/.../producer/RepositoryProducer.java`

```java
@Inject
@ORMQualifier(ORMType.JPA)  // Trocar para MYBATIS ou JDBC
private ApartamentoRepository repository;
```

**Quando usar:** Ambientes corporativos legados, integração com sistemas Java EE existentes.

---

## Comparação das Implementações

| ORM | Tipo | Complexidade | Performance | Portabilidade | Melhor Para |
|-----|------|--------------|-------------|---------------|-------------|
| **JPA/Hibernate** | Bloqueante | Média | Boa | Excelente | CRUD padrão, apps corporativos |
| **MyBatis** | Bloqueante | Baixa | Muito boa | Boa | Queries SQL complexas, relatórios |
| **JDBC** | Bloqueante | Baixa | Excelente | Excelente | Performance crítica, controle total |
| **R2DBC** | Reativo | Alta | Excelente* | Boa | Alta concorrência, streaming |

**Excelente em I/O bound, similar em CPU bound*

## Quando Usar Cada Implementação

### JPA/Hibernate
**Use quando:**
- Precisa de mapeamento objeto-relacional completo
- Quer portabilidade entre bancos
- Usa relacionamentos complexos
- Não precisa otimizar cada query
- Cache de segundo nível é útil

**Evite quando:**
- Performance é crítica
- Queries muito complexas
- Precisa de controle fino do SQL

**[Detalhes completos em orm-jpa/README.md](orm-jpa/README.md)**

---

### MyBatis
**Use quando:**
- Precisa de queries SQL customizadas
- Quer controle sobre o SQL gerado
- Está migrando de JDBC puro
- Tem procedures/functions no banco
- Precisa de relatórios complexos

**Evite quando:**
- Quer abstrair totalmente o SQL
- Precisa trocar banco frequentemente
- Time não conhece SQL bem

**[Detalhes completos em orm-mybatis/README.md](orm-mybatis/README.md)**

---

### JDBC Puro
**Use quando:**
- Performance é prioridade máxima
- Precisa de controle total
- Queries muito específicas do banco
- Batch processing
- Integração com código legado

**Evite quando:**
- Quer produtividade
- Mapeamento complexo
- Não quer escrever SQL manual
- Precisa de cache

**[Detalhes completos em orm-jdbc/README.md](orm-jdbc/README.md)**

---

### R2DBC (Reativo)
**Use quando:**
- Alta concorrência (milhares de requisições)
- Streaming de dados em tempo real
- Microserviços com muitas chamadas I/O
- Recursos limitados (threads/memória)
- Backpressure é necessário

**Evite quando:**
- Time sem experiência em reativo
- App simples com baixa carga
- CPU-bound (não I/O bound)
- Debugging simples é importante

**[Detalhes completos em orm-r2dbc/README.md](orm-r2dbc/README.md)**

---

## Combinações Possíveis

O projeto permite **combinar diferentes ORMs** na mesma aplicação!

### Combinação 1: JPA + MyBatis na mesma aplicação

**Cenário:** CRUD com JPA, relatórios complexos com MyBatis

```java
@Service
public class ApartamentoService {
    
    @Inject
    @ORMQualifier(ORMType.JPA)
    private ApartamentoRepository jpaRepo;  // Para CRUD
    
    @Inject
    @ORMQualifier(ORMType.MYBATIS)
    private ApartamentoRepository mybatisRepo;  // Para relatórios
    
    public Apartamento save(Apartamento apt) {
        return jpaRepo.save(apt);  // JPA para insert/update
    }
    
    public List<Apartamento> relatorioComplexo(String filtros) {
        return mybatisRepo.findByComplexQuery(filtros);  // MyBatis para query complexa
    }
}
```

**Vantagem:** Usa o melhor de cada ORM!

---

### Combinação 2: JDBC para Batch + JPA para CRUD

**Cenário:** Importação em massa com JDBC, operações normais com JPA

```java
@Service
public class ImportacaoService {
    
    @Inject
    @ORMQualifier(ORMType.JDBC)
    private ApartamentoRepository jdbcRepo;  // Alta performance
    
    @Inject
    @ORMQualifier(ORMType.JPA)
    private ApartamentoRepository jpaRepo;  // CRUD normal
    
    public void importarEmMassa(List<Apartamento> apartamentos) {
        // JDBC para batch de 10.000 registros
        jdbcRepo.batchInsert(apartamentos);
    }
    
    public Apartamento atualizar(Apartamento apt) {
        // JPA para operações normais
        return jpaRepo.update(apt);
    }
}
```

**Vantagem:** Performance em operações em massa, produtividade no dia a dia!

---

### Combinação 3: Reativo + Bloqueante (Hybrid Stack)

**Cenário:** API pública reativa + Admin bloqueante

```java
// API pública - WebFlux na porta 8081 (reativa)
@Component
public class ApartamentoHandler {
    @Autowired
    private ApartamentoRepositoryReactive reactiveRepo;
    
    public Mono<ServerResponse> findAll(ServerRequest request) {
        return ServerResponse.ok()
            .body(reactiveRepo.findAll(), Apartamento.class);
    }
}

// Admin interno - Spring MVC na porta 8080 (bloqueante)
@RestController
public class AdminController {
    @Autowired
    private ApartamentoRepository blockingRepo;
    
    @GetMapping("/admin/apartamentos")
    public List<Apartamento> findAll() {
        return blockingRepo.findAll();
    }
}
```

**Vantagem:** Escalabilidade onde precisa, simplicidade onde não precisa!

---

### Combinação 4: Microserviços com ORMs Diferentes

**Cenário:** Cada microserviço usa o ORM mais adequado

```
┌─────────────────────────────────────────────────────┐
│  API Gateway                                        │
└─────────────────────┬───────────────────────────────┘
                      │
        ┌─────────────┼─────────────┐
        │             │             │
        ▼             ▼             ▼
   ┌────────┐   ┌─────────┐   ┌─────────┐
   │Service │   │ Service │   │ Service │
   │   A    │   │    B    │   │    C    │
   │  JPA   │   │ MyBatis │   │ R2DBC   │
   └────────┘   └─────────┘   └─────────┘
   CRUD padrão  Relatórios    Streaming
```

**Vantagem:** Ferramenta certa para cada job!

---

### Combinação 5: Migração Gradual

**Cenário:** Migrar de JDBC para JPA gradualmente

```java
@Service
public class ApartamentoService {
    
    @Value("${migration.use-jpa:false}")
    private boolean useJPA;
    
    @Inject
    @ORMQualifier(ORMType.JDBC)
    private ApartamentoRepository jdbcRepo;  // Sistema legado
    
    @Inject
    @ORMQualifier(ORMType.JPA)
    private ApartamentoRepository jpaRepo;  // Sistema novo
    
    public Optional<Apartamento> findById(Long id) {
        if (useJPA) {
            return jpaRepo.findById(id);  // Nova implementação
        } else {
            return jdbcRepo.findById(id);  // Legado (fallback)
        }
    }
}
```

**Vantagem:** Migração sem risco, rollback fácil!

---

### Combinação 6: Read/Write Split

**Cenário:** Escrita com JPA, leitura otimizada com JDBC

```java
@Service
public class ApartamentoService {
    
    @Inject
    @ORMQualifier(ORMType.JPA)
    private ApartamentoRepository writeRepo;  // Master database
    
    @Inject
    @ORMQualifier(ORMType.JDBC)
    private ApartamentoRepository readRepo;  // Read replica (otimizado)
    
    @Transactional
    public Apartamento save(Apartamento apt) {
        return writeRepo.save(apt);  // Write no master
    }
    
    public List<Apartamento> findAll() {
        return readRepo.findAll();  // Read otimizada na replica
    }
}
```

**Vantagem:** Escalabilidade de leitura, consistência de escrita!

---

## API REST (Endpoints)

Todas as aplicações expõem os mesmos endpoints:

### Apartamentos
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/apartamentos` | Criar apartamento |
| GET | `/api/apartamentos` | Listar todos |
| GET | `/api/apartamentos/{id}` | Buscar por ID |
| PUT | `/api/apartamentos/{id}` | Atualizar |
| DELETE | `/api/apartamentos/{id}` | Deletar |
| GET | `/api/apartamentos/bloco/{bloco}` | Buscar por bloco |

### Moradores
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/api/moradores` | Criar morador |
| GET | `/api/moradores` | Listar todos |
| GET | `/api/moradores/{id}` | Buscar por ID |
| PUT | `/api/moradores/{id}` | Atualizar |
| DELETE | `/api/moradores/{id}` | Deletar |
| GET | `/api/moradores/apartamento/{id}` | Buscar por apartamento |

### Exemplos de Uso

```bash
# Criar apartamento
curl -X POST http://localhost:8080/api/apartamentos \
  -H "Content-Type: application/json" \
  -d '{"numero": "101", "bloco": "A", "andar": 1, "metragem": 80.5}'

# Listar apartamentos
curl http://localhost:8080/api/apartamentos

# Criar morador
curl -X POST http://localhost:8080/api/moradores \
  -H "Content-Type: application/json" \
  -d '{"nome": "João Silva", "cpf": "123.456.789-00", "telefone": "(11) 98765-4321", "apartamentoId": 1}'

# Buscar moradores de um apartamento
curl http://localhost:8080/api/moradores/apartamento/1
```

## Scripts Utilitários

```bash
# Testar API Spring Boot
./scripts/test-api.sh

# Testar API Reativa
./scripts/test-reactive-api.sh

# Comparar performance (bloqueante vs reativo)
./scripts/compare-performance.sh

# Menu para trocar ORMs no Spring Boot
./scripts/switch-orm.sh
```

## Trocar Database

### PostgreSQL

**application.properties:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/condominio
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### MySQL

**application.properties:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/condominio
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

### H2 (In-Memory - Padrão)

**application.properties:**
```properties
spring.datasource.url=jdbc:h2:mem:condominio
spring.datasource.username=sa
spring.datasource.password=
```

## Conceitos Demonstrados

- **Repository Pattern** - Abstração de acesso a dados
- **Dependency Injection** - CDI (Java EE) e Spring
- **Strategy Pattern** - Troca de implementações
- **Mapper Pattern** - Separação Domain/ORM
- **Multi-module Maven** - Organização modular
- **Profile/Qualifier** - Configuração dinâmica
- **Programação Reativa** - Mono/Flux, backpressure
- **Functional Programming** - Handlers e Routers

## Documentação por Módulo

Cada módulo tem seu README detalhado:

- **[core/README.md](core/README.md)** - Entidades e interfaces
- **[orm-jpa/README.md](orm-jpa/README.md)** - JPA/Hibernate
- **[orm-mybatis/README.md](orm-mybatis/README.md)** - MyBatis
- **[orm-jdbc/README.md](orm-jdbc/README.md)** - JDBC puro
- **[orm-r2dbc/README.md](orm-r2dbc/README.md)** - R2DBC reativo
- **[app-javaee/README.md](app-javaee/README.md)** - Java EE
- **[app-spring/README.md](app-spring/README.md)** - Spring Boot
- **[app-webflux/README.md](app-webflux/README.md)** - Spring WebFlux

## Casos de Uso Reais

### 1. Startup Crescendo
- **Início:** JPA (produtividade)
- **Crescimento:** Adiciona MyBatis para relatórios
- **Escala:** Migra API pública para R2DBC

### 2. Empresa Legada
- **Atual:** JDBC puro no legado
- **Transição:** Adiciona JPA para novos módulos
- **Gradual:** Migra módulo por módulo

### 3. Microserviços
- **Auth Service:** JPA (CRUD simples)
- **Analytics Service:** MyBatis (queries complexas)
- **Stream Service:** R2DBC (alta concorrência)

## Dicas Importantes

1. **Sempre compile o projeto antes:** `mvn clean install` no root
2. **Cada aplicação usa porta diferente:** 8080 (Spring), 8081 (WebFlux)
3. **Leia o README de cada módulo** para entender detalhes
4. **Use .gitignore** para não commitar `target/`
5. **Teste localmente** antes de production
6. **Monitore performance** ao trocar ORMs

## Destaques do Projeto

1. **4 implementações de persistência** (JPA, MyBatis, JDBC, R2DBC)
2. **3 aplicações funcionais** (Java EE, Spring Boot, WebFlux)
3. **Troca transparente** de ORM via configuração
4. **Programação Reativa** completa
5. **Combinações possíveis** demonstradas
6. **Documentação completa** por módulo

## Ideal Para

- Estudo de padrões de arquitetura
- Ambientes corporativos com múltiplos sistemas
- Migração de sistemas legados
- Comparação de ORMs
- Material didático sobre persistência em Java
- Protótipos e POCs

---