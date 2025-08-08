/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;
import java.time.LocalDateTime;

/**
 *
 * @author Client
 */
public class Devoluciones {
    
    private int id_devolucion;
    private int id_prestamo;
    private int id_empleado;
    private LocalDateTime fecha_devolucion;
    private double multa_generada;
    private String observaciones;

    public Devoluciones() {
        
    }

    public int getId_devolucion() {
        return id_devolucion;
    }

    public void setId_devolucion(int id_devolucion) {
        this.id_devolucion = id_devolucion;
    }

    public int getId_prestamo() {
        return id_prestamo;
    }

    public void setId_prestamo(int id_prestamo) {
        this.id_prestamo = id_prestamo;
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public LocalDateTime getFecha_devolucion() {
    return fecha_devolucion;
}

    public void setFecha_devolucion(LocalDateTime fecha_devolucion) {
        this.fecha_devolucion = fecha_devolucion;
    }

    public double getMulta_generada() {
        return multa_generada;
    }

    public void setMulta_generada(double multa_generada) {
        this.multa_generada = multa_generada;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Devoluciones(int id_devolucion, int id_prestamo, int id_empleado, LocalDateTime fecha_devolucion, double multa_generada, String observaciones) {
        this.id_devolucion = id_devolucion;
        this.id_prestamo = id_prestamo;
        this.id_empleado = id_empleado;
        this.fecha_devolucion = fecha_devolucion;
        this.multa_generada = multa_generada;
        this.observaciones = observaciones;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + this.id_devolucion;
        hash = 97 * hash + this.id_prestamo;
        hash = 97 * hash + this.id_empleado;
        hash = 97 * hash + Objects.hashCode(this.fecha_devolucion);
        hash = 97 * hash + (int) (Double.doubleToLongBits(this.multa_generada) ^ (Double.doubleToLongBits(this.multa_generada) >>> 32));
        hash = 97 * hash + Objects.hashCode(this.observaciones);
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
        final Devoluciones other = (Devoluciones) obj;
        if (this.id_devolucion != other.id_devolucion) {
            return false;
        }
        if (this.id_prestamo != other.id_prestamo) {
            return false;
        }
        if (this.id_empleado != other.id_empleado) {
            return false;
        }
        if (Double.doubleToLongBits(this.multa_generada) != Double.doubleToLongBits(other.multa_generada)) {
            return false;
        }
        if (!Objects.equals(this.observaciones, other.observaciones)) {
            return false;
        }
        return Objects.equals(this.fecha_devolucion, other.fecha_devolucion);
    }
    
}
