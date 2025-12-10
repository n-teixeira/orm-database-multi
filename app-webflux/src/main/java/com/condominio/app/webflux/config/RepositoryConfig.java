package com.condominio.app.webflux.config;

import com.condominio.core.repository.reactive.ApartamentoRepositoryReactive;
import com.condominio.core.repository.reactive.MoradorRepositoryReactive;
import com.condominio.orm.r2dbc.repository.ApartamentoRepositoryR2DBC;
import com.condominio.orm.r2dbc.repository.MoradorRepositoryR2DBC;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RepositoryConfig {

    @Bean
    public ApartamentoRepositoryReactive apartamentoRepositoryReactive(ConnectionFactory connectionFactory) {
        return new ApartamentoRepositoryR2DBC(connectionFactory);
    }

    @Bean
    public MoradorRepositoryReactive moradorRepositoryReactive(ConnectionFactory connectionFactory) {
        return new MoradorRepositoryR2DBC(connectionFactory);
    }
}

