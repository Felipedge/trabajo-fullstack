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
@Table(name = "liquidacion_isapre")
public class LiquidacionIsapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLiquidacionIsapre;

    @Column(nullable = false)
    private Long idCuenta;

    @Column(nullable = false)
    private Long idEjecutivoIsapre;

    @Column(nullable = false)
    private Long idAfiliacion;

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

    public LiquidacionIsapre() {}

    public Long getIdLiquidacionIsapre() { return idLiquidacionIsapre; }
    public void setIdLiquidacionIsapre(Long idLiquidacionIsapre) { this.idLiquidacionIsapre = idLiquidacionIsapre; }
    public Long getIdCuenta() { return idCuenta; }
    public void setIdCuenta(Long idCuenta) { this.idCuenta = idCuenta; }
    public Long getIdEjecutivoIsapre() { return idEjecutivoIsapre; }
    public void setIdEjecutivoIsapre(Long idEjecutivoIsapre) { this.idEjecutivoIsapre = idEjecutivoIsapre; }
    public Long getIdAfiliacion() { return idAfiliacion; }
    public void setIdAfiliacion(Long idAfiliacion) { this.idAfiliacion = idAfiliacion; }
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
