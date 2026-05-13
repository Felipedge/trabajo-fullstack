package com.example.ms_direccion.service;

import com.example.ms_direccion.model.Ciudad;
import com.example.ms_direccion.repository.CiudadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CiudadService {

    private final CiudadRepository repo;

    public CiudadService(CiudadRepository repo) {
        this.repo = repo;
    }

    public List<Ciudad> listarTodas() {
        return repo.findAll();
    }

    public Ciudad buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ciudad no encontrada: " + id));
    }

    public List<Ciudad> listarPorRegion(Long idRegion) {
        return repo.findByRegionIdRegion(idRegion);
    }

    @Transactional
    public Ciudad guardar(Ciudad ciudad) {
        return repo.save(ciudad);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
