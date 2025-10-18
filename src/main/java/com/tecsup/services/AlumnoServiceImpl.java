package com.tecsup.services;

import com.tecsup.model.daos.AlumnoRepository;
import com.tecsup.model.entities.Alumno;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoRepository repo;

    public AlumnoServiceImpl(AlumnoRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Alumno> listarTodos() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Alumno> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Alumno guardar(Alumno alumno) {
        return repo.save(alumno);
    }

    @Override
    public Alumno actualizar(Long id, Alumno alumno) {
        Alumno existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Alumno no encontrado con id: " + id));

        existente.setDni(alumno.getDni());
        existente.setNombres(alumno.getNombres());
        existente.setApellidos(alumno.getApellidos());
        existente.setCorreo(alumno.getCorreo());
        existente.setTelefono(alumno.getTelefono());
        return repo.save(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Alumno no encontrado con id: " + id);
        }
        repo.deleteById(id);
    }
}