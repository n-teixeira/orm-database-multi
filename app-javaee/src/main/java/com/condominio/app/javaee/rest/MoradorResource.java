package com.condominio.app.javaee.rest;

import com.condominio.app.javaee.service.MoradorService;
import com.condominio.core.entity.Morador;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/moradores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MoradorResource {

    @Inject
    private MoradorService service;

    @POST
    public Response create(Morador morador) {
        Morador saved = service.save(morador);
        return Response.status(Response.Status.CREATED).entity(saved).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Long id) {
        return service.findById(id)
                .map(mor -> Response.ok(mor).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @GET
    public Response findAll() {
        List<Morador> moradores = service.findAll();
        return Response.ok(moradores).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, Morador morador) {
        morador.setId(id);
        Morador updated = service.update(morador);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/apartamento/{apartamentoId}")
    public Response findByApartamentoId(@PathParam("apartamentoId") Long apartamentoId) {
        List<Morador> moradores = service.findByApartamentoId(apartamentoId);
        return Response.ok(moradores).build();
    }
}

