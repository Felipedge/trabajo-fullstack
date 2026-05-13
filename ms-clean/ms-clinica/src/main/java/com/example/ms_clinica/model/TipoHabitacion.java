package com.example.ms_clinica.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "tipo_habitacion")
public class TipoHabitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTipoHabitacion;

    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorDia;

    public TipoHabitacion() {}

    public Long getIdTipoHabitacion() { return idTipoHabitacion; }
    public void setIdTipoHabitacion(Long idTipoHabitacion) { this.idTipoHabitacion = idTipoHabitacion; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getValorDia() { return valorDia; }
    public void setValorDia(BigDecimal valorDia) { this.valorDia = valorDia; }
}
