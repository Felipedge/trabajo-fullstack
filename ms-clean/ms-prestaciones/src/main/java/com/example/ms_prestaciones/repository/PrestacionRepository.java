package com.example.ms_prestaciones.repository;

import com.example.ms_prestaciones.model.Prestacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PrestacionRepository extends JpaRepository<Prestacion, Long> {
    Optional<Prestacion> findByCodigoFonasa(String codigoFonasa);
    List<Prestacion> findByEspecialidad(String especialidad);
}
