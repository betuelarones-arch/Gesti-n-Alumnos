package com.tecsup.services;

import com.tecsup.model.entities.Alumno;

import java.util.List;
import java.util.Optional;


public interface AlumnoService {
    List<Alumno> listarTodos();
    Optional<Alumno> buscarPorId(Long id);
    Alumno guardar(Alumno alumno);
    Alumno actualizar(Long id, Alumno alumno);
    void eliminar(Long id);
}