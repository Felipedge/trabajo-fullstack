package com.example.ms_seguro.service;

import com.example.ms_seguro.model.Seguro;
import com.example.ms_seguro.repository.SeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class SeguroService {

    private final SeguroRepository repo;

    public SeguroService(SeguroRepository repo) {
        this.repo = repo;
    }

    public List<Seguro> listarTodos() {
        return repo.findAll();
    }

    public Seguro buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguro no encontrado: " + id));
    }


    @Transactional
    public Seguro guardar(Seguro e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
