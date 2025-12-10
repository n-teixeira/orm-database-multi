package com.condominio.orm.mybatis.repository;

import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.ApartamentoRepository;
import com.condominio.orm.mybatis.mapper.ApartamentoMapperMyBatis;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;
import java.util.Optional;

public class ApartamentoRepositoryMyBatis implements ApartamentoRepository {
    
    private SqlSessionFactory sqlSessionFactory;

    public ApartamentoRepositoryMyBatis(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    @Override
    public Apartamento save(Apartamento apartamento) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            ApartamentoMapperMyBatis mapper = session.getMapper(ApartamentoMapperMyBatis.class);
            mapper.insert(apartamento);
            session.commit();
            return apartamento;
        }
    }

    @Override
    public Optional<Apartamento> findById(Long id) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            ApartamentoMapperMyBatis mapper = session.getMapper(ApartamentoMapperMyBatis.class);
            return Optional.ofNullable(mapper.findById(id));
        }
    }

    @Override
    public List<Apartamento> findAll() {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            ApartamentoMapperMyBatis mapper = session.getMapper(ApartamentoMapperMyBatis.class);
            return mapper.findAll();
        }
    }

    @Override
    public Apartamento update(Apartamento apartamento) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            ApartamentoMapperMyBatis mapper = session.getMapper(ApartamentoMapperMyBatis.class);
            mapper.update(apartamento);
            session.commit();
            return apartamento;
        }
    }

    @Override
    public void delete(Long id) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            ApartamentoMapperMyBatis mapper = session.getMapper(ApartamentoMapperMyBatis.class);
            mapper.delete(id);
            session.commit();
        }
    }

    @Override
    public List<Apartamento> findByBloco(String bloco) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            ApartamentoMapperMyBatis mapper = session.getMapper(ApartamentoMapperMyBatis.class);
            return mapper.findByBloco(bloco);
        }
    }
}

