package com.example.ms_clinica.repository;

import com.example.ms_clinica.model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {
    List<Habitacion> findByClinicaIdClinicaAndEstado(Long idClinica, String estado);
}
