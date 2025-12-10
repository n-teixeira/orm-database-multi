package com.condominio.orm.jpa.repository;

import com.condominio.core.entity.Morador;
import com.condominio.core.repository.MoradorRepository;
import com.condominio.orm.jpa.entity.MoradorJPA;
import com.condominio.orm.jpa.mapper.MoradorMapper;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MoradorRepositoryJPA implements MoradorRepository {
    
    private EntityManager entityManager;

    public MoradorRepositoryJPA(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Morador save(Morador morador) {
        MoradorJPA jpa = MoradorMapper.toJPA(morador);
        entityManager.persist(jpa);
        return MoradorMapper.toDomain(jpa);
    }

    @Override
    public Optional<Morador> findById(Long id) {
        MoradorJPA jpa = entityManager.find(MoradorJPA.class, id);
        return Optional.ofNullable(MoradorMapper.toDomain(jpa));
    }

    @Override
    public List<Morador> findAll() {
        TypedQuery<MoradorJPA> query = entityManager.createQuery(
            "SELECT m FROM MoradorJPA m", MoradorJPA.class);
        return query.getResultList().stream()
            .map(MoradorMapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public Morador update(Morador morador) {
        MoradorJPA jpa = MoradorMapper.toJPA(morador);
        MoradorJPA merged = entityManager.merge(jpa);
        return MoradorMapper.toDomain(merged);
    }

    @Override
    public void delete(Long id) {
        MoradorJPA jpa = entityManager.find(MoradorJPA.class, id);
        if (jpa != null) {
            entityManager.remove(jpa);
        }
    }

    @Override
    public List<Morador> findByApartamentoId(Long apartamentoId) {
        TypedQuery<MoradorJPA> query = entityManager.createQuery(
            "SELECT m FROM MoradorJPA m WHERE m.apartamentoId = :apartamentoId", MoradorJPA.class);
        query.setParameter("apartamentoId", apartamentoId);
        return query.getResultList().stream()
            .map(MoradorMapper::toDomain)
            .collect(Collectors.toList());
    }
}

