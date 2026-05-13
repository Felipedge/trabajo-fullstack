package com.example.ms_prestaciones.service;

import com.example.ms_prestaciones.model.Prestacion;
import com.example.ms_prestaciones.repository.PrestacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PrestacionService {

    private final PrestacionRepository repo;

    public PrestacionService(PrestacionRepository repo) {
        this.repo = repo;
    }

    public List<Prestacion> listarTodos() {
        return repo.findAll();
    }

    public Prestacion buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Prestacion no encontrado: " + id));
    }

    public List<Prestacion> listarPorEspecialidad(String especialidad) {
        return repo.findByEspecialidad(especialidad);
    }

    @Transactional
    public Prestacion guardar(Prestacion e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
