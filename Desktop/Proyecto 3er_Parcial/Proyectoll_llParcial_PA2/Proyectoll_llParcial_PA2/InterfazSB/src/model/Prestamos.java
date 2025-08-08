/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Client
 */
public class Prestamos {
    private int id_prestamo;
    private int id_ejemplar;
    private int id_usuario;
    private int id_empleado;
    
    public Prestamos(){
        
    }

    public Prestamos(int aInt, int aInt0, int aInt1, LocalDate toLocalDate, LocalDate toLocalDate0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId_prestamo() {
        return id_prestamo;
    }

    public void setId_prestamo(int id_prestamo) {
        this.id_prestamo = id_prestamo;
    }

    public int getId_ejemplar() {
        return id_ejemplar;
    }

    public void setId_ejemplar(int id_ejemplar) {
        this.id_ejemplar = id_ejemplar;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public Date getFecha_prestamo() {
        return fecha_prestamo;
    }

    public void setFecha_prestamo(Date fecha_prestamo) {
        this.fecha_prestamo = fecha_prestamo;
    }

    public Date getFecha_devolucion_esperada() {
        return fecha_devolucion_esperada;
    }

    public void setFecha_devolucion_esperada(Date fecha_devolucion_esperada) {
        this.fecha_devolucion_esperada = fecha_devolucion_esperada;
    }
    private Date fecha_prestamo;
    private Date fecha_devolucion_esperada;

    public Prestamos(int id_prestamo, int id_ejemplar, int id_usuario, int id_empleado, Date fecha_prestamo, Date fecha_devolucion_esperada) {
        this.id_prestamo = id_prestamo;
        this.id_ejemplar = id_ejemplar;
        this.id_usuario = id_usuario;
        this.id_empleado = id_empleado;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion_esperada = fecha_devolucion_esperada;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + this.id_prestamo;
        hash = 97 * hash + this.id_ejemplar;
        hash = 97 * hash + this.id_usuario;
        hash = 97 * hash + this.id_empleado;
        hash = 97 * hash + Objects.hashCode(this.fecha_prestamo);
        hash = 97 * hash + Objects.hashCode(this.fecha_devolucion_esperada);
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
        final Prestamos other = (Prestamos) obj;
        if (this.id_prestamo != other.id_prestamo) {
            return false;
        }
        if (this.id_ejemplar != other.id_ejemplar) {
            return false;
        }
        if (this.id_usuario != other.id_usuario) {
            return false;
        }
        if (this.id_empleado != other.id_empleado) {
            return false;
        }
        if (!Objects.equals(this.fecha_prestamo, other.fecha_prestamo)) {
            return false;
        }
        return Objects.equals(this.fecha_devolucion_esperada, other.fecha_devolucion_esperada);
    }        

    public void setFecha_entrega(LocalDateTime toLocalDateTime) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setId_libro(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public String toString() {
        return String.valueOf(id_prestamo);
}
    
}
