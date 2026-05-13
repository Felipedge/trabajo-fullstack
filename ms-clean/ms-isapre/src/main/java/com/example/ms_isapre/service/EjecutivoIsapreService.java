package com.example.ms_isapre.service;

import com.example.ms_isapre.model.EjecutivoIsapre;
import com.example.ms_isapre.repository.EjecutivoIsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EjecutivoIsapreService {

    private final EjecutivoIsapreRepository repo;

    public EjecutivoIsapreService(EjecutivoIsapreRepository repo) {
        this.repo = repo;
    }

    public List<EjecutivoIsapre> listarTodos() {
        return repo.findAll();
    }

    public EjecutivoIsapre buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("EjecutivoIsapre no encontrado: " + id));
    }

    public List<EjecutivoIsapre> listarActivosPorIsapre(Long idIsapre) {
        return repo.findByIsapreIdIsapreAndEstado(idIsapre, "ACTIVO");
    }

    @Transactional
    public EjecutivoIsapre guardar(EjecutivoIsapre e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
