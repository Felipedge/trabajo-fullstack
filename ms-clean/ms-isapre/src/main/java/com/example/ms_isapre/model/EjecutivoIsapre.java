package com.example.ms_isapre.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;

@Entity
@Table(name = "ejecutivo_isapre",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_ejecutivo", "id_isapre"}))
public class EjecutivoIsapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEjecutivoIsapre;

    @Column(nullable = false)
    private Long idEjecutivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_isapre", nullable = false)
    private Isapre isapre;

    @Column(nullable = false)
    private LocalDate fechaAsignacion = LocalDate.now();

    @Column(length = 20)
    private String estado = "ACTIVO";

    public EjecutivoIsapre() {}

    public Long getIdEjecutivoIsapre() { return idEjecutivoIsapre; }
    public void setIdEjecutivoIsapre(Long idEjecutivoIsapre) { this.idEjecutivoIsapre = idEjecutivoIsapre; }
    public Long getIdEjecutivo() { return idEjecutivo; }
    public void setIdEjecutivo(Long idEjecutivo) { this.idEjecutivo = idEjecutivo; }
    public Isapre getIsapre() { return isapre; }
    public void setIsapre(Isapre isapre) { this.isapre = isapre; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate fechaAsignacion) { this.fechaAsignacion = fechaAsignacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
