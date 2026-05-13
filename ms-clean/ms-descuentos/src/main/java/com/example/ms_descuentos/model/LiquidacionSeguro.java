package com.example.ms_descuentos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "liquidacion_seguro")
public class LiquidacionSeguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLiquidacionSeguro;

    @Column(nullable = false)
    private Long idCuenta;

    @Column(nullable = false)
    private Long idEjecutivoSeguro;

    @Column(nullable = false)
    private Long idPoliza;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal montoCubierto;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeAplicado;

    @Column(nullable = false)
    private LocalDate fechaLiquidacion = LocalDate.now();

    @Column(length = 20)
    private String estado = "APROBADA";

    @Column(length = 500)
    private String observaciones;

    public LiquidacionSeguro() {}

    public Long getIdLiquidacionSeguro() { return idLiquidacionSeguro; }
    public void setIdLiquidacionSeguro(Long idLiquidacionSeguro) { this.idLiquidacionSeguro = idLiquidacionSeguro; }
    public Long getIdCuenta() { return idCuenta; }
    public void setIdCuenta(Long idCuenta) { this.idCuenta = idCuenta; }
    public Long getIdEjecutivoSeguro() { return idEjecutivoSeguro; }
    public void setIdEjecutivoSeguro(Long idEjecutivoSeguro) { this.idEjecutivoSeguro = idEjecutivoSeguro; }
    public Long getIdPoliza() { return idPoliza; }
    public void setIdPoliza(Long idPoliza) { this.idPoliza = idPoliza; }
    public BigDecimal getMontoCubierto() { return montoCubierto; }
    public void setMontoCubierto(BigDecimal montoCubierto) { this.montoCubierto = montoCubierto; }
    public BigDecimal getPorcentajeAplicado() { return porcentajeAplicado; }
    public void setPorcentajeAplicado(BigDecimal porcentajeAplicado) { this.porcentajeAplicado = porcentajeAplicado; }
    public LocalDate getFechaLiquidacion() { return fechaLiquidacion; }
    public void setFechaLiquidacion(LocalDate fechaLiquidacion) { this.fechaLiquidacion = fechaLiquidacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
