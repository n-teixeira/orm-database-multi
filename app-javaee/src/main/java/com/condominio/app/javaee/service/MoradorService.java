package com.condominio.app.javaee.service;

import com.condominio.app.javaee.config.ORMQualifier;
import com.condominio.app.javaee.config.ORMType;
import com.condominio.core.entity.Morador;
import com.condominio.core.repository.MoradorRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MoradorService {

    @Inject
    @ORMQualifier(ORMType.JPA)
    private MoradorRepository repository;

    @Transactional
    public Morador save(Morador morador) {
        return repository.save(morador);
    }

    public Optional<Morador> findById(Long id) {
        return repository.findById(id);
    }

    public List<Morador> findAll() {
        return repository.findAll();
    }

    @Transactional
    public Morador update(Morador morador) {
        return repository.update(morador);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(id);
    }

    public List<Morador> findByApartamentoId(Long apartamentoId) {
        return repository.findByApartamentoId(apartamentoId);
    }
}

