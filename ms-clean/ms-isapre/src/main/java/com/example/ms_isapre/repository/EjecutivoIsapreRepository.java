package com.example.ms_isapre.repository;

import com.example.ms_isapre.model.EjecutivoIsapre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EjecutivoIsapreRepository extends JpaRepository<EjecutivoIsapre, Long> {
    List<EjecutivoIsapre> findByIsapreIdIsapreAndEstado(Long idIsapre, String estado);
}
