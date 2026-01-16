package com.prueba.alumnos.service;

import com.prueba.alumnos.entity.Materia;
import com.prueba.alumnos.repository.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MateriaService {

    @Autowired
    private MateriaRepository materiaRepository;

    public Materia crearMateria(Materia materia) {
        return materiaRepository.save(materia);
    }

    public List<Materia> listarMaterias() {
        return materiaRepository.findAll();
    }

    public Materia obtenerMateria(Long id) {
        Optional<Materia> m = materiaRepository.findById(id);
        return m.orElse(null);
    }

    public Materia actualizarMateria(Long id, Materia datos) {
        Materia m = obtenerMateria(id);
        if (m != null) {
            m.setNombre(datos.getNombre());
            m.setCodigo(datos.getCodigo());
            m.setCreditos(datos.getCreditos());
            return materiaRepository.save(m);
        }
        return null;
    }

    public void eliminarMateria(Long id) {
        materiaRepository.deleteById(id);
    }
}
