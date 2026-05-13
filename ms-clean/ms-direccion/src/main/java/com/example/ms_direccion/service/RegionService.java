package com.example.ms_direccion.service;

import com.example.ms_direccion.model.Region;
import com.example.ms_direccion.repository.RegionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RegionService {

    private final RegionRepository repo;

    public RegionService(RegionRepository repo) {
        this.repo = repo;
    }

    public List<Region> listarTodas() {
        return repo.findAll();
    }

    public Region buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Region no encontrada: " + id));
    }

    @Transactional
    public Region guardar(Region region) {
        return repo.save(region);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
