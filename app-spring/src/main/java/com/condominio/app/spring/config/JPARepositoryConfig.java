package com.condominio.app.spring.config;

import com.condominio.core.repository.ApartamentoRepository;
import com.condominio.core.repository.MoradorRepository;
import com.condominio.orm.jpa.repository.ApartamentoRepositoryJPA;
import com.condominio.orm.jpa.repository.MoradorRepositoryJPA;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Configuration
@Profile("jpa")
public class JPARepositoryConfig {

    @PersistenceContext
    private EntityManager entityManager;

    @Bean
    public ApartamentoRepository apartamentoRepository() {
        return new ApartamentoRepositoryJPA(entityManager);
    }

    @Bean
    public MoradorRepository moradorRepository() {
        return new MoradorRepositoryJPA(entityManager);
    }
}

