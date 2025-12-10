package com.condominio.app.spring.service;

import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.ApartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ApartamentoService {

    @Autowired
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

