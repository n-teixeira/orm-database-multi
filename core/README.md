# Core - Módulo de Domínio

## Descrição

Módulo central que contém as **entidades de domínio** e **interfaces de repositório**. Este módulo é **independente de frameworks** e tecnologias de persistência.

## Responsabilidade

- Definir entidades de negócio (POJOs puros)
- Definir contratos de repositório (interfaces)
- **NÃO** contém implementações de persistência
- **NÃO** depende de JPA, MyBatis, JDBC ou qualquer ORM

## Estrutura

```
core/
├── entity/
│   ├── Apartamento.java      # Entidade de domínio
│   └── Morador.java           # Entidade de domínio
├── repository/
│   ├── ApartamentoRepository.java      # Interface bloqueante
│   ├── MoradorRepository.java          # Interface bloqueante
│   └── reactive/
│       ├── ApartamentoRepositoryReactive.java  # Interface reativa
│       └── MoradorRepositoryReactive.java      # Interface reativa
└── pom.xml
```

## Entidades

### Apartamento
```java
public class Apartamento {
    private Long id;
    private String numero;      // Ex: "101", "201"
    private String bloco;       // Ex: "A", "B", "C"
    private Integer andar;      // Ex: 1, 2, 3...
    private Double metragem;    // Ex: 80.5
}
```

### Morador
```java
public class Morador {
    private Long id;
    private String nome;        // Ex: "João Silva"
    private String cpf;         // Ex: "123.456.789-00"
    private String telefone;    // Ex: "(11) 98765-4321"
    private Long apartamentoId; // Referência ao apartamento
}
```

## Interfaces de Repositório

### Bloqueante (Traditional)
```java
public interface ApartamentoRepository {
    Apartamento save(Apartamento apartamento);
    Optional<Apartamento> findById(Long id);
    List<Apartamento> findAll();
    Apartamento update(Apartamento apartamento);
    void delete(Long id);
    List<Apartamento> findByBloco(String bloco);
}
```

### Reativa (Reactive)
```java
public interface ApartamentoRepositoryReactive {
    Mono<Apartamento> save(Apartamento apartamento);
    Mono<Apartamento> findById(Long id);
    Flux<Apartamento> findAll();
    Mono<Apartamento> update(Apartamento apartamento);
    Mono<Void> delete(Long id);
    Flux<Apartamento> findByBloco(String bloco);
}
```

## Pontos Fortes

1. **Independência Total**
   - Sem dependências de frameworks
   - POJOs puros (Plain Old Java Objects)
   - Facilita testes unitários

2. **Contratos Claros**
   - Interfaces definem o que é necessário
   - Documentação viva do sistema
   - IntelliSense/autocomplete funciona perfeitamente

3. **Portabilidade**
   - Pode ser usado em qualquer ambiente
   - Java EE, Spring, Quarkus, Micronaut, etc.
   - Não amarra a tecnologia específica

4. **Facilita Testes**
   - Mocks fáceis de criar
   - Testes sem banco de dados
   - TDD friendly

5. **Separação de Conceitos**
   - Domínio isolado de infraestrutura
   - Clean Architecture / Hexagonal Architecture
   - Domain-Driven Design (DDD) friendly

## Pontos Fracos

1. **Mapeamento Manual**
   - Precisa converter entre entidades de domínio e ORM
   - Código de mapeamento em cada implementação
   - Pode ser repetitivo

2. **Sem Validações Built-in**
   - Não usa Bean Validation (@NotNull, @Size, etc.)
   - Validações precisam ser feitas manualmente
   - Mais código necessário

3. **Relacionamentos Simplificados**
   - Usa apenas IDs para relacionamentos
   - Sem lazy loading automático
   - Sem cascade operations

4. **Mais Abstração**
   - Uma camada a mais no projeto
   - Pode parecer over-engineering em apps simples
   - Curva de aprendizado inicial

## Quando Este Design é Adequado

### Use quando:

- Projeto precisa trocar ORM/database
- Múltiplas implementações são necessárias
- Domínio rico e complexo
- Testes são prioridade
- Arquitetura limpa é importante
- Equipe grande (separação de responsabilidades)

### Evite quando:

- Protótipo rápido
- App muito simples (CRUD básico)
- Time pequeno sem experiência
- Não vai trocar ORM nunca
- Performance é mais importante que design

## Padrões de Design Utilizados

### 1. Repository Pattern
Encapsula lógica de acesso a dados, fornecendo interface de coleção.

### 2. Domain Model Pattern
Entidades de domínio com lógica de negócio (se necessário).

### 3. Interface Segregation Principle (ISP)
Interfaces específicas por tipo de repositório.

### 4. Dependency Inversion Principle (DIP)
Implementações dependem de abstrações (interfaces).

## Uso em Implementações

### JPA
```java
public class ApartamentoRepositoryJPA implements ApartamentoRepository {
    // Usa EntityManager
    // Mapeia de/para ApartamentoJPA
}
```

### MyBatis
```java
public class ApartamentoRepositoryMyBatis implements ApartamentoRepository {
    // Usa SqlSession
    // Mappers MyBatis fazem o trabalho
}
```

### JDBC
```java
public class ApartamentoRepositoryJDBC implements ApartamentoRepository {
    // Usa DataSource
    // Mapeamento manual de ResultSet
}
```

### R2DBC
```java
public class ApartamentoRepositoryR2DBC implements ApartamentoRepositoryReactive {
    // Usa ConnectionFactory
    // Retorna Mono/Flux
}
```

## Dicas

1. **Mantenha POJOs puros** - Sem anotações de framework
2. **Interfaces devem ser estáveis** - Mudanças afetam todas implementações
3. **Use Optional** - Evita NullPointerException
4. **Documentação** - JavaDoc nas interfaces é essencial
5. **Versionamento** - Cuidado ao mudar interfaces

## Dependências

- **Java 11+** (apenas biblioteca padrão)
- **Reactor Core** (scope: provided, apenas para interfaces reativas)

## Referências

- [Domain-Driven Design - Eric Evans](https://www.domainlanguage.com/ddd/)
- [Clean Architecture - Uncle Bob](https://blog.cleancoder.com/)
- [Repository Pattern - Martin Fowler](https://martinfowler.com/eaaCatalog/repository.html)

---

**Módulo Core - Base do Projeto**

