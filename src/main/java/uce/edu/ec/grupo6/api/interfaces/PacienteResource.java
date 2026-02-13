package uce.edu.ec.grupo6.api.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.grupo6.api.application.PacienteService;
import uce.edu.ec.grupo6.api.application.Representation.PacienteRepresentation;

@Path("/pacientes")
@RolesAllowed("admin")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PacienteResource {

    @Inject
    private PacienteService pacienteService;

    @GET
    @Path("/todos")
    public List<PacienteRepresentation> listarTodos() {
        return this.pacienteService.listarTodos();
    }

    @GET
    @Path("/buscarPorCedula")
    public List<PacienteRepresentation> buscarPorCedula(@QueryParam("cedula") String cedula) {
        return this.pacienteService.buscarPorCedula(cedula);
    }

    @GET
    @Path("/{id}")
    public Response consultarPorId(@PathParam("id") Integer id) {
        PacienteRepresentation paciente = this.pacienteService.consultarPorId(id);
        if (paciente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(paciente).build();
    }

    @POST
    @Path("/crear")
    public Response crear(PacienteRepresentation pac) {
        this.pacienteService.crear(pac);
        return Response.status(Response.Status.CREATED).entity(pac).build();
    }

    @PUT
    @Path("/actualizar/{id}")
    public Response actualizar(@PathParam("id") Integer id, PacienteRepresentation pac) {
        this.pacienteService.actualizar(id, pac);
        return Response.status(209).entity(null).build();
    }

    @PATCH
    @Path("/actualizarParcial/{id}")
    public Response actualizarParcial(@PathParam("id") Integer id, PacienteRepresentation pac) {
        this.pacienteService.actualizarParcial(id, pac);
        return Response.status(209).entity(null).build();
    }

    @DELETE
    @Path("/borrar/{id}")
    public void borrar(@PathParam("id") Integer id) {
        this.pacienteService.eliminar(id);
    }
}
