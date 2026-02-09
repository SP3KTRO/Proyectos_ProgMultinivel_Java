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
public class Controlador implements ActionListener{
  Ventana frmP;
  ListaProductos listaP;

public Controlador(Ventana frmP , ListaProductos listaP) {
    this.frmP = frmP;
    this.listaP = listaP;
    }

public Controlador(){
   this.frmP = new Ventana();
   this.listaP = new ListaProductos();
}

public void iniciar (){
    frmP.setTitle("Productos con JTable");
    frmP.setLocationRelativeTo(null);
    frmP.getTxtCod().setEnabled(false);
    frmP.getBtnRegistrar().addActionListener(this);
    frmP.setVisible(true);

}

    @Override
    public void actionPerformed(ActionEvent e) {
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
            }catch(NumberFormatException ex){
               // JOptionPane.showMessageDialog(frmP, "Error: "+ex.toString());
               // JOptionPane.showMessageDialog(frmP, "Error: "+ex.getMessage());
               String []dato = ex.getMessage().split(":");
               JOptionPane.showMessageDialog(frmP, 
                       "Error en dato númerico: "+ dato[1]);
            }
        }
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
