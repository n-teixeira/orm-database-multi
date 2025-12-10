package com.condominio.app.webflux.handler;

import com.condominio.app.webflux.service.MoradorServiceReactive;
import com.condominio.core.entity.Morador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class MoradorHandler {

    @Autowired
    private MoradorServiceReactive service;

    public Mono<ServerResponse> create(ServerRequest request) {
        return request.bodyToMono(Morador.class)
            .flatMap(service::save)
            .flatMap(mor -> ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(mor));
    }

    public Mono<ServerResponse> findById(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return service.findById(id)
            .flatMap(mor -> ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(mor))
            .switchIfEmpty(ServerResponse.notFound().build());
    }

    public Mono<ServerResponse> findAll(ServerRequest request) {
        return ServerResponse.ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(service.findAll(), Morador.class);
    }

    public Mono<ServerResponse> update(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return request.bodyToMono(Morador.class)
            .doOnNext(mor -> mor.setId(id))
            .flatMap(service::update)
            .flatMap(mor -> ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(mor));
    }

    public Mono<ServerResponse> delete(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return service.delete(id)
            .then(ServerResponse.noContent().build());
    }

    public Mono<ServerResponse> findByApartamentoId(ServerRequest request) {
        Long apartamentoId = Long.valueOf(request.pathVariable("apartamentoId"));
        return ServerResponse.ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(service.findByApartamentoId(apartamentoId), Morador.class);
    }
}

