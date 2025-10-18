package com.tecsup.services;

import com.tecsup.model.daos.CursoRepository;
import com.tecsup.model.entities.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository dao;

    @Override
    public List<Curso> listar() {
        return (List<Curso>) dao.findAll();
    }

    @Override
    @Transactional
    public void grabar(Curso curso) {
        dao.save(curso);
    }

    @Override
    @Transactional
    public Curso buscar(Integer id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void eliminar(Integer id) {
        dao.deleteById(id);
    }
}
