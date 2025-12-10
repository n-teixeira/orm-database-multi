# ORM-JPA - Implementação JPA/Hibernate

## Descrição

Implementação dos repositórios usando **JPA (Java Persistence API)** com **Hibernate** como provider. JPA é o padrão Java EE/Jakarta EE para mapeamento objeto-relacional.

## Responsabilidade

- Implementar interfaces do módulo `core`
- Mapear entidades JPA com anotações
- Usar EntityManager para operações
- Converter entre entidades JPA e entidades de domínio

## Estrutura

```
orm-jpa/
├── entity/
│   ├── ApartamentoJPA.java        # Entidade JPA (@Entity)
│   └── MoradorJPA.java            # Entidade JPA (@Entity)
├── mapper/
│   ├── ApartamentoMapper.java     # Converte Domain ↔ JPA
│   └── MoradorMapper.java         # Converte Domain ↔ JPA
├── repository/
│   ├── ApartamentoRepositoryJPA.java  # Implementação
│   └── MoradorRepositoryJPA.java      # Implementação
└── resources/
    └── META-INF/
        └── persistence.xml        # Configuração JPA
```

## Como Funciona

### 1. Entidade JPA
```java
@Entity
@Table(name = "apartamento")
public class ApartamentoJPA {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero", nullable = false)
    private String numero;
    
    @Column(name = "bloco", nullable = false)
    private String bloco;
    
    // ...
}
```

### 2. Mapper (Conversão)
```java
public class ApartamentoMapper {
    
    public static Apartamento toDomain(ApartamentoJPA jpa) {
        return new Apartamento(
            jpa.getId(),
            jpa.getNumero(),
            jpa.getBloco(),
            jpa.getAndar(),
            jpa.getMetragem()
        );
    }
    
    public static ApartamentoJPA toJPA(Apartamento domain) {
        ApartamentoJPA jpa = new ApartamentoJPA();
        jpa.setId(domain.getId());
        jpa.setNumero(domain.getNumero());
        // ...
        return jpa;
    }
}
```

### 3. Repository (Implementação)
```java
public class ApartamentoRepositoryJPA implements ApartamentoRepository {
    
    private EntityManager entityManager;
    
    @Override
    public Optional<Apartamento> findById(Long id) {
        ApartamentoJPA jpa = entityManager.find(ApartamentoJPA.class, id);
        return Optional.ofNullable(ApartamentoMapper.toDomain(jpa));
    }
    
    @Override
    public List<Apartamento> findAll() {
        TypedQuery<ApartamentoJPA> query = entityManager.createQuery(
            "SELECT a FROM ApartamentoJPA a", ApartamentoJPA.class);
        return query.getResultList().stream()
            .map(ApartamentoMapper::toDomain)
            .collect(Collectors.toList());
    }
}
```

## Pontos Fortes

### 1. **Padrão Java**
- Especificação oficial Java EE/Jakarta EE
- Portável entre providers (Hibernate, EclipseLink, OpenJPA)
- Amplamente conhecida no mercado

### 2. **Produtividade**
- Menos código boilerplate
- Mapeamento automático
- JPQL (SQL orientado a objetos)
- Criteria API (queries type-safe)

### 3. **Features Avançadas**
- **Cache de 1º e 2º nível** (performance)
- **Lazy loading** (carrega sob demanda)
- **Cascade operations** (salva relacionamentos)
- **Dirty checking** (detecta mudanças automaticamente)
- **Batch fetching** (otimiza N+1)

### 4. **Abstração de Database**
- Mesmo código funciona em PostgreSQL, MySQL, Oracle
- Hibernate gera SQL otimizado para cada banco
- Suporte a dialetos

### 5. **Tooling**
- Integração com IDEs (IntelliJ, Eclipse)
- Schema generation
- Validações (@NotNull, @Size)

## Pontos Fracos

### 1. **Curva de Aprendizado**
- Conceitos complexos (contexto de persistência, estados)
- Lazy loading pode causar LazyInitializationException
- N+1 queries se não tomar cuidado

### 2. **Performance**
- Overhead em queries simples
- SQL gerado pode não ser ótimo
- Cache pode causar problemas se mal configurado

### 3. **Debugging**
- Stack traces enormes
- Difícil ver o SQL gerado
- Proxies e bytecode enhancement complicam

### 4. **Complexidade**
- Muitas configurações (persistence.xml)
- Problemas com relacionamentos bidirecionais
- Flush e clear manual às vezes necessário

