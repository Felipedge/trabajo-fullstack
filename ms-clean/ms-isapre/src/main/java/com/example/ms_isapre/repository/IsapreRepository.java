package com.example.ms_isapre.repository;

import com.example.ms_isapre.model.Isapre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface IsapreRepository extends JpaRepository<Isapre, Long> {
    Optional<Isapre> findByRutIsapre(String rutIsapre);
}
