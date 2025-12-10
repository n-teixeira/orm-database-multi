package com.condominio.app.javaee.rest;

import com.condominio.app.javaee.service.ApartamentoService;
import com.condominio.core.entity.Apartamento;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/apartamentos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ApartamentoResource {

    @Inject
    private ApartamentoService service;

    @POST
    public Response create(Apartamento apartamento) {
        Apartamento saved = service.save(apartamento);
        return Response.status(Response.Status.CREATED).entity(saved).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        return service.findById(id)
                .map(apt -> Response.ok(apt).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    public Response findAll() {
        List<Apartamento> apartamentos = service.findAll();
        return Response.ok(apartamentos).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Apartamento apartamento) {
        apartamento.setId(id);
        Apartamento updated = service.update(apartamento);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/bloco/{bloco}")
    public Response findByBloco(@PathParam("bloco") String bloco) {
        List<Apartamento> apartamentos = service.findByBloco(bloco);
        return Response.ok(apartamentos).build();
    }
}

