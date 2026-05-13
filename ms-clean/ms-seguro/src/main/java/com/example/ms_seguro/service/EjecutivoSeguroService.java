package com.example.ms_seguro.service;

import com.example.ms_seguro.model.EjecutivoSeguro;
import com.example.ms_seguro.repository.EjecutivoSeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EjecutivoSeguroService {

    private final EjecutivoSeguroRepository repo;

    public EjecutivoSeguroService(EjecutivoSeguroRepository repo) {
        this.repo = repo;
    }

    public List<EjecutivoSeguro> listarTodos() {
        return repo.findAll();
    }

    public EjecutivoSeguro buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("EjecutivoSeguro no encontrado: " + id));
    }

    public List<EjecutivoSeguro> listarActivosPorSeguro(Long idSeguro) {
        return repo.findBySeguroIdSeguroAndEstado(idSeguro, "ACTIVO");
    }

    @Transactional
    public EjecutivoSeguro guardar(EjecutivoSeguro e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
