package com.example.ms_usuarios.service;

import com.example.ms_usuarios.model.Paciente;
import com.example.ms_usuarios.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repo;

    public PacienteService(PacienteRepository repo) {
        this.repo = repo;
    }

    public List<Paciente> listarTodos() {
        return repo.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado: " + id));
    }

    public java.util.Optional<Paciente> buscarPorRut(String rut) {
        return repo.findByRut(rut);
    }

    @Transactional
    public Paciente guardar(Paciente e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
