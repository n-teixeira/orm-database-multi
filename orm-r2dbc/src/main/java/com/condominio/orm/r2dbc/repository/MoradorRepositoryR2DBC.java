package com.condominio.orm.r2dbc.repository;

import com.condominio.core.entity.Morador;
import com.condominio.core.repository.reactive.MoradorRepositoryReactive;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.Result;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MoradorRepositoryR2DBC implements MoradorRepositoryReactive {
    
    private final ConnectionFactory connectionFactory;

    public MoradorRepositoryR2DBC(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public Mono<Morador> save(Morador morador) {
        String sql = "INSERT INTO morador (nome, cpf, telefone, apartamento_id) VALUES ($1, $2, $3, $4)";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection -> 
                Mono.from(connection.createStatement(sql)
                    .bind("$1", morador.getNome())
                    .bind("$2", morador.getCpf())
                    .bind("$3", morador.getTelefone())
                    .bind("$4", morador.getApartamentoId())
                    .returnGeneratedValues("id")
                    .execute())
                .flatMap(result -> Mono.from(result.map((row, metadata) -> 
                    row.get("id", Long.class))))
                .doOnNext(morador::setId)
                .thenReturn(morador)
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Mono<Morador> findById(Long id) {
        String sql = "SELECT * FROM morador WHERE id = $1";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection ->
                Flux.from(connection.createStatement(sql)
                    .bind("$1", id)
                    .execute())
                .flatMap(result -> result.map((row, metadata) -> 
                    new Morador(
                        row.get("id", Long.class),
                        row.get("nome", String.class),
                        row.get("cpf", String.class),
                        row.get("telefone", String.class),
                        row.get("apartamento_id", Long.class)
                    )))
                .next()
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Flux<Morador> findAll() {
        String sql = "SELECT * FROM morador";
        
        return Mono.from(connectionFactory.create())
            .flatMapMany(connection ->
                Flux.from(connection.createStatement(sql).execute())
                    .flatMap(result -> result.map((row, metadata) -> 
                        new Morador(
                            row.get("id", Long.class),
                            row.get("nome", String.class),
                            row.get("cpf", String.class),
                            row.get("telefone", String.class),
                            row.get("apartamento_id", Long.class)
                        )))
                    .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Mono<Morador> update(Morador morador) {
        String sql = "UPDATE morador SET nome = $1, cpf = $2, telefone = $3, apartamento_id = $4 WHERE id = $5";
        
        return Mono.from(connectionFactory.create())
            .flatMap(connection ->
                Mono.from(connection.createStatement(sql)
                    .bind("$1", morador.getNome())
                    .bind("$2", morador.getCpf())
                    .bind("$3", morador.getTelefone())
                    .bind("$4", morador.getApartamentoId())
                    .bind("$5", morador.getId())
                    .execute())
                .flatMap(Result::getRowsUpdated)
                .thenReturn(morador)
                .doFinally(signalType -> connection.close())
            );
    }

    @Override
    public Mono<Void> delete(Long id) {
        String sql = "DELETE FROM morador WHERE id = $1";
        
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
    public Flux<Morador> findByApartamentoId(Long apartamentoId) {
        String sql = "SELECT * FROM morador WHERE apartamento_id = $1";
        
        return Mono.from(connectionFactory.create())
            .flatMapMany(connection ->
                Flux.from(connection.createStatement(sql)
                    .bind("$1", apartamentoId)
                    .execute())
                    .flatMap(result -> result.map((row, metadata) -> 
                        new Morador(
                            row.get("id", Long.class),
                            row.get("nome", String.class),
                            row.get("cpf", String.class),
                            row.get("telefone", String.class),
                            row.get("apartamento_id", Long.class)
                        )))
                    .doFinally(signalType -> connection.close())
            );
    }
}

