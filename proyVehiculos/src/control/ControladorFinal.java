
package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

public class ControladorFinal implements ActionListener{
    MDI frmM;
    Registro frmReg;
    Recaudo objR;
    Consulta frmCon;
    
    //constructor
    
    public ControladorFinal() {
        this.frmM = new MDI();
        this.frmReg = new Registro();
        this.objR = new Recaudo();
        this.frmCon = new Consulta();
    }

    public void iniciar(){       
        frmM.setTitle("Impuesto Vehiculos");
        frmM.getOpcRegistrar().addActionListener(this);
        frmM.getOpcLista().addActionListener(this);
        frmM.getBtnCon().addActionListener(this);
        frmM.getBtnReg().addActionListener(this);
        
        frmCon.getRdbMoto().addActionListener(this);
        frmCon.getRdbAuto().addActionListener(this);
        frmCon.getBtnGroup().add(frmCon.getRdbAuto());
        frmCon.getBtnGroup().add(frmCon.getRdbMoto());
        frmCon.getRdbAuto().setSelected(true);
        
        frmReg.getBtnRegistrar().addActionListener(this);
        frmReg.getBtnPDF().addActionListener(this);
        frmReg.getCmbVehiculo().addActionListener(this);
        frmReg.getJpnMoto().setVisible(false);

        frmM.setLocationRelativeTo(null);//centra la ventana
        frmM.setVisible(true);   
    }        
    
    int i = 0;
    boolean regis = false;

    @Override
    public void actionPerformed(ActionEvent e) {      
        Formulario form = new Formulario();
        
        if(e.getSource()==frmM.getBtnReg()|| e.getSource()==frmM.getOpcRegistrar()){
            frmReg.setTitle("Registrar Datos");
            frmM.getEscritorio().add(frmReg);      
            frmReg.setVisible(true);
        }
        if(e.getSource()==frmM.getBtnCon()|| e.getSource()==frmM.getOpcLista()){
            frmCon.setTitle("Consulta");
            frmM.getEscritorio().add(frmCon);
            frmCon.setVisible(true);
            if(regis==true){
               agregarVehiculos(objR.getListaF().get(i),frmCon.getTblDatos());
               i++; 
               regis = false;
            }
        }
        //imagenes carro o moto
        if(e.getSource().equals(frmReg.getCmbVehiculo())){
        switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            case 0:
                frmReg.getLbImg().setIcon(new ImageIcon("src/img/carro.png"));
                frmReg.getJpnMoto().setVisible(false);
            break;
            case 1:
                frmReg.getLbImg().setIcon(new ImageIcon("src/img/moto.png"));
                frmReg.getJpnMoto().setVisible(true);
            break;
            }       
        }
        
