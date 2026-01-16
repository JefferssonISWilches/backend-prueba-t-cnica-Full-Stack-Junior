package com.prueba.alumnos.controller;

import com.prueba.alumnos.entity.Nota;
import com.prueba.alumnos.service.NotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notas")
public class NotaController {

    @Autowired
    private NotaService notaService;

    @PostMapping
    public Nota registrarNota(@RequestBody Nota nota) {
        return notaService.registrarNota(nota);
    }

    @GetMapping
    public List<Nota> listarNotas() {
        return notaService.listarNotas();
    }

    @GetMapping("/alumno/{alumnoId}")
    public List<Nota> listarNotasPorAlumno(@PathVariable Long alumnoId) {
        return notaService.listarNotasPorAlumno(alumnoId);
    }

    @GetMapping("/materia/{materiaId}")
    public List<Nota> listarNotasPorMateria(@PathVariable Long materiaId) {
        return notaService.listarNotasPorMateria(materiaId);
    }

    @GetMapping("/{id}")
    public Nota obtenerNota(@PathVariable Long id) {
        return notaService.obtenerNota(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarNota(@PathVariable Long id) {
        notaService.eliminarNota(id);
    }
}

