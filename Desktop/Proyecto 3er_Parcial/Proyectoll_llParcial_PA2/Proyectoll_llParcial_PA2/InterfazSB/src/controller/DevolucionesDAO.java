package controller;

import java.util.ArrayList;
import java.util.List;
import bd.ConnectionBD;
import java.sql.*;
import model.Devoluciones;
import java.time.LocalDateTime;

public class DevolucionesDAO {

    public List<Object> getAll() {
        List<Object> lista = new ArrayList<>();
        String sql = "SELECT * FROM devoluciones";

        try (Connection con = ConnectionBD.getConnection();
             Statement stmt = con.createStatement();
             ResultSet resultado = stmt.executeQuery(sql)) {

            while (resultado.next()) {
                Devoluciones d = new Devoluciones(
                    resultado.getInt("id_devolucion"),
                    resultado.getInt("id_prestamo"),
                    resultado.getInt("id_empleado"),
                    resultado.getTimestamp("fecha_devolucion").toLocalDateTime(), // ✅ conversión correcta
                    resultado.getDouble("multa_generada"),
                    resultado.getString("observaciones")
                );
                lista.add(d);
            }

        } catch (SQLException ex) {
            System.err.println("Error al obtener devoluciones: " + ex.getMessage());
        }

        return lista;
    }

    public boolean insert(Object object) {
        Devoluciones d = (Devoluciones) object;
        String sql = "INSERT INTO devoluciones (id_prestamo, id_empleado, fecha_devolucion, multa_generada, observaciones) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, d.getId_prestamo());
            pst.setInt(2, d.getId_empleado());
            pst.setTimestamp(3, Timestamp.valueOf(d.getFecha_devolucion()));
            pst.setDouble(4, d.getMulta_generada());
            pst.setString(5, d.getObservaciones());

            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al insertar devolución: " + ex.getMessage());
        }

        return false;
    }

    public boolean delete(int id_devolucion) {
        String sql = "DELETE FROM devoluciones WHERE id_devolucion = ?";

        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id_devolucion);
            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al eliminar devolución: " + ex.getMessage());
        }

        return false;
    }

    public Object getById(int id_devolucion) {
        String sql = "SELECT * FROM devoluciones WHERE id_devolucion = ?";

        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id_devolucion);
            ResultSet resultado = pst.executeQuery();

            if (resultado.next()) {
                return new Devoluciones(
                    resultado.getInt("id_devolucion"),
                    resultado.getInt("id_prestamo"),
                    resultado.getInt("id_empleado"),
                    resultado.getTimestamp("fecha_devolucion").toLocalDateTime(),
                    resultado.getDouble("multa_generada"),
                    resultado.getString("observaciones")
                );
            }

        } catch (SQLException ex) {
            System.err.println("Error al buscar devolución por ID: " + ex.getMessage());
        }

        return null;
    }
}