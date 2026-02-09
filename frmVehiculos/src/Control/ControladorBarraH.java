
package Control;

import Modelo.*;
import Vista.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ControladorBarraH implements ActionListener{
    BarraHerramientas princi;
    Registrar frmRegis;
    Recaudo objR;
    CajasMensaje objE;
    TablaDatos objTD;
    
    public ControladorBarraH(){
        princi = new BarraHerramientas();
        frmRegis = new Registrar();
        objR = new Recaudo();
        objE = new CajasMensaje();
        objTD = new TablaDatos();
    }

    public void iniciar(){
        princi.setTitle("Ejercicio MDI");
        princi.getBtnRegistrar().addActionListener(this);
        princi.getBtnConsultar().addActionListener(this);
        princi.getBtnSalir().addActionListener(this);
        frmRegis.getBtnRegis().addActionListener(this);
        frmRegis.getCmbMoA().addActionListener(this);
        
        objTD.getRdbAuto().addActionListener(this);
        objTD.getRdbMoto().addActionListener(this);
        objTD.getBtgAyM().add(objTD.getRdbAuto());
        objTD.getBtgAyM().add(objTD.getRdbMoto());
        objTD.getRdbAuto().setSelected(true);
        
        princi.setLocationRelativeTo(null);
        princi.setVisible(true);
    }
    
    int i = 0;
    boolean regis = false;
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource().equals(princi.getBtnRegistrar())){
            princi.getEscritorio().add(frmRegis);
            frmRegis.setVisible(true);
        }
        
        Formulario objF = new Formulario();
        
        if(e.getSource().equals(princi.getBtnConsultar())){
            princi.getEscritorio().add(objTD);
            objTD.setVisible(true);   
            if(regis==true){
               agregarVehiculos(objR.getListaF().get(i),objTD.getTblDatos());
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
                
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                Conexion con = new Conexion();
                        
              

                System.out.println(""+objF.getPropietario().getdNac().toString());
                
                switch(frmRegis.getCmbMoA().getSelectedIndex()){
                    case 0:    
                        frmRegis.getPnlCilindraje().setVisible(true);
                        Moto objM = new Moto();
                        objM.setPlaca(frmRegis.getTxtPlaca().getText());
                        objM.setMarca(frmRegis.getTxtMarca().getText());
                        objM.setModelo((int) frmRegis.getSpnModelo().getValue());
                        objM.setValor(Double.parseDouble(frmRegis.getTxtValor().getText()));
                        objM.setCilindraje(Integer.parseInt(frmRegis.getTxtCilindraje().getText()));
                        objF.setObjV(objM);
                        objR.getListaF().add(objF); 
                        int cod = +(int)(Math.random()*999+100);
                        String numF = "FMR-"+cod;
                        con.EscribeDatos(numF+";"+objF.getPropietario().getNom()+";"+"Moto"+";"+objM.datosArch(), "Motos.txt"); 
                       
                        break;
                    case 1:
                        frmRegis.getPnlCilindraje().setVisible(false);
                        Auto objA = new Auto();
                        frmRegis.setTitle("Datos Auto");
                        objA.setPlaca(frmRegis.getTxtPlaca().getText());
                        objA.setMarca(frmRegis.getTxtMarca().getText());
                        objA.setModelo((int) frmRegis.getSpnModelo().getValue());
                        objA.setValor(Double.parseDouble(frmRegis.getTxtValor().getText()));
                        objF.setObjV(objA); 
                        objR.getListaF().add(objF);
                        
                        int cod2 = +(int)(Math.random()*999+100);
                        String numF2 = "FMR-"+cod2;
                        con.EscribeDatos(numF2+";"+objF.getPropietario().getNom()+";"+"Auto"+";"+objA.datosArch(), "Autos.txt");
                        break; 
                }
                objE.mostrar("Datos Registrados Exitosamente");
                regis = true;
                limpiarCajas(); 
            }
        }catch(NumberFormatException a){
            String [] m = a.getMessage().split(":");
            JOptionPane.showMessageDialog(princi.getEscritorio(), "Error al ingresar "+m[1]);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(princi.getEscritorio(), "Error IDk");
        }
        
        if(e.getSource().equals(objTD.getRdbAuto())){
            limpiarTabla();
            Conexion con = new Conexion();
            try {
                String [] strvehi = con.leerDatos("Autos.txt").split("\n");
                for(String vehiculo: strvehi){
                    Object prod[] = vehiculo.split(";");
                    
                    objF.setNumF(prod[0].toString());
                    objF.getPropietario().setNom(prod[1].toString());
                    Auto objA = new Auto(prod[3].toString(), Integer.parseInt((String)prod[5]), 
                                        prod[4].toString(), Double.parseDouble((String)prod[6]));
                    objF.setObjV(objA);
                    agregarVehiculos(objF, objTD.getTblDatos());
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(princi.getEscritorio(), "Error de Entrada y Salida del Archivo");
            }            
        }
        
        if(e.getSource().equals(objTD.getRdbMoto())){
            limpiarTabla();
            Conexion con = new Conexion();
            try {
                String [] strvehi = con.leerDatos("Motos.txt").split("\n");
                for(String vehiculo: strvehi){
                    Object prod[] = vehiculo.split(";");
                    
                    objF.setNumF(prod[0].toString());
                    objF.getPropietario().setNom(prod[1].toString());
                    Moto objM = new Moto(prod[3].toString(), Integer.parseInt((String)prod[5]), 
                                       prod[4].toString(), Double.parseDouble((String)prod[6]), Integer.parseInt((String)prod[7]));
                    objF.setObjV(objM);
                    agregarVehiculos(objF, objTD.getTblDatos());
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(princi.getEscritorio(), "Error de Entrada y Salida del Archivo");
            }            
        }
        
        if(e.getSource().equals(princi.getBtnSalir())){
            int resp = JOptionPane.showConfirmDialog(princi, "Desea terminar la ejecucion?", 
                                                    "Salir",JOptionPane.YES_NO_OPTION, 
                                                    JOptionPane.QUESTION_MESSAGE);
            if(resp==JOptionPane.YES_OPTION){
                princi.dispose();
            }
        }
    }
    
    public void agregarVehiculos(Formulario form,JTable tabla){
        String tipo = "";
        if(form.getObjV() instanceof Moto)
           tipo = "Moto"; 
        
        if(form.getObjV() instanceof Auto)
           tipo = "Auto";
        
        Object datos[]={form.getNumF(), form.getPropietario().getNom() ,tipo, 
                        form.getObjV().getPlaca(),form.getObjV().getMarca(), form.getObjV().getModelo(), 
                        form.getObjV().getValor(), form.getObjV().impuesto()};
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
    
    public void limpiarTabla(){
       for(int i = (objTD.getTblDatos().getRowCount())-1; i>=0; i--){
           ((DefaultTableModel)objTD.getTblDatos().getModel()).removeRow(i);
       }
    }
}
