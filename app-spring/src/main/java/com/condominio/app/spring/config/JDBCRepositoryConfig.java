package com.condominio.app.spring.config;

import com.condominio.core.repository.ApartamentoRepository;
import com.condominio.core.repository.MoradorRepository;
import com.condominio.orm.jdbc.repository.ApartamentoRepositoryJDBC;
import com.condominio.orm.jdbc.repository.MoradorRepositoryJDBC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

@Configuration
@Profile("jdbc")
public class JDBCRepositoryConfig {

    @Bean
    public ApartamentoRepository apartamentoRepository(DataSource dataSource) {
        return new ApartamentoRepositoryJDBC(dataSource);
    }

    @Bean
    public MoradorRepository moradorRepository(DataSource dataSource) {
        return new MoradorRepositoryJDBC(dataSource);
    }
}

