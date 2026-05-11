package trabajo.ms_atencion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Prestacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idPrestacion;
    private String descPrestacion;
    private int valorPrestacion;

    public Prestacion() {
        this.idPrestacion =(long)(0);
        this.descPrestacion="";
        this.valorPrestacion=0;

    }

    public long getIdPrestacion() {
        return idPrestacion;
    }

    public void setIdPrestacion(long idPrestacion) {
        this.idPrestacion = idPrestacion;
    }

    public String getDescPrestacion() {
        return descPrestacion;
    }

    public void setDescPrestacion(String descPrestacion) {
        this.descPrestacion = descPrestacion;
    }

    public int getValorPrestacion() {
        return valorPrestacion;
    }

    public void setValorPrestacion(int valorPrestacion) {
        this.valorPrestacion = valorPrestacion;
    }
    
}

