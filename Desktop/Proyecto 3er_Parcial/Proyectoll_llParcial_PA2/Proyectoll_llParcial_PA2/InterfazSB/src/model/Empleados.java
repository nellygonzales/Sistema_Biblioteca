/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Client
 */
public class Empleados {
    
    private int id_empleado;
    private String nombre_empleado;
    private String apellido_empleado;
    private String cargo;
    private Date fecha_contratacion;
    private String identificacion;
    private String email;
    
    public Empleados(){
        
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public String getNombre_empleado() {
        return nombre_empleado;
    }

    public void setNombre_empleado(String nombre_empleado) {
        this.nombre_empleado = nombre_empleado;
    }

    public String getApellido_empleado() {
        return apellido_empleado;
    }

    public void setApellido_empleado(String apellido_empleado) {
        this.apellido_empleado = apellido_empleado;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Date getFecha_contratacion() {
        return fecha_contratacion;
    }

    public void setFecha_contratacion(Date fecha_contratacion) {
        this.fecha_contratacion = fecha_contratacion;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Empleados(int id_empleado, String nombre_empleado, String apellido_empleado, String cargo, Date fecha_contratacion, String identificacion, String email) {
        this.id_empleado = id_empleado;
        this.nombre_empleado = nombre_empleado;
        this.apellido_empleado = apellido_empleado;
        this.cargo = cargo;
        this.fecha_contratacion = fecha_contratacion;
        this.identificacion = identificacion;
        this.email = email;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + this.id_empleado;
        hash = 37 * hash + Objects.hashCode(this.nombre_empleado);
        hash = 37 * hash + Objects.hashCode(this.apellido_empleado);
        hash = 37 * hash + Objects.hashCode(this.cargo);
        hash = 37 * hash + Objects.hashCode(this.fecha_contratacion);
        hash = 37 * hash + Objects.hashCode(this.identificacion);
        hash = 37 * hash + Objects.hashCode(this.email);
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
        final Empleados other = (Empleados) obj;
        if (this.id_empleado != other.id_empleado) {
            return false;
        }
        if (!Objects.equals(this.nombre_empleado, other.nombre_empleado)) {
            return false;
        }
        if (!Objects.equals(this.apellido_empleado, other.apellido_empleado)) {
            return false;
        }
        if (!Objects.equals(this.cargo, other.cargo)) {
            return false;
        }
        if (!Objects.equals(this.identificacion, other.identificacion)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        return Objects.equals(this.fecha_contratacion, other.fecha_contratacion);
    }

    @Override
    public String toString() {
        return id_empleado + " - " + nombre_empleado;
    }

    
 }
