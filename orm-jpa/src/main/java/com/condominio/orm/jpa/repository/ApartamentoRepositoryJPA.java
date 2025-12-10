package com.condominio.orm.jpa.repository;

import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.ApartamentoRepository;
import com.condominio.orm.jpa.entity.ApartamentoJPA;
import com.condominio.orm.jpa.mapper.ApartamentoMapper;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ApartamentoRepositoryJPA implements ApartamentoRepository {
    
    private EntityManager entityManager;

    public ApartamentoRepositoryJPA(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Apartamento save(Apartamento apartamento) {
        ApartamentoJPA jpa = ApartamentoMapper.toJPA(apartamento);
        entityManager.persist(jpa);
        return ApartamentoMapper.toDomain(jpa);
    }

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

    @Override
    public Apartamento update(Apartamento apartamento) {
        ApartamentoJPA jpa = ApartamentoMapper.toJPA(apartamento);
        ApartamentoJPA merged = entityManager.merge(jpa);
        return ApartamentoMapper.toDomain(merged);
    }

    @Override
    public void delete(Long id) {
        ApartamentoJPA jpa = entityManager.find(ApartamentoJPA.class, id);
        if (jpa != null) {
            entityManager.remove(jpa);
        }
    }

    @Override
    public List<Apartamento> findByBloco(String bloco) {
        TypedQuery<ApartamentoJPA> query = entityManager.createQuery(
            "SELECT a FROM ApartamentoJPA a WHERE a.bloco = :bloco", ApartamentoJPA.class);
        query.setParameter("bloco", bloco);
        return query.getResultList().stream()
            .map(ApartamentoMapper::toDomain)
            .collect(Collectors.toList());
    }
}

