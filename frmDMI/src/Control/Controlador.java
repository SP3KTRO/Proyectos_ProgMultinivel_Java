
package Control;

import Modelo.*;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Controlador implements ActionListener{
    MDI princi;
    Registrar frmRegis;
    Recaudo objR;
    CajasMensaje objE;
    TablaDatos objTD;
     
    public Controlador(){
        princi = new MDI();
        frmRegis = new Registrar();
        objR = new Recaudo();
        objE = new CajasMensaje();
        objTD = new TablaDatos();
    }

    public void iniciar(){
        princi.setTitle("Ejercicio MDI");
        princi.getOpcRegis().addActionListener(this);
        princi.getOpcVerLista().addActionListener(this);
        princi.getOpcSalir().addActionListener(this);
        frmRegis.getBtnRegis().addActionListener(this);
        frmRegis.getCmbMoA().addActionListener(this);
        
        princi.setLocationRelativeTo(null);
        princi.setVisible(true);
    }
    
    int i = 0;
    boolean regis = false;
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource().equals(princi.getOpcRegis())){
            princi.getEscritorio().add(frmRegis);
            frmRegis.setVisible(true);
        }
        
        Formulario objF = new Formulario();
        
        if(e.getSource().equals(princi.getOpcVerLista())){
            princi.getEscritorio().add(objTD);
            objTD.setVisible(true);   
            if(regis==true){
               agregarProductos(objR.getListaF().get(i),objTD.getTblDatos());
               i++; 
               regis = false;
            }
        }
        
        if(e.getSource().equals(frmRegis.getCmbMoA())){
            switch(frmRegis.getCmbMoA().getSelectedIndex()){
                case 0:
                    frmRegis.getPnlCilindraje().setVisible(true);
                    break;
                case 1:
                    frmRegis.getPnlCilindraje().setVisible(false);
                    break;
            }
        }
        
        try{
            if(e.getSource().equals(frmRegis.getBtnRegis())){
                objF.getPropietario().setNom(frmRegis.getTxtNombre().getText());
                objF.getPropietario().setID(frmRegis.getTxtID().getText());
                objF.getPropietario().setTel(frmRegis.getTxtTel().getText());
                objF.getPropietario().setEmail(frmRegis.getTxtCorreo().getText());
                //objF.getPropietario().setdNac(new Fecha(frmRegis.getjCalendar().getSelectedIndex()+1,
                //                                        frmRegis.getCmbMes().getSelectedIndex()+1, 
                  //                                      Integer.parseInt(frmRegis.getCmbAnio().getSelectedItem().toString())));


                switch(frmRegis.getCmbMoA().getSelectedIndex()){
                    case 0:    
                        frmRegis.getPnlCilindraje().setVisible(true);
                        Moto objM = new Moto();
                        objM.setPlaca(frmRegis.getTxtPlaca().getText());
                        objM.setMarca(frmRegis.getTxtMarca().getText());
                        //objM.setModelo(Integer.parseInt(frmRegis.getTxtModelo().getText()));
                        objM.setValor(Double.parseDouble(frmRegis.getTxtValor().getText()));
                        objM.setCilindraje(Integer.parseInt(frmRegis.getTxtCilindraje().getText()));
                        objF.setObjV(objM);
                        objR.getListaF().add(objF); 
                        break;
                    case 1:
                        frmRegis.getPnlCilindraje().setVisible(false);
                        Auto objA = new Auto();
                        frmRegis.setTitle("Datos Auto");
                        objA.setPlaca(frmRegis.getTxtPlaca().getText());
                        objA.setMarca(frmRegis.getTxtMarca().getText());
                        //objA.setModelo(Integer.parseInt(frmRegis.getTxtModelo().getText()));
                        objA.setValor(Double.parseDouble(frmRegis.getTxtValor().getText()));
                        objF.setObjV(objA);
                        objR.getListaF().add(objF);
                        break;
                }
                objE.mostrar("Datos Registrados Exitosamente");
                regis = true;
                limpiarCajas();
            }
        }catch(NumberFormatException a){
            String [] m = a.getMessage().split(":");
            JOptionPane.showMessageDialog(princi.getEscritorio(), "Error al ingresar "+m[1]);
        }
        
        if(e.getSource().equals(princi.getOpcSalir())){
            int resp = JOptionPane.showConfirmDialog(princi, "Desea terminar la ejecucion?", 
                                                    "Salir",JOptionPane.YES_NO_OPTION, 
                                                    JOptionPane.QUESTION_MESSAGE);
            if(resp==JOptionPane.YES_OPTION){
                princi.dispose();
            }
        }
    }
    
    public void agregarProductos(Formulario form, JTable tabla){
        /*Siga agregando los datos*/
        Object datos[]={form.getNumF(), form.getPropietario().getNom() ,frmRegis.getCmbMoA().getSelectedItem(), 
                        form.getObjV().getPlaca(),form.getObjV().getMarca(), form.getObjV().getModelo(), form.getObjV().getValor(), form.getObjV().impuesto()};
        DefaultTableModel plantilla = (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    
    public void limpiarCajas(){
        for(Object control : frmRegis.getContentPane().getComponents()){
            if(control instanceof JTextField){
                ((JTextField) control).setText("");
            }
        }
    }
}
