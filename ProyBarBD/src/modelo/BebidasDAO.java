/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author AngelDarkerZ
 */
public class BebidasDAO {
    
    Bebidas objB;

    public BebidasDAO(Bebidas objB) {
        this.objB = objB;
    }

    public BebidasDAO(){
        this.objB = new Bebidas();
    }
    
    public Bebidas getObjB() {
        return objB;
    }

    public void setObjB(Bebidas objB) {
        this.objB = objB;
    }

    @Override
    public String toString() {
        return objB.toString();
    }
    
    //Tabla de productos
    public DefaultTableModel consultarProd(){
        DefaultTableModel plantilla = new DefaultTableModel();
        ConexionBD con = new ConexionBD();
        try{
            con.conectar();
            Statement consulta = con.getConexion().createStatement();
            ResultSet datos = consulta.executeQuery("select * from productos");
            ResultSetMetaData campos = datos.getMetaData();
           for (int i = 1; i <= campos.getColumnCount(); i++) {
                plantilla.addColumn(campos.getColumnName(i));
            }
            while(datos.next()){
             Object fila[]=new Object[campos.getColumnCount()];
                for (int i = 0; i < campos.getColumnCount(); i++) {
                   fila[i]=datos.getObject(i+1);
                }
                plantilla.addRow(fila);
            }
            datos.close();
            con.getConexion().close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.toString());
        }
        return plantilla;
    }
    
        public String insertarProd(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "insert into productos values(?,?,?,?)";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1, objB.getNomProd());
            consulta.setInt(2, objB.getPrecio());
            consulta.setInt(3, objB.getCant());
            consulta.setDouble(4, objB.getvalorProd());
            consulta.execute();
            mensaje="Se registro exitosamente el producto...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar insertar...\n"+ex;
        }
      return mensaje;  
    }
        
    public String actualizarProd(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "update productos set PrecioUnitario=?, Cantidad=?"+
                            " where Producto='"+objB.getNomProd()+"'";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setInt(1,objB.getPrecio());
            consulta.setInt(2, objB.getCant());
            consulta.execute();
            mensaje="Se actualizo exitosamente la información del producto...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar actualizar...\n"+ex;
        }
      return mensaje;  
    }
    public String eliminarProd(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "delete from productos"+
                            " where Producto='"+objB.getNomProd()+"'";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.execute();
            mensaje="Eliminación exitosa...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar eliminar...\n"+ex;
        }
      return mensaje;
    }
    
}
