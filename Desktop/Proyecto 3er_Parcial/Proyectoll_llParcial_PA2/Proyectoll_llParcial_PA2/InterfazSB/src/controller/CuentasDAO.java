package controller;

import bd.ConnectionBD;
import util.PasswordUtil;

import java.sql.*;

public class CuentasDAO {

    public boolean validarLogin(String userOrEmail, String plainPassword) {
        String sql = """
            SELECT c.password_hash, c.estado
            FROM cuentas c
            WHERE c.username = ? OR c.correo = ?
            LIMIT 1
        """;
        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, userOrEmail);
            pst.setString(2, userOrEmail);
            try (ResultSet rs = pst.executeQuery()) {
                if (!rs.next()) return false;
                String hash = rs.getString("password_hash");
                String estado = rs.getString("estado");
                if (!"ACTIVO".equalsIgnoreCase(estado)) return false;
                return PasswordUtil.verifyBCrypt(plainPassword, hash);
            }
        } catch (SQLException e) {
            System.err.println("Error validarLogin: " + e.getMessage());
            return false;
        }
    }

    public boolean crearCuenta(int idEmpleado, String username, String correo, String plainPassword, String rol) {
        String sql = "INSERT INTO cuentas(id_empleado, username, correo, password_hash, estado, rol) VALUES(?,?,?,?, 'ACTIVO', ?)";
        String hash = PasswordUtil.hashBCrypt(plainPassword);
        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, idEmpleado);
            pst.setString(2, username);
            pst.setString(3, correo.toLowerCase());
            pst.setString(4, hash);
            pst.setString(5, rol);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error crearCuenta: " + e.getMessage());
            return false;
        }
    }

    // Si necesitas info del usuario luego de loguear (rol, id_empleado)
    public String obtenerRol(String userOrEmail) {
        String sql = "SELECT rol FROM cuentas WHERE username=? OR correo=? LIMIT 1";
        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, userOrEmail);
            pst.setString(2, userOrEmail);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next() ? rs.getString("rol") : null;
            }
        } catch (SQLException e) {
            System.err.println("Error obtenerRol: " + e.getMessage());
            return null;
        }
    }
}
