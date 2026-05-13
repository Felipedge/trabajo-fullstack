package com.example.ms_usuarios.service;

import com.example.ms_usuarios.model.Ejecutivo;
import com.example.ms_usuarios.repository.EjecutivoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EjecutivoService {

    private final EjecutivoRepository repo;

    public EjecutivoService(EjecutivoRepository repo) {
        this.repo = repo;
    }

    public List<Ejecutivo> listarTodos() {
        return repo.findAll();
    }

    public Ejecutivo buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ejecutivo no encontrado: " + id));
    }

    public java.util.List<Ejecutivo> listarPorTipo(String tipo) {
        return repo.findByTipoEjecutivo(tipo);
    }

    @Transactional
    public Ejecutivo guardar(Ejecutivo e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
