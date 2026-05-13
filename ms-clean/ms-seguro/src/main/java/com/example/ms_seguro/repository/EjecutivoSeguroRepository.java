package com.example.ms_seguro.repository;

import com.example.ms_seguro.model.EjecutivoSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EjecutivoSeguroRepository extends JpaRepository<EjecutivoSeguro, Long> {
    List<EjecutivoSeguro> findBySeguroIdSeguroAndEstado(Long idSeguro, String estado);
}
