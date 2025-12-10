# App-JavaEE - Aplicação Java EE (CDI + JAX-RS)

## Descrição

Aplicação **Java EE 8** usando **CDI** (Contexts and Dependency Injection) e **JAX-RS** (REST API). Compatível com servidores de aplicação corporativos (JBoss, WildFly, Payara, TomEE).

## Objetivo

Demonstrar abstração de ORMs em ambiente **Java EE legado**. Usa CDI com `@Qualifier` para trocar implementações sem Spring. Ideal para migração de sistemas corporativos antigos.

## Estrutura

```
app-javaee/
├── config/
│   ├── ORMQualifier.java          # Qualifier customizado
│   └── ORMType.java                # Enum: JPA, MYBATIS, JDBC
├── producer/
│   └── RepositoryProducer.java     # CDI Producer (@Produces)
├── service/
│   ├── ApartamentoService.java     # Lógica de negócio
│   └── MoradorService.java         # Lógica de negócio
├── rest/
│   ├── ApartamentoResource.java    # JAX-RS Resource
│   ├── MoradorResource.java        # JAX-RS Resource
│   └── RestApplication.java        # Application Path
└── resources/
    └── META-INF/
        └── persistence.xml         # Config JPA
└── webapp/
    └── WEB-INF/
        └── beans.xml               # CDI config
```

## Como Executar

### 1. Build WAR
```bash
cd /path/to/ORM
mvn clean install

cd app-javaee
mvn package
```

**Resultado:** `target/condominio-javaee.war`

### 2. Deploy em Servidor Java EE

#### WildFly
```bash
cp target/condominio-javaee.war $WILDFLY_HOME/standalone/deployments/
$WILDFLY_HOME/bin/standalone.sh
```

#### JBoss EAP
```bash
cp target/condominio-javaee.war $JBOSS_HOME/standalone/deployments/
$JBOSS_HOME/bin/standalone.sh
```

#### Payara
```bash
asadmin deploy target/condominio-javaee.war
```

#### TomEE
```bash
cp target/condominio-javaee.war $TOMEE_HOME/webapps/
$TOMEE_HOME/bin/catalina.sh run
```

### 3. Testar
```bash
# URL depende do servidor, geralmente:
# WildFly/JBoss: http://localhost:8080/condominio-javaee/api/apartamentos
# Payara: http://localhost:8080/condominio-javaee/api/apartamentos
# TomEE: http://localhost:8080/condominio-javaee/api/apartamentos

curl http://localhost:8080/condominio-javaee/api/apartamentos
```

## Como Funciona

### 1. Qualifier Customizado
```java
@Qualifier
@Retention(RUNTIME)
@Target({METHOD, FIELD, PARAMETER, TYPE})
public @interface ORMQualifier {
    ORMType value();
}

public enum ORMType {
    JPA, MYBATIS, JDBC
}
```

### 2. CDI Producer
```java
@ApplicationScoped
public class RepositoryProducer {
    
    @PersistenceContext(unitName = "condominio-h2")
    private EntityManager entityManager;
    
    // Produz implementação JPA
    @Produces
    @ORMQualifier(ORMType.JPA)
    public ApartamentoRepository produceApartamentoRepositoryJPA() {
        return new ApartamentoRepositoryJPA(entityManager);
    }
    
    // Produz implementação MyBatis
    @Produces
    @ORMQualifier(ORMType.MYBATIS)
    public ApartamentoRepository produceApartamentoRepositoryMyBatis() {
        return new ApartamentoRepositoryMyBatis(sqlSessionFactory);
    }
    
    // Produz implementação JDBC
    @Produces
    @ORMQualifier(ORMType.JDBC)
    public ApartamentoRepository produceApartamentoRepositoryJDBC() {
        return new ApartamentoRepositoryJDBC(dataSource);
    }
}
```

### 3. Service com CDI
```java
@ApplicationScoped
public class ApartamentoService {
    
    @Inject
    @ORMQualifier(ORMType.JPA)  // Trocar aqui para mudar ORM!
    private ApartamentoRepository repository;
    
    @Transactional
    public Apartamento save(Apartamento apartamento) {
        return repository.save(apartamento);
    }
}
```

### 4. JAX-RS Resource
```java
@Path("/apartamentos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ApartamentoResource {
    
    @Inject
    private ApartamentoService service;
    
    @GET
    public Response findAll() {
        List<Apartamento> apartamentos = service.findAll();
        return Response.ok(apartamentos).build();
    }
    
    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        return service.findById(id)
            .map(apt -> Response.ok(apt).build())
            .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
}
```

## Pontos Fortes

### 1. **Padrão Java EE**
- Especificação oficial
- Portável entre servidores
- Certificação Java EE
- Suporte enterprise

### 2. **CDI Nativo**
- Injeção de dependência padrão
- Sem dependência do Spring
- Integra com EJB
- Events e Observers

### 3. **Transações JTA**
- Transações distribuídas
- Two-phase commit
- @Transactional
- Gerenciamento pelo servidor

### 4. **Ambiente Corporativo**
- Integra com sistemas legados
- JMS, JNDI, etc.
- Security (JAAS)
- Pooling gerenciado

### 5. **Maturidade**
- Tecnologia estável
- Muitos anos de uso
- Documentação extensa
- Suporte comercial

