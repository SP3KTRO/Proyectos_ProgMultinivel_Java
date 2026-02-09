
package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author AngelDarkerZ
 */
public class FormularioDAO {

    Formulario objFrm;

    public FormularioDAO(Formulario objFrm) {
        this.objFrm = objFrm;
    }
    
    public FormularioDAO() {
        this.objFrm = new Formulario();
    }
    
    //getter and setter
    public Formulario getObjFrm() {
        return objFrm;
    }

    public void setObjFrm(Formulario objFrm) {
        this.objFrm = objFrm;
    }
    
    
    //Tabla de formulario
    public DefaultTableModel consultarFac(){
         DefaultTableModel plantilla= new DefaultTableModel();
         ConexionBD con= new ConexionBD();
        try {
            con.conectar();
            Statement consulta= con.getConexion().createStatement();
            ResultSet datos= consulta.executeQuery("select * from formulario");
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
    
        public String insertarFac(){
        String mensaje="";
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "insert into formulario values(?,?,?,?,?,?,?,?,?,?,?)";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1,objFrm.getNroF());
            consulta.setString(2,objFrm.getTipoV());
            consulta.setString(3,objFrm.getUsuario().getNombre());
            consulta.setString(4,objFrm.getUsuario().getId());
            consulta.setString(5,objFrm.getUsuario().getEmail());
            consulta.setString(6,objFrm.getUsuario().getTelefono());
            consulta.setString(7,objFrm.getVehi().getMarca());
            consulta.setString(8,objFrm.getVehi().getPlaca());
            consulta.setInt(9,objFrm.getVehi().getModelo());
            consulta.setDouble(10,objFrm.getVehi().getValor());
            consulta.setDouble(11,objFrm.getVehi().impuesto());
            consulta.execute();
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar insertar...\n"+ex;
        }
      return mensaje;  
    }
        
    public String actualizarFac(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "update formulario set tipo=?, nombre=?, id=?, email=?, telefono=?, marca=?, placa=?, modelo=?, valor=?, impuesto=?"+
                            " where nroF='"+objFrm.getNroF()+"'";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1,objFrm.getUsuario().getNombre());
            consulta.setString(2,objFrm.getTipoV());
            consulta.setString(3,objFrm.getUsuario().getId());
            consulta.setString(4,objFrm.getUsuario().getEmail());
            consulta.setString(5,objFrm.getUsuario().getTelefono());
            consulta.setString(6,objFrm.getVehi().getMarca());
            consulta.setString(7,objFrm.getVehi().getPlaca());
            consulta.setInt(8,objFrm.getVehi().getModelo());
            consulta.setDouble(9,objFrm.getVehi().getValor());
            consulta.setDouble(10,objFrm.getVehi().impuesto());
            consulta.execute();
            mensaje="Actualización exitosa...";
            consulta.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
           mensaje="Error al intentar actualizar...\n"+ex;
        }
      return mensaje;  
    }
    public String eliminarFac(){
        String mensaje=""; 
        try {
            ConexionBD conexion=new ConexionBD();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "delete from formulario"+
                            " where nroF='"+objFrm.getNroF()+"'";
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
    
    @Override
    public String toString() {
        return objFrm.toString();
    }
    
}