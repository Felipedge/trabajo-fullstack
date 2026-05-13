package com.example.ms_seguro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "seguro")
public class Seguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSeguro;

    @Column(nullable = false, unique = true, length = 12)
    private String rutSeguro;

    @Column(nullable = false, length = 150)
    private String nombreCompania;

    @Column(length = 50)
    private String numeroPolizaBase;

    private Long idComuna;

    @Column(length = 20)
    private String telefonoContacto;

    public Seguro() {}

    public Long getIdSeguro() { return idSeguro; }
    public void setIdSeguro(Long idSeguro) { this.idSeguro = idSeguro; }
    public String getRutSeguro() { return rutSeguro; }
    public void setRutSeguro(String rutSeguro) { this.rutSeguro = rutSeguro; }
    public String getNombreCompania() { return nombreCompania; }
    public void setNombreCompania(String nombreCompania) { this.nombreCompania = nombreCompania; }
    public String getNumeroPolizaBase() { return numeroPolizaBase; }
    public void setNumeroPolizaBase(String numeroPolizaBase) { this.numeroPolizaBase = numeroPolizaBase; }
    public Long getIdComuna() { return idComuna; }
    public void setIdComuna(Long idComuna) { this.idComuna = idComuna; }
    public String getTelefonoContacto() { return telefonoContacto; }
    public void setTelefonoContacto(String telefonoContacto) { this.telefonoContacto = telefonoContacto; }
}
