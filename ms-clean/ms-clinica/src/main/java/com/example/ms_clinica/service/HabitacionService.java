package com.example.ms_clinica.service;

import com.example.ms_clinica.model.Habitacion;
import com.example.ms_clinica.repository.HabitacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class HabitacionService {

    private final HabitacionRepository repo;

    public HabitacionService(HabitacionRepository repo) {
        this.repo = repo;
    }

    public List<Habitacion> listarTodos() {
        return repo.findAll();
    }

    public Habitacion buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Habitacion no encontrado: " + id));
    }

    public List<Habitacion> listarDisponibles(Long idClinica) {
        return repo.findByClinicaIdClinicaAndEstado(idClinica, "DISPONIBLE");
    }
    @org.springframework.transaction.annotation.Transactional
    public Habitacion cambiarEstado(Long id, String estado) {
        Habitacion h = buscarPorId(id);
        h.setEstado(estado);
        return repo.save(h);
    }

    @Transactional
    public Habitacion guardar(Habitacion e) {
        return repo.save(e);
    }

    @Transactional
    public void eliminar(Long id) {
        buscarPorId(id);
        repo.deleteById(id);
    }
}
