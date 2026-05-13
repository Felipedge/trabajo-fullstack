package com.example.ms_clinica.service;

import com.example.ms_clinica.model.Clinica;
import com.example.ms_clinica.repository.ClinicaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ClinicaService {

    private final ClinicaRepository repo;

    public ClinicaService(ClinicaRepository repo) {
        this.repo = repo;
    }

    public List<Clinica> listarTodos() {
        return repo.findAll();
    }

    public Clinica buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Clinica no encontrado: " + id));
    }


    @Transactional
    public Clinica guardar(Clinica e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
