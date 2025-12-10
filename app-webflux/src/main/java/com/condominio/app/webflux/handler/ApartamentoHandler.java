package com.condominio.app.webflux.handler;

import com.condominio.app.webflux.service.ApartamentoServiceReactive;
import com.condominio.core.entity.Apartamento;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class ApartamentoHandler {

    @Autowired
    private ApartamentoServiceReactive service;

    public Mono<ServerResponse> create(ServerRequest request) {
        return request.bodyToMono(Apartamento.class)
            .flatMap(service::save)
            .flatMap(apt -> ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(apt));
    }

    public Mono<ServerResponse> findById(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return service.findById(id)
            .flatMap(apt -> ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(apt))
            .switchIfEmpty(ServerResponse.notFound().build());
    }

    public Mono<ServerResponse> findAll(ServerRequest request) {
        return ServerResponse.ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(service.findAll(), Apartamento.class);
    }

    public Mono<ServerResponse> update(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return request.bodyToMono(Apartamento.class)
            .doOnNext(apt -> apt.setId(id))
            .flatMap(service::update)
            .flatMap(apt -> ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(apt));
    }

    public Mono<ServerResponse> delete(ServerRequest request) {
        Long id = Long.valueOf(request.pathVariable("id"));
        return service.delete(id)
            .then(ServerResponse.noContent().build());
    }

    public Mono<ServerResponse> findByBloco(ServerRequest request) {
        String bloco = request.pathVariable("bloco");
        return ServerResponse.ok()
            .contentType(MediaType.APPLICATION_JSON)
            .body(service.findByBloco(bloco), Apartamento.class);
    }
}

