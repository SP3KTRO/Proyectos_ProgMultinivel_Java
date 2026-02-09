/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Control;

import Modelo.Medida;
import Vista.frmMenu;
import Vista.frmVentana;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author AngelDarkerZ
 */
public class Controlador implements ActionListener{
 
    Medida objM;
    frmMenu frmM;
    frmVentana frmV;
    
    public Controlador(){
    
        this.objM = new Medida();
        this.frmM = new frmMenu();
        this.frmV = new frmVentana();
        frmM = new frmMenu();
        frmV = new frmVentana();
        frmM.getEscritorio().add(frmV);
        frmV.getBtnConvertir().addActionListener(this);
        frmM.getBtnConvertir().addActionListener(this);
        frmM.getBtnSalir().addActionListener(this);
        frmM.getOpConvertir().addActionListener(this);
        frmM.getOpSalir().addActionListener(this);
        frmV.getBtnGrupo().add(frmV.getrBtnCm());
        frmV.getBtnGrupo().add(frmV.getrBtnDm());
        frmV.getrBtnCm().addActionListener(this);
        frmV.getrBtnDm().addActionListener(this);
        
    }

    public void iniciar(){
    
        frmM.setTitle("Conversor:");
        frmM.setLocationRelativeTo(null);
        frmM.setVisible(true);
    
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == frmM.getOpConvertir() || e.getSource() == frmM.getBtnConvertir()){
        
            frmV.setVisible(true);//Visualiza el formulario Convertir.
        
        }if(e.getSource() == frmM.getOpSalir()|| e.getSource() == frmM.getBtnSalir()){
        
            int resp = JOptionPane.showConfirmDialog(this.frmM, "¿está seguro de salir?" ,
                                                 "Confirmar", JOptionPane.YES_NO_OPTION,
                                                 JOptionPane.QUESTION_MESSAGE);
        
            if(resp == JOptionPane.YES_OPTION){
        
            this.frmM.dispose();
            
            }//Fin if de Yes_Option
        
        }if(e.getSource() == frmV.getBtnConvertir()){
        
            objM.setValorM(frmV.getSldCon().getValue());
            
            if(frmV.getrBtnCm().isSelected()){
            
                frmV.getTxtRes().append("\nLa medida es:" + objM.getValorM() +
                                        "\nen Centimetros es: "+ objM.convertirCm());
                
            }else if(frmV.getrBtnDm().isSelected()){
            
                frmV.getTxtRes().append("\nLa medida es:" + objM.getValorM() +
                                        "\nen Decimetros es: "+ objM.convertirDm());
                
            }
        
        }
        
        
    }//Fin del actionPerformed
    
}