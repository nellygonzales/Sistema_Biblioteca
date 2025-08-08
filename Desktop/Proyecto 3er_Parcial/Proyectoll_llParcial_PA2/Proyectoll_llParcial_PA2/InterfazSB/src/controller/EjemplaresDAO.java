package controller;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import bd.ConnectionBD;
import model.Ejemplares;

public class EjemplaresDAO {
    
    public List<Object> getAll(){
        List<Object> listado = new ArrayList<>();
        String query = "select * from ejemplares;";
        try (Connection con = ConnectionBD.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet resultado = stmt.executeQuery(query);
            while(resultado.next()){
                listado.add(new Ejemplares(resultado.getInt("id_ejemplar"),resultado.getInt("id_libro"),resultado.getString("codigo_ejemplar"),resultado.getString("estado")));
            }        
        }catch(SQLException ex){
            System.err.println("Error al listar ejemplar: " + ex.getMessage());
        }        
        return listado;
    }
    
    public boolean insert(Object object){
        Ejemplares ejemplares = (Ejemplares) object;
        String sql = "INSERT INTO ejemplares (id_libro, codigo_ejemplar, estado) VALUES (?, ?, ? );";
        try (Connection con = ConnectionBD.getConnection()){
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, ejemplares.getId_libro());
            pst.setString(2, ejemplares.getCodigo_ejemplar());
            pst.setString(3, ejemplares.getEstado());
            return pst.executeUpdate()> 0;          
            
        }catch(SQLException ex){
            System.err.println("Error al insertar ejemplar: " + ex.getMessage());
            return false;
        }      
    }
    
    public boolean update(Object object){
    Ejemplares ejemplares = (Ejemplares) object;
    String sql = "UPDATE ejemplares SET id_libro = ?, codigo_ejemplar = ?, estado = ? WHERE id_ejemplar = ?;";
    try (Connection con = ConnectionBD.getConnection()){
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, ejemplares.getId_libro());
        pst.setString(2, ejemplares.getCodigo_ejemplar());
        pst.setString(3, ejemplares.getEstado());
        pst.setInt(4, ejemplares.getId_ejemplar());
        return pst.executeUpdate() > 0;

        }catch(SQLException ex){
            System.err.println("Error al editar ejemplar: " + ex.getMessage());
            return false;
        }      
    }

    
    public boolean delete(int id_ejemplar){        
    String sql = "DELETE FROM ejemplares WHERE id_ejemplar = ?;";
    try (Connection con = ConnectionBD.getConnection()){
        PreparedStatement pst = con.prepareStatement(sql);            
        pst.setInt(1, id_ejemplar);
        return pst.executeUpdate() > 0;         

        }catch(SQLException ex){
            System.err.println("Error al eliminar ejemplar: " + ex.getMessage());
            return false;
        }      
    }
   
    public List<Object> getDisponibles() {
    List<Object> listado = new ArrayList<>();
    String query = "SELECT * FROM ejemplares WHERE estado = 'Disponible';";
    
    try (Connection con = ConnectionBD.getConnection()) {
        Statement stmt = con.createStatement();
        ResultSet resultado = stmt.executeQuery(query);
        
        while (resultado.next()) {
            listado.add(new Ejemplares(
                resultado.getInt("id_ejemplar"),
                resultado.getInt("id_libro"),
                resultado.getString("codigo_ejemplar"),
                resultado.getString("estado")
            ));
        }
        
    } catch (SQLException ex) {
        System.err.println("Error al listar Ejemplares Disponibles: " + ex.getMessage());
    }
    
    return listado;
}

    public void marcarEjemplarDisponiblePorIdPrestamo(int idPrestamo) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void marcarEjemplarComoDisponible(int idEjemplar) {
        String sql = "UPDATE ejemplares SET estado = 'Disponible' WHERE id_ejemplar = ?";
    try (Connection con = ConnectionBD.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {
        pst.setInt(1, idEjemplar);
        pst.executeUpdate();
    } catch (SQLException ex) {
        System.err.println("Error al marcar ejemplar disponible: " + ex.getMessage());
    }
  }
    
    public Object getById_ejemplar(int id_ejemplar){
    String query = "SELECT * FROM ejemplares WHERE id_ejemplar = ?;";
    Ejemplares ejemplares = new Ejemplares();
    try (Connection con = ConnectionBD.getConnection()){
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, id_ejemplar); 
        ResultSet resultado = pst.executeQuery();
        while(resultado.next()){
            ejemplares.setId_ejemplar(resultado.getInt("id_ejemplar"));
            ejemplares.setId_libro(resultado.getInt("id_libro"));
            ejemplares.setCodigo_ejemplar(resultado.getString("codigo_ejemplar"));
            ejemplares.setEstado(resultado.getString("estado"));
        }        
    }catch(SQLException ex){
        System.err.println("Error al obtener ejemplar por ID: " + ex.getMessage());
    }        
    return ejemplares;
}
    }
