package com.example.ms_isapre.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ISAPRE")
public class Isapre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_isapre")
    private Long idIsapre;
    
    @Column(unique = true, nullable = false, length = 12)
    private String rut;
    
    @Column(nullable = false)
    private String nombre;
    
    private String direccion;
    private String telefono;
    private String email;
    private String activo;
    
    public Isapre() {
        this.activo = "S";
    }
    
    // Getters y Setters
    public Long getIdIsapre() { return idIsapre; }
    public void setIdIsapre(Long idIsapre) { this.idIsapre = idIsapre; }
    
    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getActivo() { return activo; }
    public void setActivo(String activo) { this.activo = activo; }
    
}