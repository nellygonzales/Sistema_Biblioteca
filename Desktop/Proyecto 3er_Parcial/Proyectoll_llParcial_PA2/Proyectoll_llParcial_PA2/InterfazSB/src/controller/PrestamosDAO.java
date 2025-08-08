package controller;

import java.util.ArrayList;
import java.util.List;
import bd.ConnectionBD;
import java.sql.*;
import model.Prestamos;
import model.Devoluciones;

/**
 * DAO para manejar operaciones de la tabla Prestamos y Devoluciones
 */
public class PrestamosDAO {

    // Listar devoluciones registradas
public List<Object> getAll() {
    List<Object> listado = new ArrayList<>();
    String query = "SELECT * FROM prestamos";  // ← prestamos, no devoluciones
    try (Connection con = ConnectionBD.getConnection();
         Statement stmt = con.createStatement();
         ResultSet resultado = stmt.executeQuery(query)) {

        while (resultado.next()) {
        listado.add(new Prestamos(
         resultado.getInt("id_prestamo"),
         resultado.getInt("id_ejemplar"),
          resultado.getInt("id_usuario"),
          resultado.getInt("id_empleado"),
          resultado.getTimestamp("fecha_prestamo"),       // ← aquí ya no hay .toLocalDateTime()
          resultado.getDate     ("fecha_devolucion_esperada")
));

        }
    } catch (SQLException ex) {
        System.err.println("Error al listar préstamos: " + ex.getMessage());
    }
    return listado;
}


    // Obtener préstamos aún no devueltos
    public List<Object> getDevoluciones() {
        List<Object> listado = new ArrayList<>();
        String query = "SELECT * FROM prestamos WHERE id_prestamo NOT IN (SELECT id_prestamo FROM devoluciones);";
        System.out.println("Ejecutando query: " + query);  
        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet resultado = pst.executeQuery()) {

            while (resultado.next()) {
                Prestamos p = new Prestamos(
                    resultado.getInt("id_prestamo"),
                    resultado.getInt("id_ejemplar"),
                    resultado.getInt("id_usuario"),
                    resultado.getInt("id_empleado"),
                    resultado.getTimestamp("fecha_prestamo"),
                    resultado.getDate("fecha_devolucion_esperada")
                );
                listado.add(p);
                System.out.println("Préstamo encontrado: " + p.getId_prestamo());  
            }
        } catch (SQLException ex) {
            System.err.println("Error al listar préstamos no devueltos: " + ex.getMessage());
        }
        System.out.println("Total préstamos no devueltos: " + listado.size());
        return listado;
    }

    // --------------------------------------
    // MÉTODOS DE PRÉSTAMOS
    // --------------------------------------

    public boolean insert(Object object) {
        Prestamos prestamos = (Prestamos) object;
        String sql = "INSERT INTO prestamos (id_ejemplar, id_usuario, id_empleado, fecha_prestamo, fecha_devolucion_esperada) VALUES (?, ?, ?, ?, ?);";

        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, prestamos.getId_ejemplar());
            pst.setInt(2, prestamos.getId_usuario());
            pst.setInt(3, prestamos.getId_empleado());
            pst.setTimestamp(4, new Timestamp(prestamos.getFecha_prestamo().getTime()));
            pst.setDate(5, new Date(prestamos.getFecha_devolucion_esperada().getTime()));

            int resultado = pst.executeUpdate();
            if (resultado > 0) {
                actualizarEstadoEjemplar(prestamos.getId_ejemplar(), "Prestado");
                return true;
            }

        } catch (SQLException ex) {
            System.err.println("Error al insertar préstamo: " + ex.getMessage());
        }
        return false;
    }

    public boolean update(Object object) {
        Prestamos prestamos = (Prestamos) object;
        String sql = "UPDATE prestamos SET id_ejemplar = ?, id_usuario = ?, id_empleado = ?, fecha_prestamo = ?, fecha_devolucion_esperada = ? WHERE id_prestamo = ?;";

        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, prestamos.getId_ejemplar());
            pst.setInt(2, prestamos.getId_usuario());
            pst.setInt(3, prestamos.getId_empleado());
            pst.setTimestamp(4, new Timestamp(prestamos.getFecha_prestamo().getTime()));
            pst.setDate(5, new Date(prestamos.getFecha_devolucion_esperada().getTime()));
            pst.setInt(6, prestamos.getId_prestamo());

            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al actualizar préstamo: " + ex.getMessage());
        }
        return false;
    }

    public boolean delete(int id_prestamo) {
        String sql = "DELETE FROM prestamos WHERE id_prestamo = ?;";
        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id_prestamo);
            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al eliminar préstamo: " + ex.getMessage());
        }
        return false;
    }

    public Object getById_prestamo(int id_prestamo) {
        String query = "SELECT * FROM prestamos WHERE id_prestamo = ?;";
        Prestamos prestamos = new Prestamos();

        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, id_prestamo);
            ResultSet resultado = pst.executeQuery();

            if (resultado.next()) {
                prestamos.setId_prestamo(resultado.getInt("id_prestamo"));
                prestamos.setId_ejemplar(resultado.getInt("id_ejemplar"));
                prestamos.setId_usuario(resultado.getInt("id_usuario"));
                prestamos.setId_empleado(resultado.getInt("id_empleado"));
                prestamos.setFecha_prestamo(resultado.getTimestamp("fecha_prestamo"));
                prestamos.setFecha_devolucion_esperada(resultado.getDate("fecha_devolucion_esperada"));
            }

        } catch (SQLException ex) {
            System.err.println("Error al obtener préstamo por ID: " + ex.getMessage());
        }
        return prestamos;
    }

    private void actualizarEstadoEjemplar(int idEjemplar, String nuevoEstado) {
        String sql = "UPDATE ejemplares SET estado = ? WHERE id_ejemplar = ?;";
        try (Connection con = ConnectionBD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, nuevoEstado);
            pst.setInt(2, idEjemplar);
            pst.executeUpdate();

        } catch (SQLException ex) {
            System.err.println("Error al actualizar estado del ejemplar: " + ex.getMessage());
        }
    }
}