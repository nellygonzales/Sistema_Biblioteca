/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;

/**
 *
 * @author Client
 */
public class Ejemplares {
    
    private int id_ejemplar;
    private int id_libro;
    private String codigo_ejemplar;
    private String estado;
    
    public Ejemplares(){
        
    }

    public int getId_ejemplar() {
        return id_ejemplar;
    }

    public void setId_ejemplar(int id_ejemplar) {
        this.id_ejemplar = id_ejemplar;
    }

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public String getCodigo_ejemplar() {
        return codigo_ejemplar;
    }

    public void setCodigo_ejemplar(String codigo_ejemplar) {
        this.codigo_ejemplar = codigo_ejemplar;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Ejemplares(int id_ejemplar, int id_libro, String codigo_ejemplar, String estado) {
        this.id_ejemplar = id_ejemplar;
        this.id_libro = id_libro;
        this.codigo_ejemplar = codigo_ejemplar;
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 59 * hash + this.id_ejemplar;
        hash = 59 * hash + this.id_libro;
        hash = 59 * hash + Objects.hashCode(this.codigo_ejemplar);
        hash = 59 * hash + Objects.hashCode(this.estado);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Ejemplares other = (Ejemplares) obj;
        if (this.id_ejemplar != other.id_ejemplar) {
            return false;
        }
        if (this.id_libro != other.id_libro) {
            return false;
        }
        if (!Objects.equals(this.codigo_ejemplar, other.codigo_ejemplar)) {
            return false;
        }
        return Objects.equals(this.estado, other.estado);
    }

    
    
}
