package com.example.ms_descuentos.repository;

import com.example.ms_descuentos.model.LiquidacionIsapre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LiquidacionIsapreRepository extends JpaRepository<LiquidacionIsapre, Long> {
    List<LiquidacionIsapre> findByIdCuenta(Long idCuenta);
}
