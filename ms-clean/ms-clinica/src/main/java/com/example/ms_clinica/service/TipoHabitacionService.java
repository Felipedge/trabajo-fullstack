package com.example.ms_clinica.service;

import com.example.ms_clinica.model.TipoHabitacion;
import com.example.ms_clinica.repository.TipoHabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TipoHabitacionService {

    private final TipoHabitacionRepository repo;

    public TipoHabitacionService(TipoHabitacionRepository repo) {
        this.repo = repo;
    }

    public List<TipoHabitacion> listarTodos() {
        return repo.findAll();
    }

    public TipoHabitacion buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoHabitacion no encontrado: " + id));
    }


    @Transactional
    public TipoHabitacion guardar(TipoHabitacion e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
