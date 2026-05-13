package com.example.ms_seguro.repository;

import com.example.ms_seguro.model.PolizaSeguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PolizaSeguroRepository extends JpaRepository<PolizaSeguro, Long> {
    List<PolizaSeguro> findByIdPaciente(Long idPaciente);
    List<PolizaSeguro> findByIdPacienteAndEstado(Long idPaciente, String estado);
}
