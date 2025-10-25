package cl.RopaPlus.ropaplus_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class marca {
    @Id
    private String idMarca;
    private String nombreMarca;


    public marca() {
        this.idMarca="";
        this.nombreMarca="";
    }


    public String getIdMarca() {
        return idMarca;
    }


    public void setIdMarca(String idMarca) {
        this.idMarca = idMarca;
    }


    public String getNombreMarca() {
        return nombreMarca;
    }


    public void setNombreMarca(String nombreMarca) {
        this.nombreMarca = nombreMarca;
    }

    

    
}
