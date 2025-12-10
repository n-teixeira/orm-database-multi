package com.condominio.orm.r2dbc.config;

import io.r2dbc.h2.H2ConnectionConfiguration;
import io.r2dbc.h2.H2ConnectionFactory;
import io.r2dbc.postgresql.PostgresqlConnectionConfiguration;
import io.r2dbc.postgresql.PostgresqlConnectionFactory;
import io.r2dbc.spi.ConnectionFactory;

public class R2DBCConnectionFactory {
    
    public static ConnectionFactory createH2ConnectionFactory() {
        return new H2ConnectionFactory(
            H2ConnectionConfiguration.builder()
                .inMemory("condominio")
                .build()
        );
    }
    
    public static ConnectionFactory createPostgreSQLConnectionFactory() {
        return new PostgresqlConnectionFactory(
            PostgresqlConnectionConfiguration.builder()
                .host("localhost")
                .port(5432)
                .database("condominio")
                .username("postgres")
                .password("postgres")
                .build()
        );
    }
}

