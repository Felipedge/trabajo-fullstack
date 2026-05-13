package com.example.ms_facturacion.repository;

import com.example.ms_facturacion.model.DetalleCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DetalleCuentaRepository extends JpaRepository<DetalleCuenta, Long> {
    Optional<DetalleCuenta> findByIdHospitalizacion(Long idHospitalizacion);
    List<DetalleCuenta> findByEstado(String estado);
}
