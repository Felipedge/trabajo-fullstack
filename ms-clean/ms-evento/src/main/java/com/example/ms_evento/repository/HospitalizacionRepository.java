package com.example.ms_evento.repository;

import com.example.ms_evento.model.Hospitalizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HospitalizacionRepository extends JpaRepository<Hospitalizacion, Long> {
    List<Hospitalizacion> findByIdPaciente(Long idPaciente);
    List<Hospitalizacion> findByEstado(String estado);
}
