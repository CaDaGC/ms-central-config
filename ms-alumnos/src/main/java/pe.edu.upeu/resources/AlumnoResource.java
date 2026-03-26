package pe.edu.upeu.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.services.AlumnoService;

@Path("/api/alumnos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AlumnoResource {
    @Inject
    AlumnoService service;

    @GET
    public Response getAll() {
        return Response.ok(service.findAll()).build();
    }

    @POST
    public Response create(AlumnoEntity entity) {
        service.save(entity);
        return Response.status(Response.Status.CREATED).build();
    }
}