        try{
            if (e.getSource().equals(frmReg.getBtnRegistrar())){      
            //datos propietario
            form.getUsuario().setNombre(frmReg.getTxtNom().getText());
            form.getUsuario().setEmail(frmReg.getTxtEmail().getText());
            form.getUsuario().setId(frmReg.getTxtId().getText());
            form.getUsuario().setTelefono(frmReg.getTxtTel().getText());
            //fecha
            Calendar fech= frmReg.getjCalendar().getCalendar();
            form.getUsuario().setfNac(new Fecha(fech.get(Calendar.DAY_OF_MONTH),
                                      fech.get(Calendar.MONTH)+1,
                                      fech.get(Calendar.YEAR)));
            //datos vehiculo
            ConexionArchivos conexion= new ConexionArchivos();
            switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            //Auto
            case 0:
            Auto objA = new Auto();
                    objA.setPlaca(frmReg.getTxtPlaca().getText());
                    objA.setMarca(frmReg.getTxtMarca().getText());
                    objA.setModelo((int)frmReg.getSldModel().getValue());
                    objA.setValor(Double.parseDouble(frmReg.getTxtValor().getText()));
                form.setVehi(objA);
                objR.getListaF().add(form);
                int cod = +(int)(Math.random()*999+100);
                String numF = "FMR-"+cod;
                conexion.EscribeDatos(numF+";"+form.getUsuario().getNombre()+";"+"Auto"+";"+objA.datosArch(), "Autos.txt"); 
                    break;
            //Moto
            case 1:
            Moto objM = new Moto();
                    objM.setPlaca(frmReg.getTxtPlaca().getText());
                    objM.setMarca(frmReg.getTxtMarca().getText());
                    objM.setModelo((int)frmReg.getSldModel().getValue());
                    objM.setValor(Double.parseDouble(frmReg.getTxtValor().getText()));
                    objM.setCilindraje(Integer.parseInt(frmReg.getTxtCilind().getText()));
                form.setVehi(objM);
                objR.getListaF().add(form);
                int cod2 = +(int)(Math.random()*999+100);
                String numF2 = "FMR-"+cod2;
                conexion.EscribeDatos(numF2+";"+form.getUsuario().getNombre()+";"+"Moto"+";"+objM.datosArch(), "Motos.txt");
                    break;
            } 
            JOptionPane.showMessageDialog(frmReg, form.toString());
            regis = true;
            limpiarCajas();
            }
            }catch(NumberFormatException a){
                String [] m =a.getMessage().split(":");
                JOptionPane.showMessageDialog(frmM,m[1]+"Error en dato numérico: ");
            }catch (IOException ex) {
                JOptionPane.showMessageDialog(frmM, "Error de escritura en archivo");
            }
               
        if (e.getSource().equals(frmReg.getBtnPDF())){
            ArchPdf aPDF = new ArchPdf();
            if(objR != null)
            {
                aPDF.crear_PDF(objR);
            }
            else
            {
                JOptionPane.showMessageDialog(frmReg,"No se ha registrado ninguna persona...");
            }
        }
        
        if(e.getSource().equals(frmCon.getRdbAuto())){
            limpiarTabla();
            ConexionArchivos conexion= new ConexionArchivos();
            try {
                String [] strvehi = conexion.leerDatos("Autos.txt").split("\n");
                for(String vehiculo: strvehi){
                    Object prod[] = vehiculo.split(";");
                    
                    form.setNroF(prod[0].toString());
                    form.getUsuario().setNombre(prod[1].toString());
                    Auto objA = new Auto(prod[3].toString(), Integer.parseInt((String)prod[5]), 
                                        prod[4].toString(), Double.parseDouble((String)prod[6]));
                    form.setVehi(objA);
                    agregarVehiculos(form, frmCon.getTblDatos());
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frmM.getEscritorio(), "Error de Entrada y Salida del Archivo");
            }            
        }
        
        if(e.getSource().equals(frmCon.getRdbMoto())){
            limpiarTabla();
            ConexionArchivos conexion= new ConexionArchivos();
            try {
                String [] strvehi = conexion.leerDatos("Motos.txt").split("\n");
                for(String vehiculo: strvehi){
                    Object prod[] = vehiculo.split(";");
                    
                    form.setNroF(prod[0].toString());
                    form.getUsuario().setNombre(prod[1].toString());
                    Moto objM = new Moto(prod[3].toString(), Integer.parseInt((String)prod[5]), 
                                       prod[4].toString(), Double.parseDouble((String)prod[6]), Integer.parseInt((String)prod[7]));
                    form.setVehi(objM);
                    agregarVehiculos(form, frmCon.getTblDatos());
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frmM.getEscritorio(), "Error de Entrada y Salida del Archivo");
            }            
        }    
    }

        public void agregarVehiculos(Formulario formu, JTable tabla){
        String tipo = "";
        if(formu.getVehi() instanceof Moto)
           tipo = "Moto";
        if(formu.getVehi() instanceof Auto)
           tipo = "Auto";
        
        Object datos[]= {formu.getNroF(), formu.getUsuario().getNombre() ,tipo, formu.getVehi().getPlaca(),
                        formu.getVehi().getMarca(), formu.getVehi().getModelo(), formu.getVehi().getValor(),
                        formu.getVehi().impuesto()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
        }
        
        public void limpiarCajas(){
        for(Object control : frmReg.getContentPane().getComponents()){
            if(control instanceof JTextField){
                ((JTextField) control).setText("");
            }
        }
    }
        public void limpiarTabla(){
        for(int i = (frmCon.getTblDatos().getRowCount())-1; i>=0; i--){
           ((DefaultTableModel)frmCon.getTblDatos().getModel()).removeRow(i);
       }
    }
}
