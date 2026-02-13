package uce.edu.ec.grupo6.api.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.grupo6.api.application.DoctorService;
import uce.edu.ec.grupo6.api.application.Representation.DoctorRepresentation;

@Path("/doctores")
@RolesAllowed("admin")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class DoctorResource {
    @Inject
    private DoctorService doctorService;

    @POST
    @Path("/crear")
    public Response crear(DoctorRepresentation docRepre) {
        DoctorRepresentation nuevoDoctor = this.doctorService.guardar(docRepre);
        return Response.status(Response.Status.CREATED).entity(nuevoDoctor).build();
    }

    @GET
    @Path("/todos")
    public List<DoctorRepresentation> listarTodos() {
        return this.doctorService.listarTodos();
    }

    @GET
    @Path("/{id}")
    public Response consultarPorId(@PathParam("id") Long id) {
        DoctorRepresentation doctor = this.doctorService.consultarPorId(id);
        if (doctor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(doctor).build();
    }

    @PUT
    @Path("/actualizar/{id}")
    public Response actualizar(@PathParam("id") Long id, DoctorRepresentation docRepre) {
        this.doctorService.actualizar(id, docRepre);
        return Response.status(209).entity(null).build();
    }

    @DELETE
    @Path("/borrar/{id}")
    public void borrar(@PathParam("id") Long id) {
        this.doctorService.eliminar(id);
    }
}
