# App-Spring - Aplicação Spring Boot (Bloqueante)

## Descrição

Aplicação **Spring Boot** com **Spring MVC** (bloqueante). Permite trocar entre **JPA, MyBatis e JDBC** via profiles, sem mudar código!

## Objetivo

Demonstrar como usar Spring Boot com diferentes ORMs mantendo o mesmo código da aplicação. Troca de ORM via configuração (application.properties).

## Estrutura

```
app-spring/
├── config/
│   ├── JPARepositoryConfig.java       # Config JPA (@Profile("jpa"))
│   ├── MyBatisRepositoryConfig.java   # Config MyBatis (@Profile("mybatis"))
│   └── JDBCRepositoryConfig.java      # Config JDBC (@Profile("jdbc"))
├── service/
│   ├── ApartamentoService.java        # Lógica de negócio
│   └── MoradorService.java            # Lógica de negócio
├── controller/
│   ├── ApartamentoController.java     # REST API
│   └── MoradorController.java         # REST API
└── resources/
    ├── application.properties         # Config padrão
    ├── application-jpa.properties     # Config JPA
    ├── application-mybatis.properties # Config MyBatis
    ├── application-jdbc.properties    # Config JDBC
    └── schema.sql                     # DDL (para JDBC)
```

## Como Executar

### 1. Build (obrigatório primeiro)
```bash
cd /path/to/ORM
mvn clean install
```

### 2. Executar com JPA (padrão)
```bash
cd app-spring
mvn spring-boot:run
```

### 3. Executar com MyBatis
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mybatis
```

### 4. Executar com JDBC
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=jdbc
```

### 5. Testar
```bash
# Listar apartamentos
curl http://localhost:8080/api/apartamentos

# Criar apartamento
curl -X POST http://localhost:8080/api/apartamentos \
  -H "Content-Type: application/json" \
  -d '{"numero": "101", "bloco": "A", "andar": 1, "metragem": 80.5}'
```

## Como Funciona

### 1. Service (Usa apenas interface!)
```java
@Service
public class ApartamentoService {
    
    @Autowired  // Implementação injetada via profile!
    private ApartamentoRepository repository;
    
    public Optional<Apartamento> findById(Long id) {
        return repository.findById(id);  // Mesmo código para todos ORMs!
    }
}
```

### 2. Config JPA (@Profile("jpa"))
```java
@Configuration
@Profile("jpa")
public class JPARepositoryConfig {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Bean
    public ApartamentoRepository apartamentoRepository() {
        return new ApartamentoRepositoryJPA(entityManager);
    }
}
```

### 3. Config MyBatis (@Profile("mybatis"))
```java
@Configuration
@Profile("mybatis")
public class MyBatisRepositoryConfig {
    
    @Bean
    public SqlSessionFactory sqlSessionFactory() throws IOException {
        Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
        return new SqlSessionFactoryBuilder().build(reader);
    }
    
    @Bean
    public ApartamentoRepository apartamentoRepository(SqlSessionFactory factory) {
        return new ApartamentoRepositoryMyBatis(factory);
    }
}
```

### 4. Trocar ORM (application.properties)
```properties
# Muda apenas esta linha!
spring.profiles.active=jpa      # ou mybatis, ou jdbc
```

## Pontos Fortes

### 1. **Troca Transparente**
- Mesmo código funciona com 3 ORMs
- Troca via configuração
- Zero mudança na aplicação
- Rollback fácil

### 2. **Spring Boot**
- Auto-configuração
- Dev tools (hot reload)
- Actuator (métricas)
- Embedded server (Tomcat)

### 3. **REST API Padrão**
- Spring MVC
- JSON automático
- Exception handlers
- Validações

### 4. **Dependency Injection**
- @Autowired funciona perfeitamente
- Profiles para ambientes
- @Value para properties
- Testável (mocks fáceis)

### 5. **Produtividade**
- Setup rápido
- Convenção sobre configuração
- Starters prontos
- Muito menos XML

## Pontos Fracos

### 1. **Bloqueante**
- Thread por requisição
- Escalabilidade limitada
- Não usa recursos de forma ótima
- Alta concorrência é problema

### 2. **Overhead**
- Spring Boot adiciona overhead
- Startup lento
- Uso de memória maior
- JAR grande (~30-50MB)

### 3. **Complexidade**
- Muita "mágica"
- Auto-configuração pode confundir
- Debugging às vezes difícil
- Curva de aprendizado Spring

## Quando Usar

### Use Spring Boot quando:

1. **Aplicações Corporativas**
   - Padrão de mercado
   - Time conhece Spring
   - Ecossistema maduro
   - Muitas integrações

2. **Desenvolvimento Rápido**
   - Protótipos
   - MVPs
   - Produtividade é prioridade
   - Setup rápido

3. **Microserviços (Tradicionais)**
   - Não precisa de reativo
   - Spring Cloud
   - Service discovery
   - Config server

4. **APIs REST**
   - CRUD padrão
   - Baixa/média concorrência
   - REST é suficiente
   - Não precisa WebSocket

### Evite Spring Boot quando:

1. **Alta Concorrência**
   - Milhares de requisições simultâneas
   - Reativo seria melhor
   - Recursos limitados
   - Streaming de dados

2. **Startup Rápido Crítico**
   - Serverless/FaaS
   - Cold start é problema
   - Quarkus/Micronaut seria melhor
   - Milliseconds contam

3. **Memória Limitada**
   - Containers pequenos
   - IoT/Edge computing
   - Overhead é inaceitável
   - Alternativas mais leves

## Métricas

### Startup Time
```
Spring Boot: ~3-5 segundos
Quarkus:     ~0.5 segundos
```

### Memory Usage (baseline)
```
Spring Boot: ~150-200MB
Micronaut:   ~50-80MB
```

### JAR Size
```
Spring Boot: ~30-50MB
Thin JAR:    ~5MB (+ libs externas)
```

### Throughput (1000 req/s)
```
Spring Boot: ~900 req/s (thread pool saturado)
WebFlux:     ~5000 req/s
```

## Dicas

### 1. Use Profiles corretamente
```properties
# application.properties
spring.profiles.active=@spring.profiles.active@

# Maven filtra em build time
mvn spring-boot:run -Dspring-boot.run.profiles=mybatis
```

### 2. Dev Tools para hot reload
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <optional>true</optional>
</dependency>
```

### 3. Actuator para monitoramento
```properties
management.endpoints.web.exposure.include=health,metrics,info
```

### 4. Logging configurado
```properties
logging.level.com.condominio=DEBUG
logging.level.org.springframework=INFO
```

### 5. Connection pool (HikariCP já incluído)
```properties
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=2
```

## Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/apartamentos` | Listar todos |
| GET | `/api/apartamentos/{id}` | Buscar por ID |
| POST | `/api/apartamentos` | Criar |
| PUT | `/api/apartamentos/{id}` | Atualizar |
| DELETE | `/api/apartamentos/{id}` | Deletar |
| GET | `/api/apartamentos/bloco/{bloco}` | Por bloco |

## Recursos

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring MVC](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html)
- [Baeldung Spring](https://www.baeldung.com/spring-boot)

---

**App-Spring - Produtividade com Spring Boot**

