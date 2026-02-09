/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Modelo.Conexion;
import Modelo.ListaProductos;
import Modelo.Productos;
import Vista.Entrada;
import Vista.frmProductos;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author AngelDarkerZ
 */
public class ControladorArch implements ActionListener{
    
    frmProductos frmP;
    ListaProductos listaP;

    public ControladorArch(frmProductos frmP, ListaProductos listaP) {
        this.frmP = frmP;
        this.listaP = listaP;
    }
    
    public ControladorArch(){
    
        this.frmP = new frmProductos();
        this.listaP = new ListaProductos();
    
    }
    
    public void iniciar(){
    
        frmP.setTitle("Productos con JTable");
        frmP.setLocationRelativeTo(null);
        frmP.getTxtCod().setEnabled(false);
        frmP.getBtnArch().addActionListener(this);
        frmP.getBtnReg().addActionListener(this);
        frmP.setVisible(true);
    
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource().equals(frmP.getBtnArch())){
        
            try {
                limpiarTabla();
                Conexion con = new Conexion();
                /* 
                Trabajo de caja de dialogo
                JOptionPane.showMessageDialog(frmP,
                        "Contenido archivo \n" + con.leerDatos());
                */
                String [] productos = con.leerDatos().split("\n");
                for (String producto : productos) {
                   Object prod [] = producto.split(";");
                   Productos objP = new Productos(prod[0].toString() , 
                                                  prod[1].toString(), 
                                                  Double.parseDouble((String)prod[2]), 
                                                  Integer.parseInt((String)prod[3]));
                    agregarProductos(objP, frmP.getjTblDatos());
                   /*Metodo de escritura en una tabla
                   DefaultTableModel pt = (DefaultTableModel) frmP.getjTblDatos().getModel();
                   pt.addRow(prod);*/
                }
{}
                
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frmP, 
                        "Error de I/O en archivo...");
            }
        
        }if(e.getSource().equals(frmP.getBtnReg())){
        
            Productos objP = new Productos();
            try{
            
                objP.setDescP(frmP.getTxtName().getText());
                objP.setPrecioP(Double.parseDouble(frmP.getTxtPre().getText()));
                objP.setCantP(Integer.parseInt(frmP.getTxtCant().getText()));
                frmP.getTxtCod().setText(objP.getCodP());
                Conexion con = new Conexion();
                try {
                    con.EscribeDatos(objP.datosA());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frmP, 
                        "Error de Escritura en archivo...");
                }
                listaP.getListaP().add(objP);
                agregarProductos(objP, frmP.getjTblDatos());
                JOptionPane.showMessageDialog(frmP, objP.toString() + 
                                              "\nSub Total: "+ objP.valorPago() +
                                              "\nIVA: "+ objP.IVA());

            }catch(NumberFormatException er){
            
                //JOptionPane.showMessageDialog(frmP, "Error: "+er.toString);
                //JOptionPane.showMessageDialog(frmP, "Error: "+er.getMessage());
                String [] dato = er.getMessage().split(":");
                JOptionPane.showMessageDialog(frmP, "Error en dato númerico: " + dato[1]);
                
            }
            
        }

    }
    
    public void agregarProductos(Productos pRod, JTable tabla){
    
        Object datos[] = {pRod.getCodP(), pRod.getDescP(), pRod.getPrecioP(), pRod.getCantP(), pRod.valorPago()};
        DefaultTableModel pt = (DefaultTableModel) tabla.getModel();
        pt.addRow(datos);
    
    }
    
    public void limpiarTabla(){
        DefaultTableModel pt = (DefaultTableModel) frmP.getjTblDatos().getModel();
        for (int i = 0; i < pt.getRowCount(); i++) {
            pt.removeRow(i);
            i-=1;
        }
    }
    
}
