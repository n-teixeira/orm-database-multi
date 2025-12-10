package com.condominio.orm.r2dbc.repository;

import com.condominio.core.entity.Apartamento;
import com.condominio.core.repository.reactive.ApartamentoRepositoryReactive;
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.Result;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ApartamentoRepositoryR2DBC implements ApartamentoRepositoryReactive {
    
    private final ConnectionFactory connectionFactory;

    public ApartamentoRepositoryR2DBC(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public Mono<Apartamento> save(Apartamento apartamento) {
        String sql = "INSERT INTO apartamento (numero, bloco, andar, metragem) VALUES ($1, $2, $3, $4)";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection -> 
                Mono.from(connection.createStatement(sql)
                    .bind("$1", apartamento.getNumero())
                    .bind("$2", apartamento.getBloco())
                    .bind("$3", apartamento.getAndar())
                    .bind("$4", apartamento.getMetragem())
                    .returnGeneratedValues("id")
                    .execute())
                .flatMap(result -> Mono.from(result.map((row, metadata) -> 
                    row.get("id", Long.class))))
                .doOnNext(apartamento::setId)
                .thenReturn(apartamento)
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Mono<Apartamento> findById(Long id) {
        String sql = "SELECT * FROM apartamento WHERE id = $1";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection ->
                Flux.from(connection.createStatement(sql)
                    .bind("$1", id)
                    .execute())
                .flatMap(result -> result.map((row, metadata) -> 
                    new Apartamento(
                        row.get("id", Long.class),
                        row.get("numero", String.class),
                        row.get("bloco", String.class),
                        row.get("andar", Integer.class),
                        row.get("metragem", Double.class)
                    )))
                .next()
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Flux<Apartamento> findAll() {
        String sql = "SELECT * FROM apartamento";
        
        return Mono.from(connectionFactory.create())
            .flatMapMany(connection ->
                Flux.from(connection.createStatement(sql).execute())
                    .flatMap(result -> result.map((row, metadata) -> 
                        new Apartamento(
                            row.get("id", Long.class),
                            row.get("numero", String.class),
                            row.get("bloco", String.class),
                            row.get("andar", Integer.class),
                            row.get("metragem", Double.class)
                        )))
                    .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Mono<Apartamento> update(Apartamento apartamento) {
        String sql = "UPDATE apartamento SET numero = $1, bloco = $2, andar = $3, metragem = $4 WHERE id = $5";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection ->
                Mono.from(connection.createStatement(sql)
                    .bind("$1", apartamento.getNumero())
                    .bind("$2", apartamento.getBloco())
                    .bind("$3", apartamento.getAndar())
                    .bind("$4", apartamento.getMetragem())
                    .bind("$5", apartamento.getId())
                    .execute())
                .flatMap(Result::getRowsUpdated)
                .thenReturn(apartamento)
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Mono<Void> delete(Long id) {
        String sql = "DELETE FROM apartamento WHERE id = $1";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection ->
                Mono.from(connection.createStatement(sql)
                    .bind("$1", id)
                    .execute())
                .flatMap(Result::getRowsUpdated)
                .then()
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Flux<Apartamento> findByBloco(String bloco) {
        String sql = "SELECT * FROM apartamento WHERE bloco = $1";
        
        return Mono.from(connectionFactory.create())
            .flatMapMany(connection ->
                Flux.from(connection.createStatement(sql)
                    .bind("$1", bloco)
                    .execute())
                    .flatMap(result -> result.map((row, metadata) -> 
                        new Apartamento(
                            row.get("id", Long.class),
                            row.get("numero", String.class),
                            row.get("bloco", String.class),
                            row.get("andar", Integer.class),
                            row.get("metragem", Double.class)
                        )))
                    .doFinally(signalType -> connection.close())
            );
    }
}

