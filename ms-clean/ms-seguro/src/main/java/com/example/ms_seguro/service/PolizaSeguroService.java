package com.example.ms_seguro.service;

import com.example.ms_seguro.model.PolizaSeguro;
import com.example.ms_seguro.repository.PolizaSeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PolizaSeguroService {

    private final PolizaSeguroRepository repo;

    public PolizaSeguroService(PolizaSeguroRepository repo) {
        this.repo = repo;
    }

    public List<PolizaSeguro> listarTodos() {
        return repo.findAll();
    }

    public PolizaSeguro buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("PolizaSeguro no encontrado: " + id));
    }

    public List<PolizaSeguro> listarPorPaciente(Long idPaciente) {
        return repo.findByIdPaciente(idPaciente);
    }
    public List<PolizaSeguro> listarVigentesPorPaciente(Long idPaciente) {
        return repo.findByIdPacienteAndEstado(idPaciente, "VIGENTE");
    }

    @Transactional
    public PolizaSeguro guardar(PolizaSeguro e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
