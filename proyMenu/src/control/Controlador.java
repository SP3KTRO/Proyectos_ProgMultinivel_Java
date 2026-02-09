
package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Numero;
import vista.*;

public class Controlador implements ActionListener{
    JFMDI frmM;
    formSuma frmSum;
    formPotencia frmPot;
    Numero objN;
    
    public Controlador(){
        frmM = new JFMDI();
        frmSum = new formSuma();
        frmPot = new formPotencia();
        objN = new Numero();
        
        frmM.getEscritorio().add(frmSum);//agrega subformularios al escritorio
        frmM.getEscritorio().add(frmPot);
        frmM.getOpcSuma().addActionListener(this);
        frmM.getOpcPotencia().addActionListener(this);
        frmM.getOpcSalir().addActionListener(this);
        frmM.getBtnSuma().addActionListener(this);
        frmM.getBtnSalir().addActionListener(this);
        frmM.getBtnPotencia().addActionListener(this);
        frmSum.getBtnSumar().addActionListener(this);
        frmPot.getBtnPotencia().addActionListener(this);
    }
    
    public void iniciar(){
        frmM.setTitle("Menú de Operaciones");
        frmM.setVisible(true);
        frmM.setLocationRelativeTo(null);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==frmM.getBtnSuma() || e.getSource()==frmM.getOpcSuma()){
            frmM.getEscritorio().add(frmSum);
            frmSum.setTitle("Suma");
            frmSum.setVisible(true);
        }
        if(e.getSource()==frmM.getBtnPotencia()|| e.getSource()==frmM.getOpcPotencia()){
            frmM.getEscritorio().add(frmPot);
            frmPot.setTitle("Potencia");
            frmPot.setVisible(true);
        }
        if(e.getSource()==frmSum.getBtnSumar()){
            JOptionPane.showMessageDialog(frmSum,"La suma es: " +
                    (Integer.parseInt(frmSum.getTxtNum1().getText())+
                     Integer.parseInt(frmSum.getTxtNum2().getText())));
        }
        if(e.getSource()==frmM.getOpcSalir() || e.getSource()==frmM.getBtnSalir()){
            JOptionPane.showMessageDialog(frmM, "Saliendo del programa.");
        }
        if(e.getSource()==frmPot.getBtnPotencia()){
            JOptionPane.showMessageDialog(frmPot,"La potencia es: " +
                    (Math.pow(Integer.parseInt(frmPot.getTxtBase().getText()), 
                              Integer.parseInt(frmPot.getTxtPotencia().getText()))));
        }
    
     }
}
