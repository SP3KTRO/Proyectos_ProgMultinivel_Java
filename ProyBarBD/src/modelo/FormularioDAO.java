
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
    Bebidas objBeb;

    public FormularioDAO(Formulario objFrm) {
        this.objFrm = objFrm;
    }
    
    public FormularioDAO() {
        this.objFrm = new Formulario();
    }
    
    public Formulario getObjFrm() {
        return objFrm;
    }

    public void setObjFrm(Formulario objFrm) {
        this.objFrm = objFrm;
    }
    
    public Bebidas getObjBeb() {
        return objBeb;
    }

    public void setObjBeb(Bebidas objBeb) {
        this.objBeb = objBeb;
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
            ListaBebidas lib = new ListaBebidas();
            PreparedStatement consulta = null;
            conexion.conectar();
            String comando= "insert into formulario values(?,?,?,?,?,?,?,?)";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1,objFrm.getNumF());
            consulta.setString(2,objFrm.getObjP().getNombreP());
            consulta.setString(3,objFrm.getObjP().getIdP());
            consulta.setString(4,objBeb.getNomProd());
            consulta.setInt(5,objBeb.getPrecio());
            consulta.setInt(6,objBeb.getCant());
            consulta.setDouble(7,objBeb.getvalorProd());
            consulta.setInt(8,lib.total());
            consulta.execute();
            mensaje="Se registro exitosamente la factura...";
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
            String comando= "update formulario set Nombre=?, Producto=?, PrecioUnitario=?, Cantidad=?"+
                            " where NumFac='"+objFrm.getNumF()+"'";
            consulta=conexion.getConexion().prepareStatement(comando);
            consulta.setString(1,objFrm.getObjP().getNombreP());
            consulta.setString(2,objBeb.getNomProd());
            consulta.setInt(3,objBeb.getPrecio());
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
                            " where NumFac='"+objFrm.getNumF()+"'";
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