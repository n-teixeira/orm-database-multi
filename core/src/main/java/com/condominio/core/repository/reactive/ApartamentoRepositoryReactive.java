package com.condominio.core.repository.reactive;

import com.condominio.core.entity.Apartamento;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ApartamentoRepositoryReactive {
    
    Mono<Apartamento> save(Apartamento apartamento);
    
    Mono<Apartamento> findById(Long id);
    
    Flux<Apartamento> findAll();
    
    Mono<Apartamento> update(Apartamento apartamento);
    
    Mono<Void> delete(Long id);
    
    Flux<Apartamento> findByBloco(String bloco);
}

