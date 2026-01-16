package com.prueba.alumnos.service;

import com.prueba.alumnos.entity.Alumno;
import com.prueba.alumnos.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlumnoService {

    @Autowired
    private AlumnoRepository alumnoRepository;

    // Crear alumno
    public Alumno crearAlumno(Alumno alumno) {
        return alumnoRepository.save(alumno);
    }

    // Listar todos los alumnos
    public List<Alumno> listarAlumnos() {
        return alumnoRepository.findAll();
    }

    // Buscar alumno por id
    public Alumno obtenerAlumno(Long id) {
        Optional<Alumno> a = alumnoRepository.findById(id);
        return a.orElse(null);
    }

    // Actualizar alumno
    public Alumno actualizarAlumno(Long id, Alumno datos) {
        Alumno a = obtenerAlumno(id);
        if (a != null) {
            a.setNombre(datos.getNombre());
            a.setApellido(datos.getApellido());
            a.setEmail(datos.getEmail());
            a.setFechaNacimiento(datos.getFechaNacimiento());
            return alumnoRepository.save(a);
        }
        return null;
    }

    // Eliminar alumno
    public void eliminarAlumno(Long id) {
        alumnoRepository.deleteById(id);
    }
}
