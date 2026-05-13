package com.example.ms_isapre.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "isapre")
public class Isapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idIsapre;

    @Column(nullable = false, unique = true, length = 12)
    private String rutIsapre;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(length = 20)
    private String codigoRegulador;

    private Long idComuna;

    @Column(length = 20)
    private String telefonoContacto;

    public Isapre() {}

    public Long getIdIsapre() { return idIsapre; }
    public void setIdIsapre(Long idIsapre) { this.idIsapre = idIsapre; }
    public String getRutIsapre() { return rutIsapre; }
    public void setRutIsapre(String rutIsapre) { this.rutIsapre = rutIsapre; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigoRegulador() { return codigoRegulador; }
    public void setCodigoRegulador(String codigoRegulador) { this.codigoRegulador = codigoRegulador; }
    public Long getIdComuna() { return idComuna; }
    public void setIdComuna(Long idComuna) { this.idComuna = idComuna; }
    public String getTelefonoContacto() { return telefonoContacto; }
    public void setTelefonoContacto(String telefonoContacto) { this.telefonoContacto = telefonoContacto; }
}
