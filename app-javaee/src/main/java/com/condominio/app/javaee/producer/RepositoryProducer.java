package com.condominio.app.javaee.producer;

import com.condominio.app.javaee.config.ORMQualifier;
import com.condominio.app.javaee.config.ORMType;
import com.condominio.core.repository.ApartamentoRepository;
import com.condominio.core.repository.MoradorRepository;
import com.condominio.orm.jpa.repository.ApartamentoRepositoryJPA;
import com.condominio.orm.jpa.repository.MoradorRepositoryJPA;
import com.condominio.orm.mybatis.repository.ApartamentoRepositoryMyBatis;
import com.condominio.orm.mybatis.repository.MoradorRepositoryMyBatis;
import com.condominio.orm.jdbc.repository.ApartamentoRepositoryJDBC;
import com.condominio.orm.jdbc.repository.MoradorRepositoryJDBC;
import com.condominio.orm.jdbc.config.DataSourceFactory;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;
import java.io.IOException;
import java.io.Reader;

@ApplicationScoped
public class RepositoryProducer {

    @PersistenceContext(unitName = "condominio-h2")
    private EntityManager entityManager;

    private SqlSessionFactory sqlSessionFactory;
    private DataSource dataSource;

    @PostConstruct
    public void init() {
        try {
            Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao inicializar MyBatis", e);
        }
        
        dataSource = DataSourceFactory.createH2DataSource();
    }

    @Produces
    @ORMQualifier(ORMType.JPA)
    public ApartamentoRepository produceApartamentoRepositoryJPA() {
        return new ApartamentoRepositoryJPA(entityManager);
    }

    @Produces
    @ORMQualifier(ORMType.JPA)
    public MoradorRepository produceMoradorRepositoryJPA() {
        return new MoradorRepositoryJPA(entityManager);
    }

    @Produces
    @ORMQualifier(ORMType.MYBATIS)
    public ApartamentoRepository produceApartamentoRepositoryMyBatis() {
        return new ApartamentoRepositoryMyBatis(sqlSessionFactory);
    }

    @Produces
    @ORMQualifier(ORMType.MYBATIS)
    public MoradorRepository produceMoradorRepositoryMyBatis() {
        return new MoradorRepositoryMyBatis(sqlSessionFactory);
    }

    @Produces
    @ORMQualifier(ORMType.JDBC)
    public ApartamentoRepository produceApartamentoRepositoryJDBC() {
        return new ApartamentoRepositoryJDBC(dataSource);
    }

    @Produces
    @ORMQualifier(ORMType.JDBC)
    public MoradorRepository produceMoradorRepositoryJDBC() {
        return new MoradorRepositoryJDBC(dataSource);
    }
}

