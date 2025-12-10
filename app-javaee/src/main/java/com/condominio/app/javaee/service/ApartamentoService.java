package com.condominio.app.javaee.service;

import com.condominio.app.javaee.config.ORMQualifier;
import com.condominio.app.javaee.config.ORMType;
import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.ApartamentoRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ApartamentoService {

    @Inject
    @ORMQualifier(ORMType.JPA)
    private ApartamentoRepository repository;

    @Transactional
    public Apartamento save(Apartamento apartamento) {
        return repository.save(apartamento);
    }

    public Optional<Apartamento> findById(Long id) {
        return repository.findById(id);
    }

    public List<Apartamento> findAll() {
        return repository.findAll();
    }

    @Transactional
    public Apartamento update(Apartamento apartamento) {
        return repository.update(apartamento);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(id);
    }

    public List<Apartamento> findByBloco(String bloco) {
        return repository.findByBloco(bloco);
    }
}

