/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.sql.CallableStatement;
import java.sql.Connection;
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
public class PersonaDAO {
    
    Administrador objAdm;
    Cliente objCli;

    public PersonaDAO(Administrador objAdm, Cliente objCli) {
        this.objAdm = objAdm;
        this.objCli = objCli;
    }

    public PersonaDAO(){
        this.objAdm = new Administrador();
        this.objCli = new Cliente();
    }

    public Administrador getObjAdm() {
        return objAdm;
    }

    public void setObjAdm(Administrador objAdm) {
        this.objAdm = objAdm;
    }

    public Cliente getObjCli() {
        return objCli;
    }

    public void setObjCli(Cliente objCli) {
        this.objCli = objCli;
    }
    

    @Override
    public String toString() {
        return objAdm.toString() + "\n" +
               objCli.toString();
    }
    
    //Tabla de Administrador 
    public DefaultTableModel consultarAdm(){
        DefaultTableModel plantilla= new DefaultTableModel();
        ConexionBD con= new ConexionBD();
        try {
            con.conectar();
            Statement consulta= con.getConexion().createStatement();
            ResultSet datos= consulta.executeQuery("select * from administrador");
            ResultSetMetaData campos=datos.getMetaData();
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
    
    public String insertarAdm(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "insert into administrador values(?,?,?,?)";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1, objAdm.getNombreP());
            consulta.setString(2, objAdm.getIdP());
            consulta.setInt(3, objAdm.getfNac().cantAnios());
            consulta.setInt(4,objAdm.getCodigo());
            consulta.execute();
            mensaje="Se registro exitosamente al administrador...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar insertar...\n"+ex;
        }
      return mensaje;  
    }
        
    public String actualizarAdm(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "update administrador set NombreP=?"+
                            " where idP='"+objAdm.getIdP()+"'";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1,objAdm.getNombreP());
            consulta.execute();
            mensaje="Se actualizo exitosamente la información del administrador...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar actualizar...\n"+ex;
        }
      return mensaje;  
    }
    public String eliminarAdm(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "delete from administrador"+
                            " where idP='"+objAdm.getIdP()+"'";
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
    
    //Tabla de Cliente
    public DefaultTableModel consultarCli(){
         DefaultTableModel plantilla= new DefaultTableModel();
         ConexionBD con= new ConexionBD();
        try {
            con.conectar();
            Statement consulta= con.getConexion().createStatement();
            ResultSet datos= consulta.executeQuery("select * from cliente");
            ResultSetMetaData campos=datos.getMetaData();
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
    
        public String insertarCli(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "insert into cliente values(?,?,?)";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1, objCli.getNombreP());
            consulta.setString(2, objCli.getIdP());
            consulta.setInt(3, objCli.getfNac().cantAnios());
            consulta.execute();
            mensaje="Registro exitoso del cliente...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar insertar el cliente...\n"+ex;
        }
      return mensaje;  
    }
        
    public String actualizarCli(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "update cliente set NombreP=?"+
                            " where idP='"+objCli.getIdP()+"'";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1, objCli.getNombreP());
            consulta.execute();
            mensaje="Actualización exitosa del cliente...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar actualizar...\n"+ex;
        }
      return mensaje;  
    }
    
    public String eliminarCli(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "delete from cliente"+
                            " where idP='"+objCli.getIdP()+"'";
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
