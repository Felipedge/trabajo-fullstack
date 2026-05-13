package com.example.ms_direccion.service;

import com.example.ms_direccion.model.Comuna;
import com.example.ms_direccion.repository.ComunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ComunaService {

    private final ComunaRepository repo;

    public ComunaService(ComunaRepository repo) {
        this.repo = repo;
    }

    public List<Comuna> listarTodas() {
        return repo.findAll();
    }

    public Comuna buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Comuna no encontrada: " + id));
    }

    public List<Comuna> listarPorCiudad(Long idCiudad) {
        return repo.findByCiudadIdCiudad(idCiudad);
    }

    @Transactional
    public Comuna guardar(Comuna comuna) {
        return repo.save(comuna);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