## Pontos Fracos

### 1. **Servidor de Aplicação Necessário**
- Não roda standalone
- Precisa JBoss/WildFly/Payara
- Deploy mais complexo
- Desenvolvimento mais lento

### 2. **Startup Lento**
- Servidor demora para subir
- Deploy pode levar minutos
- Hot deploy nem sempre funciona
- Feedback loop lento

### 3. **Configuração Complexa**
- XML everywhere
- persistence.xml, beans.xml, web.xml
- Configuração do servidor
- ClassLoading issues

### 4. **Menos Moderno**
- Tecnologia "velha"
- Menos inovação
- Jakarta EE é o futuro
- Comunidade menor

### 5. **Overhead**
- Servidor de aplicação pesado
- Uso de memória alto
- Muitas features não usadas
- Complexidade desnecessária

## Quando Usar

### Use Java EE quando:

1. **Ambiente Corporativo Legado**
   - Sistema já roda em JBoss/WildFly
   - Migração para Spring não é opção
   - Infraestrutura Java EE existente
   - Compliance requer Java EE

2. **Features Enterprise**
   - Transações distribuídas (JTA)
   - Messaging (JMS)
   - Clustering
   - Load balancing gerenciado

3. **Integração com Legado**
   - EJBs existentes
   - Sistema antigo
   - JNDI resources
   - Código Java EE 5/6/7

4. **Suporte Comercial**
   - Red Hat JBoss EAP
   - IBM WebSphere
   - Oracle WebLogic
   - Contratos de suporte

### Evite Java EE quando:

1. **Novo Projeto**
   - Spring Boot é melhor
   - Microserviços
   - Cloud-native
   - Containers (K8s)

2. **Desenvolvimento Rápido**
   - Prototipagem
   - Startup
   - MVP
   - Feedback rápido necessário

3. **Recursos Limitados**
   - Servidor pesado demais
   - Container pequeno
   - Serverless
   - Edge computing

4. **Time Moderno**
   - Quer tecnologias novas
   - Spring Boot é mais popular
   - Comunidade maior
   - Mais recursos online

## Trocar ORM

Para trocar de ORM, edite `RepositoryProducer.java` ou o Service:

```java
// ApartamentoService.java
@Inject
@ORMQualifier(ORMType.JPA)      // Mude para MYBATIS ou JDBC
private ApartamentoRepository repository;
```

Ou use CDI alternatives no `beans.xml`:

```xml
<beans>
    <alternatives>
        <class>com.condominio.orm.jpa.repository.ApartamentoRepositoryJPA</class>
    </alternatives>
</beans>
```

## Comparação com Spring Boot

| Aspecto | Java EE | Spring Boot |
|---------|---------|-------------|
| **Startup** | Lento (minutos) | Rápido (segundos) |
| **Deploy** | WAR em servidor | JAR standalone |
| **Dev Experience** | ⭐ | ⭐⭐⭐⭐⭐ |
| **Portabilidade** | ⭐⭐⭐⭐ | ⭐⭐⭐⭐ |
| **Maturidade** | ⭐⭐⭐⭐ | ⭐⭐⭐⭐ |
| **Comunidade** | ⭐ | ⭐⭐⭐⭐⭐ |
| **Inovação** | ⭐ | ⭐⭐⭐⭐⭐ |

## Dicas

### 1. Use CDI corretamente
```java
// @ApplicationScoped para singleton
@ApplicationScoped
public class MyService {}

// @RequestScoped para por-requisição
@RequestScoped
public class MyResource {}
```

### 2. Configure DataSource no servidor
```xml
<!-- WildFly standalone.xml -->
<datasource jndi-name="java:jboss/datasources/CondominioDS">
    <connection-url>jdbc:h2:mem:condominio</connection-url>
    <driver>h2</driver>
</datasource>
```

### 3. Use persistence.xml com JTA
```xml
<persistence-unit name="condominio" transaction-type="JTA">
    <jta-data-source>java:jboss/datasources/CondominioDS</jta-data-source>
    <!-- ... -->
</persistence-unit>
```

### 4. Exception Mappers
```java
@Provider
public class NotFoundExceptionMapper 
    implements ExceptionMapper<NotFoundException> {
    
    @Override
    public Response toResponse(NotFoundException e) {
        return Response.status(404).entity(e.getMessage()).build();
    }
}
```

### 5. Enable CDI
```xml
<!-- beans.xml -->
<beans bean-discovery-mode="all"/>
```

## Endpoints (mesmos das outras apps)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/apartamentos` | Listar todos |
| GET | `/api/apartamentos/{id}` | Buscar por ID |
| POST | `/api/apartamentos` | Criar |
| PUT | `/api/apartamentos/{id}` | Atualizar |
| DELETE | `/api/apartamentos/{id}` | Deletar |

## Recursos

- [Java EE 8 Specs](https://jakarta.ee/specifications/)
- [CDI 2.0](https://jakarta.ee/specifications/cdi/2.0/)
- [JAX-RS 2.1](https://jakarta.ee/specifications/restful-ws/2.1/)
- [WildFly Docs](https://docs.wildfly.org/)

---

**App-JavaEE - Enterprise Java para Ambientes Corporativos**

