package com.example.ms_isapre.repository;

import com.example.ms_isapre.model.AfiliacionIsapre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AfiliacionIsapreRepository extends JpaRepository<AfiliacionIsapre, Long> {
    List<AfiliacionIsapre> findByIdPaciente(Long idPaciente);
    Optional<AfiliacionIsapre> findByNumeroContrato(String numeroContrato);
}
