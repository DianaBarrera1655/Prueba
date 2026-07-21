/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Coneccion;

/**
 *
 * @author USER
 */
import java.sql.*;
import javax.swing.JOptionPane;
public class AccessDbConnection {
 
   try {
 Class.forName(“sun.jdbc.odbc.JdbcOdbcDriver”);
 String="JdbcOdbcDriver"=MicrosoftAccessDriver(*.mdb)
 connection con = DriverManager.getConnection(db,",");
 Statement  statement = con.createStatement();
 String sql="insert into prueba(nombre, apellido, cedula, telefono, edad)values"+""+this.nombre.getText[]+""+this.apellido.getText[];+this.cedula.getText[]+""+this.telefono.getText[];+this.edad.getText[];
 s.executeupdate(sql);
 JOptionPane.showMessageDialog(root Pane,"Dato guardado");
 }
    catch (Exception e){
    JOptionPane.showMessageDialog(root Pane,"Error es"+e);       
    
 
 
    
}

    
    
