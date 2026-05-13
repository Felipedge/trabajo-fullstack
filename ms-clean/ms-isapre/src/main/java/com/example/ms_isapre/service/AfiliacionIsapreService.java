package com.example.ms_isapre.service;

import com.example.ms_isapre.model.AfiliacionIsapre;
import com.example.ms_isapre.repository.AfiliacionIsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AfiliacionIsapreService {

    private final AfiliacionIsapreRepository repo;

    public AfiliacionIsapreService(AfiliacionIsapreRepository repo) {
        this.repo = repo;
    }

    public List<AfiliacionIsapre> listarTodos() {
        return repo.findAll();
    }

    public AfiliacionIsapre buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("AfiliacionIsapre no encontrado: " + id));
    }

    public List<AfiliacionIsapre> listarPorPaciente(Long idPaciente) {
        return repo.findByIdPaciente(idPaciente);
    }

    @Transactional
    public AfiliacionIsapre guardar(AfiliacionIsapre e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
