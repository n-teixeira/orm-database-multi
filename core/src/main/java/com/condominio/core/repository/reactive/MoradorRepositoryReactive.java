package com.condominio.core.repository.reactive;

import com.condominio.core.entity.Morador;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface MoradorRepositoryReactive {
    
    Mono<Morador> save(Morador morador);
    
    Mono<Morador> findById(Long id);
    
    Flux<Morador> findAll();
    
    Mono<Morador> update(Morador morador);
    
    Mono<Void> delete(Long id);
    
    Flux<Morador> findByApartamentoId(Long apartamentoId);
}

