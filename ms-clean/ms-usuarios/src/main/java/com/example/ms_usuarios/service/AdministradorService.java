package com.example.ms_usuarios.service;

import com.example.ms_usuarios.model.Administrador;
import com.example.ms_usuarios.repository.AdministradorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AdministradorService {

    private final AdministradorRepository repo;

    public AdministradorService(AdministradorRepository repo) {
        this.repo = repo;
    }

    public List<Administrador> listarTodos() {
        return repo.findAll();
    }

    public Administrador buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado: " + id));
    }

    public java.util.Optional<Administrador> buscarPorEmail(String email) {
        return repo.findByEmail(email);
    }

    @Transactional
    public Administrador guardar(Administrador e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
