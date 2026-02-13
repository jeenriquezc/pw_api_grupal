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
import uce.edu.ec.grupo6.api.application.CitaMedicaService;
import uce.edu.ec.grupo6.api.domain.CitaMedica;
import uce.edu.ec.grupo6.api.domain.CitaMedica.EstadoCita;

@Path("/citas")
@RolesAllowed("admin")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CitaMedicaResource {

    @Inject
    private CitaMedicaService citaMedicaService;

    @POST
    @Path("/crear")
    public Response crear(CitaMedica citaMedica) {
        CitaMedica citaCreada = citaMedicaService.crear(citaMedica);
        return Response.status(Response.Status.CREATED).entity(citaCreada).build();
    }

    @GET
    @Path("/todas")
    public List<CitaMedica> listarTodas(@QueryParam("soloActivas") boolean soloActivas) {
        if (soloActivas) {
            return citaMedicaService.listarActivas();
        }
        return citaMedicaService.listarTodas();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        CitaMedica cita = citaMedicaService.buscarPorId(id);
        if (cita == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(cita).build();
    }

    @GET
    @Path("/doctor/{doctorId}")
    public List<CitaMedica> listarPorDoctor(@PathParam("doctorId") Long doctorId) {
        return citaMedicaService.listarPorDoctor(doctorId);
    }

    @GET
    @Path("/paciente/{pacienteId}")
    public List<CitaMedica> listarPorPaciente(@PathParam("pacienteId") Long pacienteId) {
        return citaMedicaService.listarPorPaciente(pacienteId);
    }

    @PUT
    @Path("/actualizar/{id}")
    public Response actualizar(@PathParam("id") Long id, CitaMedica citaMedica) {
        CitaMedica citaActualizada = citaMedicaService.actualizar(id, citaMedica);
        return Response.status(209).entity(citaActualizada).build();
    }

    @PATCH
    @Path("/{id}/cancelar")
    public Response cancelar(@PathParam("id") Long id) {
        CitaMedica citaCancelada = citaMedicaService.cancelar(id);
        return Response.ok(citaCancelada).build();
    }

    @PATCH
    @Path("/{id}/completar")
    public Response completar(@PathParam("id") Long id) {
        CitaMedica citaCompletada = citaMedicaService.completar(id);
        return Response.ok(citaCompletada).build();
    }

    @PATCH
    @Path("/{id}/estado")
    public Response cambiarEstado(@PathParam("id") Long id, @QueryParam("estado") EstadoCita estado) {
        CitaMedica citaActualizada = citaMedicaService.cambiarEstado(id, estado);
        return Response.ok(citaActualizada).build();
    }

    @DELETE
    @Path("/borrar/{id}")
    public void eliminarFisicamente(@PathParam("id") Long id) {
        citaMedicaService.eliminarFisicamente(id);
    }
}
