package com.condominio.app.spring.service;

import com.condominio.core.entity.Morador;
import com.condominio.core.repository.MoradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MoradorService {

    @Autowired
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

