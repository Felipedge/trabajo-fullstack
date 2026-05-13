package com.example.ms_evento.service;

import com.example.ms_evento.model.DetallePrestacionHosp;
import com.example.ms_evento.repository.DetallePrestacionHospRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DetallePrestacionHospService {

    private final DetallePrestacionHospRepository repo;

    public DetallePrestacionHospService(DetallePrestacionHospRepository repo) {
        this.repo = repo;
    }

    public List<DetallePrestacionHosp> listarPorHospitalizacion(Long idHospitalizacion) {
        return repo.findByHospitalizacionIdHospitalizacion(idHospitalizacion);
    }

    public DetallePrestacionHosp buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Detalle no encontrado: " + id));
    }

    @Transactional
    public DetallePrestacionHosp guardar(DetallePrestacionHosp d) {
        return repo.save(d);
    }
}
