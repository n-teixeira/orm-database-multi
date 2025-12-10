package com.condominio.app.webflux.service;

import com.condominio.core.entity.Morador;
import com.condominio.core.repository.reactive.MoradorRepositoryReactive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class MoradorServiceReactive {

    @Autowired
    private MoradorRepositoryReactive repository;

    public Mono<Morador> save(Morador morador) {
        return repository.save(morador);
    }

    public Mono<Morador> findById(Long id) {
        return repository.findById(id);
    }

    public Flux<Morador> findAll() {
        return repository.findAll();
    }

    public Mono<Morador> update(Morador morador) {
        return repository.update(morador);
    }

    public Mono<Void> delete(Long id) {
        return repository.delete(id);
    }

    public Flux<Morador> findByApartamentoId(Long apartamentoId) {
        return repository.findByApartamentoId(apartamentoId);
    }
}

