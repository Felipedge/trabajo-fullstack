package com.example.ms_seguro.model;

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
@Table(name = "ejecutivo_seguro",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_ejecutivo", "id_seguro"}))
public class EjecutivoSeguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEjecutivoSeguro;

    @Column(nullable = false)
    private Long idEjecutivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_seguro", nullable = false)
    private Seguro seguro;

    @Column(nullable = false)
    private LocalDate fechaAsignacion = LocalDate.now();

    @Column(length = 20)
    private String estado = "ACTIVO";

    public EjecutivoSeguro() {}

    public Long getIdEjecutivoSeguro() { return idEjecutivoSeguro; }
    public void setIdEjecutivoSeguro(Long idEjecutivoSeguro) { this.idEjecutivoSeguro = idEjecutivoSeguro; }
    public Long getIdEjecutivo() { return idEjecutivo; }
    public void setIdEjecutivo(Long idEjecutivo) { this.idEjecutivo = idEjecutivo; }
    public Seguro getSeguro() { return seguro; }
    public void setSeguro(Seguro seguro) { this.seguro = seguro; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate fechaAsignacion) { this.fechaAsignacion = fechaAsignacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
