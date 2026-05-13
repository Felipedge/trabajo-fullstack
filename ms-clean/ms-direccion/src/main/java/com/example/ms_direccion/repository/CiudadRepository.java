package com.example.ms_direccion.repository;

import com.example.ms_direccion.model.Ciudad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CiudadRepository extends JpaRepository<Ciudad, Long> {
    List<Ciudad> findByRegionIdRegion(Long idRegion);
}
