package com.prueba.alumnos.service;

import com.prueba.alumnos.entity.Nota;
import com.prueba.alumnos.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotaService {

    @Autowired
    private NotaRepository notaRepository;

    public Nota registrarNota(Nota nota) {
        return notaRepository.save(nota);
    }

    public List<Nota> listarNotas() {
        return notaRepository.findAll();
    }

    public List<Nota> listarNotasPorAlumno(Long alumnoId) {
        return notaRepository.findByAlumnoId(alumnoId);
    }

    public List<Nota> listarNotasPorMateria(Long materiaId) {
        return notaRepository.findByMateriaId(materiaId);
    }

    public void eliminarNota(Long id) {
        notaRepository.deleteById(id);
    }

    public Nota obtenerNota(Long id) {
        Optional<Nota> n = notaRepository.findById(id);
        return n.orElse(null);
    }
}

