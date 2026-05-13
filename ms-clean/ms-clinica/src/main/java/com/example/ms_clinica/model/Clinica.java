package com.example.ms_clinica.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clinica")
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClinica;

    @Column(nullable = false, unique = true, length = 12)
    private String rutClinica;

    @Column(nullable = false, length = 150)
    private String nombre;

    private Long idComuna;

    @Column(length = 150)
    private String calle;

    @Column(length = 10)
    private String numero;

    @Column(length = 20)
    private String telefono;

    public Clinica() {}

    public Long getIdClinica() { return idClinica; }
    public void setIdClinica(Long idClinica) { this.idClinica = idClinica; }
    public String getRutClinica() { return rutClinica; }
    public void setRutClinica(String rutClinica) { this.rutClinica = rutClinica; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Long getIdComuna() { return idComuna; }
    public void setIdComuna(Long idComuna) { this.idComuna = idComuna; }
    public String getCalle() { return calle; }
    public void setCalle(String calle) { this.calle = calle; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
