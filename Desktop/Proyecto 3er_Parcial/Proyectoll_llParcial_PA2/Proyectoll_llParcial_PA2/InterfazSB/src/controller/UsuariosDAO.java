/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import bd.ConnectionBD;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import model.Usuarios;

/**
 *
 * @author Grupo9
 */
public class UsuariosDAO {

    public List<Object> getAll() {
        List<Object> listado = new ArrayList<>();
        String query = "SELECT * FROM usuarios;";
        try (Connection con = ConnectionBD.getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet resultado = stmt.executeQuery(query);
            while (resultado.next()) {
                listado.add(new Usuarios(
                        resultado.getInt("id_usuario"),
                        resultado.getString("nombre_usuario"),
                        resultado.getString("apellido_usuario"),
                        resultado.getString("tipo_usuario"),
                        resultado.getString("identificacion"),
                        resultado.getString("email"),
                        resultado.getString("telefono")
                ));
            }
        } catch (SQLException ex) {
            System.err.println("Error al listar usuarios: " + ex.getMessage());
        }
        return listado;
    }

    public boolean insert(Object object) {
        Usuarios usuario = (Usuarios) object;
        String sql = "INSERT INTO usuarios (nombre_usuario, apellido_usuario, tipo_usuario, identificacion, email, telefono) VALUES (?, ?, ?, ?, ?, ?);";
        try (Connection con = ConnectionBD.getConnection()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, usuario.getNombre_usuario());
            pst.setString(2, usuario.getApellido_usuario());
            pst.setString(3, usuario.getTipo_usuario());
            pst.setString(4, usuario.getIdentificacion());
            pst.setString(5, usuario.getEmail());
            pst.setString(6, usuario.getTelefono());
            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al insertar usuario: " + ex.getMessage());
            return false;
        }
    }

    public boolean update(Object object) {
        Usuarios usuario = (Usuarios) object;
        String sql = "UPDATE usuarios SET nombre_usuario = ?, apellido_usuario = ?, tipo_usuario = ?, identificacion = ?, email = ?, telefono = ? WHERE id_usuario = ?;";
        try (Connection con = ConnectionBD.getConnection()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, usuario.getNombre_usuario());
            pst.setString(2, usuario.getApellido_usuario());
            pst.setString(3, usuario.getTipo_usuario());
            pst.setString(4, usuario.getIdentificacion());
            pst.setString(5, usuario.getEmail());
            pst.setString(6, usuario.getTelefono());
            pst.setInt(7, usuario.getId_usuario());
            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al actualizar usuario: " + ex.getMessage());
            return false;
        }
    }

    public boolean delete(int id_usuario) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?;";
        try (Connection con = ConnectionBD.getConnection()) {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id_usuario);
            return pst.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al eliminar usuario: " + ex.getMessage());
            return false;
        }
    }

    public Object getById_usuario(int id_usuario) {
        String query = "SELECT * FROM usuarios WHERE id_usuario = ?;";
        Usuarios usuario = new Usuarios();
        try (Connection con = ConnectionBD.getConnection()) {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id_usuario);
            ResultSet resultado = pst.executeQuery();
            while (resultado.next()) {
                usuario.setId_usuario(resultado.getInt("id_usuario"));
                usuario.setNombre_usuario(resultado.getString("nombre_usuario"));
                usuario.setApellido_usuario(resultado.getString("apellido_usuario"));
                usuario.setTipo_usuario(resultado.getString("tipo_usuario"));
                usuario.setIdentificacion(resultado.getString("identificacion"));
                usuario.setEmail(resultado.getString("email"));
                usuario.setTelefono(resultado.getString("telefono"));
            }
        } catch (SQLException ex) {
            System.err.println("Error al obtener usuario por ID: " + ex.getMessage());
        }
        return usuario;
    }
}
