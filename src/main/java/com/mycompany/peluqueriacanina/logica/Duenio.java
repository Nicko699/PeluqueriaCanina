
package com.mycompany.peluqueriacanina.logica;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

//Clase dueño de entidad con sus atributos y métodos get y set
@Entity
public class Duenio implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    private int id_duenio;
    @Basic
    private String nombre_duenio;
    private String cel_duenio;

    public Duenio() {
    }

    public Duenio(int id_duenio, String nombre_duenio, String cel_duenio) {
        this.id_duenio = id_duenio;
        this.nombre_duenio = nombre_duenio;
        this.cel_duenio = cel_duenio;
    }

    public int getId_duenio() {
        return id_duenio;
    }

    public void setId_duenio(int id_duenio) {
        this.id_duenio = id_duenio;
    }

    public String getNombre_duenio() {
        return nombre_duenio;
    }

    public void setNombre_duenio(String nombre_duenio) {
        this.nombre_duenio = nombre_duenio;
    }

    public String getCel_duenio() {
        return cel_duenio;
    }

    public void setCel_duenio(String cel_duenio) {
        this.cel_duenio = cel_duenio;
    }
    
    
}
