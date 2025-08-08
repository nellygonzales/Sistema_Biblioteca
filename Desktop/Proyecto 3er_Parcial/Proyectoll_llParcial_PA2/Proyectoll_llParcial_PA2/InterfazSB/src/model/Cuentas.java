package model;

import java.util.Objects;

public class Cuentas {
    private int id_cuenta;
    private int id_empleado;
    private String username;
    private String correo;
    private String password_hash;
    private String estado;
    private String rol;

    public int getId_cuenta() {
        return id_cuenta;
    }

    public void setId_cuenta(int id_cuenta) {
        this.id_cuenta = id_cuenta;
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword_hash() {
        return password_hash;
    }

    public void setPassword_hash(String password_hash) {
        this.password_hash = password_hash;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Cuentas(int id_cuenta, int id_empleado, String username, String correo, String password_hash, String estado, String rol) {
        this.id_cuenta = id_cuenta;
        this.id_empleado = id_empleado;
        this.username = username;
        this.correo = correo;
        this.password_hash = password_hash;
        this.estado = estado;
        this.rol = rol;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 43 * hash + this.id_cuenta;
        hash = 43 * hash + this.id_empleado;
        hash = 43 * hash + Objects.hashCode(this.username);
        hash = 43 * hash + Objects.hashCode(this.correo);
        hash = 43 * hash + Objects.hashCode(this.password_hash);
        hash = 43 * hash + Objects.hashCode(this.estado);
        hash = 43 * hash + Objects.hashCode(this.rol);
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
        final Cuentas other = (Cuentas) obj;
        if (this.id_cuenta != other.id_cuenta) {
            return false;
        }
        if (this.id_empleado != other.id_empleado) {
            return false;
        }
        if (!Objects.equals(this.username, other.username)) {
            return false;
        }
        if (!Objects.equals(this.correo, other.correo)) {
            return false;
        }
        if (!Objects.equals(this.password_hash, other.password_hash)) {
            return false;
        }
        if (!Objects.equals(this.estado, other.estado)) {
            return false;
        }
        return Objects.equals(this.rol, other.rol);
    }
    
}