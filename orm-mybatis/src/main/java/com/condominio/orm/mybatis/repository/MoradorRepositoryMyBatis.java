package com.condominio.orm.mybatis.repository;

import com.condominio.core.entity.Morador;
import com.condominio.core.repository.MoradorRepository;
import com.condominio.orm.mybatis.mapper.MoradorMapperMyBatis;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;
import java.util.Optional;

public class MoradorRepositoryMyBatis implements MoradorRepository {
    
    private SqlSessionFactory sqlSessionFactory;

    public MoradorRepositoryMyBatis(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    @Override
    public Morador save(Morador morador) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            MoradorMapperMyBatis mapper = session.getMapper(MoradorMapperMyBatis.class);
            mapper.insert(morador);
            session.commit();
            return morador;
        }
    }

    @Override
    public Optional<Morador> findById(Long id) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            MoradorMapperMyBatis mapper = session.getMapper(MoradorMapperMyBatis.class);
            return Optional.ofNullable(mapper.findById(id));
        }
    }

    @Override
    public List<Morador> findAll() {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            MoradorMapperMyBatis mapper = session.getMapper(MoradorMapperMyBatis.class);
            return mapper.findAll();
        }
    }

    @Override
    public Morador update(Morador morador) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            MoradorMapperMyBatis mapper = session.getMapper(MoradorMapperMyBatis.class);
            mapper.update(morador);
            session.commit();
            return morador;
        }
    }

    @Override
    public void delete(Long id) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            MoradorMapperMyBatis mapper = session.getMapper(MoradorMapperMyBatis.class);
            mapper.delete(id);
            session.commit();
        }
    }

    @Override
    public List<Morador> findByApartamentoId(Long apartamentoId) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            MoradorMapperMyBatis mapper = session.getMapper(MoradorMapperMyBatis.class);
            return mapper.findByApartamentoId(apartamentoId);
        }
    }
}

