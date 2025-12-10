package com.condominio.app.webflux.router;

import com.condominio.app.webflux.handler.ApartamentoHandler;
import com.condominio.app.webflux.handler.MoradorHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class RouterConfig {

    @Bean
    public RouterFunction<ServerResponse> apartamentoRoutes(ApartamentoHandler handler) {
        return RouterFunctions
            .route(POST("/api/apartamentos").and(accept(MediaType.APPLICATION_JSON)), handler::create)
            .andRoute(GET("/api/apartamentos/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::findById)
            .andRoute(GET("/api/apartamentos").and(accept(MediaType.APPLICATION_JSON)), handler::findAll)
            .andRoute(PUT("/api/apartamentos/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::update)
            .andRoute(DELETE("/api/apartamentos/{id}"), handler::delete)
            .andRoute(GET("/api/apartamentos/bloco/{bloco}").and(accept(MediaType.APPLICATION_JSON)), handler::findByBloco);
    }

    @Bean
    public RouterFunction<ServerResponse> moradorRoutes(MoradorHandler handler) {
        return RouterFunctions
            .route(POST("/api/moradores").and(accept(MediaType.APPLICATION_JSON)), handler::create)
            .andRoute(GET("/api/moradores/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::findById)
            .andRoute(GET("/api/moradores").and(accept(MediaType.APPLICATION_JSON)), handler::findAll)
            .andRoute(PUT("/api/moradores/{id}").and(accept(MediaType.APPLICATION_JSON)), handler::update)
            .andRoute(DELETE("/api/moradores/{id}"), handler::delete)
            .andRoute(GET("/api/moradores/apartamento/{apartamentoId}").and(accept(MediaType.APPLICATION_JSON)), handler::findByApartamentoId);
    }
}

