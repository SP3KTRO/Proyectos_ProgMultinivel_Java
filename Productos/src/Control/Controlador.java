/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Modelo.ListaProductos;
import Modelo.Productos;
import Vista.Entrada;
import Vista.frmProductos;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author AngelDarkerZ
 */
public class Controlador implements ActionListener{
    
    frmProductos frmP;
    ListaProductos listaP;

    public Controlador(frmProductos frmP, ListaProductos listaP) {
        this.frmP = frmP;
        this.listaP = listaP;
    }
    
    public Controlador(){
    
        this.frmP = new frmProductos();
        this.listaP = new ListaProductos();
    
    }
    
    public void iniciar(){
    
        frmP.setTitle("Productos con JTable");
        frmP.setLocationRelativeTo(null);
        frmP.getTxtCod().setEnabled(false);
        frmP.getBtnReg().addActionListener(this);
        frmP.setVisible(true);
    
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource().equals(frmP.getBtnReg())){
        
            Productos objP = new Productos();
            try{
            
                objP.setDescP(frmP.getTxtName().getText());
                objP.setPrecioP(Double.parseDouble(frmP.getTxtPre().getText()));
                objP.setCantP(Integer.parseInt(frmP.getTxtCant().getText()));
                frmP.getTxtCod().setText(objP.getCodP());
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
    
}
