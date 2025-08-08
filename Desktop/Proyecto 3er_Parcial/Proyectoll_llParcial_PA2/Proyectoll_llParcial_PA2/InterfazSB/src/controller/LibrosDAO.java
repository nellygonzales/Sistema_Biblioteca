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
import model.Libros;

/**
 *
 * @author Grupo9
 */
public class LibrosDAO {
    
    public List<Object> getAll(){
        List<Object> listado = new ArrayList<>();
        String query = "select * from libros;";
        try (Connection con = ConnectionBD.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet resultado = stmt.executeQuery(query);
            while(resultado.next()){
                listado.add(new Libros(resultado.getInt("id_libro"),resultado.getString("titulo"),resultado.getString("isbn"),resultado.getInt("ano_publicacion"),resultado.getInt("id_categoria")));
            }        
        }catch(SQLException ex){
            System.err.println("Error al listar libro: " + ex.getMessage());
        }        
        return listado;
    }
    
    public boolean insert(Object object){
        Libros libros = (Libros) object;
        String sql = "INSERT INTO libros (titulo, isbn, ano_publicacion, id_categoria) VALUES (?, ?, ?, ?);";
        try (Connection con = ConnectionBD.getConnection()){
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, libros.getTitulo());
            pst.setString(2, libros.getIsbn());
            pst.setInt(3, libros.getAno_publicacion());
            pst.setInt(4, libros.getId_categoria());
            return pst.executeUpdate()> 0;          
            
        }catch(SQLException ex){
            System.err.println("Error al insertar libro: " + ex.getMessage());
            return false;
        }      
    }
    
    public boolean update(Object object){
    Libros libros = (Libros) object;
    String sql = "UPDATE libros SET titulo = ?, isbn = ?, ano_publicacion = ?, id_categoria = ? WHERE id_libro = ?;";
    try (Connection con = ConnectionBD.getConnection()){
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, libros.getTitulo());
        pst.setString(2, libros.getIsbn());
        pst.setInt(3, libros.getAno_publicacion());
        pst.setInt(4, libros.getId_categoria());
        pst.setInt(5, libros.getId_libro());
        return pst.executeUpdate() > 0;

    } catch(SQLException ex){
        System.err.println("Error al actualizar libro: " + ex.getMessage());
        return false;
    }
}

    
    public boolean delete(int id_libro){        
        String sql = "DELETE FROM libros WHERE id_libro = ?;";
        try (Connection con = ConnectionBD.getConnection()){
            PreparedStatement pst = con.prepareStatement(sql);            
            pst.setInt(1, id_libro);
            return pst.executeUpdate()> 0;         
            
        }catch(SQLException ex){
            System.err.println("Error al eliminar libro: " + ex.getMessage());
            return false;
        }      
    }
    
    public Object getById_libro(int id_libro){        
        String query = "SELECT * FROM libros WHERE id_libro = ?;";
        Libros libros = new Libros();
        try (Connection con = ConnectionBD.getConnection()){
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id_libro);            
            ResultSet resultado = pst.executeQuery();
            while(resultado.next()){
                libros.setId_libro(resultado.getInt("id_libro"));
                libros.setTitulo(resultado.getString("titulo"));
                libros.setIsbn(resultado.getString("isbn"));
                libros.setAno_publicacion(resultado.getInt("ano_publicacion"));
                libros.setId_categoria(resultado.getInt("id_categoria"));
            }        
        }catch(SQLException ex){
            System.err.println("Error al listar libro: " + ex.getMessage());
        }        
        return libros;
    }

}