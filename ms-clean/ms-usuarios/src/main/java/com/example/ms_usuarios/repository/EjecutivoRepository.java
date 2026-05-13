package com.example.ms_usuarios.repository;

import com.example.ms_usuarios.model.Ejecutivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EjecutivoRepository extends JpaRepository<Ejecutivo, Long> {
    List<Ejecutivo> findByTipoEjecutivo(String tipo);
}
