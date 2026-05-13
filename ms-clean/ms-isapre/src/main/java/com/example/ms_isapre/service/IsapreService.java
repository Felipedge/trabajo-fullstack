package com.example.ms_isapre.service;

import com.example.ms_isapre.model.Isapre;
import com.example.ms_isapre.repository.IsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class IsapreService {

    private final IsapreRepository repo;

    public IsapreService(IsapreRepository repo) {
        this.repo = repo;
    }

    public List<Isapre> listarTodos() {
        return repo.findAll();
    }

    public Isapre buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Isapre no encontrado: " + id));
    }


    @Transactional
    public Isapre guardar(Isapre e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
