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
import model.Empleados;

/**
 *
 * @author Client
 */
public class EmpleadoDAO {
    
    public List<Object> getAll(){
        List<Object> listado = new ArrayList<>();
        String query = "select * from empleados;";
        try (Connection con = ConnectionBD.getConnection()){
            Statement stmt = con.createStatement();
            ResultSet resultado = stmt.executeQuery(query);
            while(resultado.next()){
                listado.add(new Empleados(
                    resultado.getInt("id_empleado"),
                    resultado.getString("nombre_empleado"),
                    resultado.getString("apellido_empleado"),
                    resultado.getString("cargo"),
                    resultado.getDate("fecha_contratacion"),
                    resultado.getString("identificacion"),
                    resultado.getString("email")
                ));
                
            }        
        }catch(SQLException ex){
            System.err.println("Error al listar Empleado: " + ex.getMessage());
        }        
        return listado;
    }
    
}
