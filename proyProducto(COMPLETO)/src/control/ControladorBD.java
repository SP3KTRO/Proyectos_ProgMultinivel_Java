/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package control;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

/**
 *
 * @author Principal
 */
public class ControladorBD implements ActionListener{
  Ventana frmP;
  ListaProductos listaP;

public ControladorBD(Ventana frmP , ListaProductos listaP) {
    this.frmP = frmP;
    this.listaP = listaP;
    }

public ControladorBD(){
   this.frmP = new Ventana();
   this.listaP = new ListaProductos();
}

public void iniciar (){
    frmP.setTitle("Productos con JTable");
    frmP.setLocationRelativeTo(null);
    frmP.getTxtCod().setEnabled(false);
    frmP.getBtnRegistrar().addActionListener(this);
    frmP.getBtnBD().addActionListener(this);
    frmP.getBtnActualiza().addActionListener(this);
    frmP.getBtnActualiza().setEnabled(false);
    frmP.getBtnEliminar().addActionListener(this);
    frmP.getBtnEliminar().setEnabled(false);
    frmP.getBtnPDF().addActionListener(this);
    
    frmP.setVisible(true);

}

    @Override
    public void actionPerformed(ActionEvent e) {
        ProductoDAO prodBD = new ProductoDAO();
        
        if(e.getSource().equals(frmP.getBtnPDF())){
            ArchPdf aPdf= new ArchPdf();
            enviarDatosDAO(prodBD, frmP.getTblDatos());
            aPdf.crear_PDF(prodBD.getObjP());
        }
        
        if(e.getSource().equals(frmP.getBtnEliminar())){
            enviarDatosDAO(prodBD, frmP.getTblDatos());
            JOptionPane.showMessageDialog(frmP, prodBD.eliminar());
        }
        
        if(e.getSource().equals(frmP.getBtnActualiza())){
            enviarDatosDAO(prodBD, frmP.getTblDatos());
            JOptionPane.showMessageDialog(frmP,prodBD.actualizar());
        }
        
        if(e.getSource().equals(frmP.getBtnBD())){
            /*
            Conexion con = new Conexion();
            con.conectar();
            JOptionPane.showMessageDialog(frmP, con.getMensaje());
*/
            frmP.getTblDatos().setModel(prodBD.consultar());
            frmP.getBtnActualiza().setEnabled(true);
            frmP.getBtnEliminar().setEnabled(true);
        }
            
        if(e.getSource().equals(frmP.getBtnRegistrar())){
            Producto objP = new Producto();
            try{
            objP.setNom(frmP.getTxtNom().getText());
            objP.setPrecio(Double.parseDouble(frmP.getTxtPre().getText()));
            objP.setCant(Integer.parseInt(frmP.getTxtCant().getText()));
            frmP.getTxtCod().setText(objP.getCod());
            listaP.getListaP().add(objP);
            agregarProductos(objP, frmP.getTblDatos());
            JOptionPane.showMessageDialog(frmP, objP.toString()+
                               "\nSub Total: "+objP.valorPago()+
                               "\nIVA"+objP.IVA()); 
            prodBD.setObjP(objP);// Agregar el objeto al DAO
            //JOptionPane.showMessageDialog(frmP,prodBD.insertar());
            JOptionPane.showMessageDialog(frmP,prodBD.insertar2());
            }catch(NumberFormatException ex){
               // JOptionPane.showMessageDialog(frmP, "Error: "+ex.toString());
               // JOptionPane.showMessageDialog(frmP, "Error: "+ex.getMessage());
               String []dato = ex.getMessage().split(":");
               JOptionPane.showMessageDialog(frmP, 
                       "Error en dato númerico: "+ dato[1]);
            }
        }
    }
    
    public void enviarDatosDAO(ProductoDAO objP, JTable tabla){
        int fila=tabla.getSelectedRow();
        objP.setObjP(new Producto(tabla.getValueAt(fila, 0).toString(),
                     tabla.getValueAt(fila, 1).toString(),
                     Double.parseDouble(tabla.getValueAt(fila, 2).toString()),
                     Integer.parseInt(tabla.getValueAt(fila, 3).toString())));
    }
    
    public void agregarProductos(Producto prod, JTable tabla){
        Object datos[]= {prod.getCod(),prod.getNom(),prod.getPrecio(),
                         prod.getCant(), prod.valorPago()};
        DefaultTableModel plantilla = (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    
    public void Control(){
        for (Object Control : frmP.getContentPane().getComponents()){
            if (Control instanceof JTextField){
                ((JTextField)Control).setText("");
            }
        }
    }
   
}
