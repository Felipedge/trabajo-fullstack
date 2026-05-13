package com.example.ms_evento.repository;

import com.example.ms_evento.model.DetallePrestacionHosp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DetallePrestacionHospRepository extends JpaRepository<DetallePrestacionHosp, Long> {
    List<DetallePrestacionHosp> findByHospitalizacionIdHospitalizacion(Long idHospitalizacion);
}
