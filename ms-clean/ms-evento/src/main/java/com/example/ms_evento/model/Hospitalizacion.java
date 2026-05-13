package com.example.ms_evento.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "hospitalizacion")
public class Hospitalizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHospitalizacion;

    @Column(nullable = false)
    private Long idPaciente;

    @Column(nullable = false)
    private Long idClinica;

    @Column(nullable = false)
    private Long idHabitacion;

    @Column(nullable = false)
    private LocalDate fechaIngreso;

    private LocalDate fechaAlta;

    private Integer diasCama = 0;

    @Column(length = 500)
    private String diagnosticoIngreso;

    @Column(length = 500)
    private String diagnosticoEgreso;

    @Column(length = 20)
    private String estado = "EN_CURSO";

    public Hospitalizacion() {}

    public Long getIdHospitalizacion() { return idHospitalizacion; }
    public void setIdHospitalizacion(Long idHospitalizacion) { this.idHospitalizacion = idHospitalizacion; }
    public Long getIdPaciente() { return idPaciente; }
    public void setIdPaciente(Long idPaciente) { this.idPaciente = idPaciente; }
    public Long getIdClinica() { return idClinica; }
    public void setIdClinica(Long idClinica) { this.idClinica = idClinica; }
    public Long getIdHabitacion() { return idHabitacion; }
    public void setIdHabitacion(Long idHabitacion) { this.idHabitacion = idHabitacion; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }
    public Integer getDiasCama() { return diasCama; }
    public void setDiasCama(Integer diasCama) { this.diasCama = diasCama; }
    public String getDiagnosticoIngreso() { return diagnosticoIngreso; }
    public void setDiagnosticoIngreso(String diagnosticoIngreso) { this.diagnosticoIngreso = diagnosticoIngreso; }
    public String getDiagnosticoEgreso() { return diagnosticoEgreso; }
    public void setDiagnosticoEgreso(String diagnosticoEgreso) { this.diagnosticoEgreso = diagnosticoEgreso; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
