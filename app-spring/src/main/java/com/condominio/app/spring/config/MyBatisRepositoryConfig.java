package com.condominio.app.spring.config;

import com.condominio.core.repository.ApartamentoRepository;
import com.condominio.core.repository.MoradorRepository;
import com.condominio.orm.mybatis.repository.ApartamentoRepositoryMyBatis;
import com.condominio.orm.mybatis.repository.MoradorRepositoryMyBatis;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.io.IOException;
import java.io.Reader;

@Configuration
@Profile("mybatis")
public class MyBatisRepositoryConfig {

    @Bean
    public SqlSessionFactory sqlSessionFactory() throws IOException {
        Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
        return new SqlSessionFactoryBuilder().build(reader);
    }

    @Bean
    public ApartamentoRepository apartamentoRepository(SqlSessionFactory sqlSessionFactory) {
        return new ApartamentoRepositoryMyBatis(sqlSessionFactory);
    }

    @Bean
    public MoradorRepository moradorRepository(SqlSessionFactory sqlSessionFactory) {
        return new MoradorRepositoryMyBatis(sqlSessionFactory);
    }
}

