package com.example.ms_descuentos.repository;

import com.example.ms_descuentos.model.LiquidacionSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LiquidacionSeguroRepository extends JpaRepository<LiquidacionSeguro, Long> {
    List<LiquidacionSeguro> findByIdCuenta(Long idCuenta);
}