### 5. **Limitações**
- Não funciona bem com stored procedures
- Queries muito complexas são difíceis
- Bulk operations são limitadas

## Quando Usar JPA

### Use JPA quando:

1. **Aplicações Corporativas**
   - Padrão em ambientes Java EE
   - Integração com EJB, CDI
   - Portabilidade é importante

2. **CRUD Padrão**
   - Operações simples de banco
   - Relacionamentos bem definidos
   - Não precisa otimizar cada query

3. **Desenvolvimento Rápido**
   - Protótipos
   - MVPs
   - Time precisa de produtividade

4. **Múltiplos Databases**
   - Pode precisar trocar de banco
   - Abstração é valiosa
   - Portabilidade é requisito

5. **Cache é Necessário**
   - Cache de segundo nível do Hibernate
   - Queries repetidas
   - Redução de load no banco

### Evite JPA quando:

1. **Performance Crítica**
   - Cada milissegundo conta
   - Queries altamente otimizadas necessárias
   - Bulk operations massivas

2. **Queries Complexas**
   - Relatórios com JOINs complexos
   - Agregações avançadas
   - SQL específico do banco

3. **Stored Procedures**
   - Lógica no banco de dados
   - Procedures existentes
   - Database-first design

4. **Microservices Pequenos**
   - Overhead desnecessário
   - Simplicidade é mais importante
   - Pode usar JDBC puro

## Performance

### Query Simples (findById)
```
JPA:     ~10ms (com cache: ~1ms)
JDBC:    ~5ms
Ganho:   JPA pode ser mais rápida com cache
```

### Query Complexa (JOIN múltiplos)
```
JPA:     ~50ms (pode gerar SQL sub-ótimo)
JDBC:    ~20ms (SQL otimizado manual)
Ganho:   JDBC é mais rápido
```

### Bulk Insert (1000 registros)
```
JPA:     ~500ms (com batch: ~200ms)
JDBC:    ~100ms (batch otimizado)
Ganho:   JDBC é 2-5x mais rápido
```

## Configuração

### persistence.xml (H2)
```xml
<persistence-unit name="condominio-h2" transaction-type="RESOURCE_LOCAL">
    <provider>org.hibernate.jpa.HibernatePersistenceProvider</provider>
    
    <class>com.condominio.orm.jpa.entity.ApartamentoJPA</class>
    <class>com.condominio.orm.jpa.entity.MoradorJPA</class>
    
    <properties>
        <property name="javax.persistence.jdbc.driver" value="org.h2.Driver"/>
        <property name="javax.persistence.jdbc.url" value="jdbc:h2:mem:condominio"/>
        <property name="hibernate.dialect" value="org.hibernate.dialect.H2Dialect"/>
        <property name="hibernate.hbm2ddl.auto" value="create-drop"/>
        <property name="hibernate.show_sql" value="true"/>
    </properties>
</persistence-unit>
```

## Dicas de Uso

### 1. Sempre use fetchType explícito
```java
@OneToMany(fetch = FetchType.LAZY)  // Explícito!
private List<Morador> moradores;
```

### 2. Use JOIN FETCH para evitar N+1
```java
TypedQuery<ApartamentoJPA> query = em.createQuery(
    "SELECT a FROM ApartamentoJPA a JOIN FETCH a.moradores", 
    ApartamentoJPA.class
);
```

### 3. Configure batch size
```xml
<property name="hibernate.jdbc.batch_size" value="20"/>
```

### 4. Ative SQL logging no desenvolvimento
```xml
<property name="hibernate.show_sql" value="true"/>
<property name="hibernate.format_sql" value="true"/>
```

### 5. Use Criteria API para queries dinâmicas
```java
CriteriaBuilder cb = em.getCriteriaBuilder();
CriteriaQuery<ApartamentoJPA> cq = cb.createQuery(ApartamentoJPA.class);
Root<ApartamentoJPA> root = cq.from(ApartamentoJPA.class);
cq.where(cb.equal(root.get("bloco"), "A"));
```

## Recursos

- [JPA Specification](https://jakarta.ee/specifications/persistence/)
- [Hibernate Documentation](https://hibernate.org/orm/documentation/)
- [Baeldung JPA Guide](https://www.baeldung.com/jpa-hibernate-guide)

---

**ORM-JPA - O Padrão Java para Persistência**

