package com.condominio.app.webflux.service;

import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.reactive.ApartamentoRepositoryReactive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ApartamentoServiceReactive {

    @Autowired
    private ApartamentoRepositoryReactive repository;

    public Mono<Apartamento> save(Apartamento apartamento) {
        return repository.save(apartamento);
    }

    public Mono<Apartamento> findById(Long id) {
        return repository.findById(id);
    }

    public Flux<Apartamento> findAll() {
        return repository.findAll();
    }

    public Mono<Apartamento> update(Apartamento apartamento) {
        return repository.update(apartamento);
    }

    public Mono<Void> delete(Long id) {
        return repository.delete(id);
    }

    public Flux<Apartamento> findByBloco(String bloco) {
        return repository.findByBloco(bloco);
    }
}

