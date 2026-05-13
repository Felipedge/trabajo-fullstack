package com.example.ms_seguro.repository;

import com.example.ms_seguro.model.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SeguroRepository extends JpaRepository<Seguro, Long> {
    Optional<Seguro> findByRutSeguro(String rutSeguro);
}
