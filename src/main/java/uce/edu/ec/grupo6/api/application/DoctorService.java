package uce.edu.ec.grupo6.api.application;

import java.util.ArrayList;
import java.util.List;

import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.grupo6.api.application.Representation.DoctorRepresentation;
import uce.edu.ec.grupo6.api.domain.Doctor;
import uce.edu.ec.grupo6.api.intrastructure.DoctorRepository;

@ApplicationScoped
public class DoctorService {
    @Inject
    private DoctorRepository doctorRepository;

    @Transactional
    public DoctorRepresentation guardar(DoctorRepresentation doctorRepre) {
        Doctor doctor = this.mapperToDoctor(doctorRepre);

        this.doctorRepository.persist(doctor);

        return this.mapperToDR(doctor);
    }

    public List<DoctorRepresentation> listarTodos() {
        List<DoctorRepresentation> listaRepre = new ArrayList<>();
        for (Doctor doc : this.doctorRepository.listAll(Sort.by("id"))) {
            listaRepre.add(this.mapperToDR(doc));
        }
        return listaRepre;
    }

    public DoctorRepresentation consultarPorId(Long id) {
        Doctor doc = this.doctorRepository.findById(id);
        return (doc != null) ? this.mapperToDR(doc) : null;
    }

    @Transactional
    public DoctorRepresentation actualizar(Long id, DoctorRepresentation doctorRepre) {
        // buscar la entidad original directamente
        Doctor doc = this.doctorRepository.findById(id);

        if (doc == null) {
            return null;
        }

        // actualizar el estado de la entidad gestionada por Hibernate
        doc.setNombre(doctorRepre.nombre);
        doc.setApellido(doctorRepre.apellido);
        doc.setNro_licencia(doctorRepre.nro_licencia);
        doc.setEstado(doctorRepre.estado);
        doc.setEspecialidad(doctorRepre.especialidad);

        return this.mapperToDR(doc);
    }

    @Transactional
    public boolean eliminar(Long id) {
        return this.doctorRepository.deleteById(id);
    }

    private DoctorRepresentation mapperToDR(Doctor doctor) {
        DoctorRepresentation docRepre = new DoctorRepresentation();
        docRepre.id = doctor.getId();
        docRepre.nombre = doctor.getNombre();
        docRepre.apellido = doctor.getApellido();
        docRepre.nro_licencia = doctor.getNro_licencia();
        docRepre.estado = doctor.getEstado();
        docRepre.especialidad = doctor.getEspecialidad();
        return docRepre;
    }

    private Doctor mapperToDoctor(DoctorRepresentation docRepre) {
        Doctor doctor = new Doctor();

        doctor.setNombre(docRepre.nombre);
        doctor.setApellido(docRepre.apellido);
        doctor.setNro_licencia(docRepre.nro_licencia);
        doctor.setEstado(docRepre.estado);
        doctor.setEspecialidad(docRepre.especialidad);
        return doctor;
    }
}
