package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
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

/**
 *
 * @author AngelDarkerZ
 */
public class ControladorBD implements ActionListener{
    
    private Registro frmReg;
    private Factura frmFac;
    private MDI frmPr;
    private ListaPersonas lPer;
    private Recaudo objR;
    
    //constructores
    public ControladorBD(){
        this.frmReg = new Registro();
        this.frmFac = new Factura();
        this.frmPr = new MDI();
        this.lPer = new ListaPersonas();
        this.objR = new Recaudo();
    }

    public ControladorBD(Registro frmReg, Factura frmFac, MDI frmPr, ListaPersonas lPer) {
        this.frmReg = frmReg;
        this.frmFac = frmFac;
        this.frmPr = frmPr;
        this.lPer = lPer;
        this.objR = objR;
    }

    public ListaPersonas getlPer() {
        return lPer;
    }

    public void setlPer(ListaPersonas lPer) {
        this.lPer = lPer;
    }

    public Registro getFrmReg() {
        return frmReg;
    }

    public void setFrmReg(Registro frmReg) {
        this.frmReg = frmReg;
    }
    
    public MDI getFrmPr() {
        return frmPr;
    }

    public void setFrmPr(MDI frmPr) {
        this.frmPr = frmPr;
    }

    public Recaudo getObjR() {
        return objR;
    }

    public void setObjR(Recaudo objR) {
        this.objR = objR;
    }

    public Factura getFrmFac() {
        return frmFac;
    }

    public void setFrmFac(Factura frmFac) {
        this.frmFac = frmFac;
    }
    
    
    //iniciar
    public void iniciar(){
        
        frmPr.setTitle("Vehiculos UD");
        frmPr.getBtnCon().addActionListener(this);
        frmPr.getBtnReg().addActionListener(this);
        frmPr.getBtnSalir().addActionListener(this);
        frmPr.getLblFondo().setIcon(new ImageIcon("src/img/back.png"));
        frmPr.getLblTexto().setIcon(new ImageIcon("src/img/texto.png"));
        
        frmReg.getBtnActualizarP().setEnabled(false);
        frmReg.getBtnActualizarV().setEnabled(false);
        frmReg.getBtnEliminarP().setEnabled(false);
        frmReg.getBtnEliminarV().setEnabled(false);
        frmReg.getBtnRegistrar().addActionListener(this);
        frmReg.getBtnActualizarP().addActionListener(this);
        frmReg.getBtnActualizarV().addActionListener(this);
        frmReg.getBtnConsultar().addActionListener(this);
        frmReg.getBtnEliminarP().addActionListener(this);
        frmReg.getBtnEliminarV().addActionListener(this);
        frmReg.getCmbVehiculo().addActionListener(this);
        frmReg.getCmbVehiculo2().addActionListener(this);
        frmReg.getJpnMoto().setVisible(false);
        
        frmFac.getBtnConsultar().addActionListener(this);
        
        frmPr.setLocationRelativeTo(null);
        frmPr.setVisible(true);
   }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        PersonaDAO prDB = new PersonaDAO();
        VehiculoDAO vDB = new VehiculoDAO();
        Formulario objF = new Formulario();
        FormularioDAO facDB = new FormularioDAO();
            
            //boton factura
            if(e.getSource()==frmPr.getBtnCon()){
                frmPr.getEscritorio().add(frmFac);     
                frmFac.setVisible(true);
            }
            //botón registrar
            if(e.getSource()==frmPr.getBtnReg()){
                frmPr.getEscritorio().add(frmReg);      
                frmReg.setVisible(true);
            }
            //combo vehiculo y panel moto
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
            //boton consultar BD factura
            if (e.getSource().equals(frmFac.getBtnConsultar())){
                frmFac.getTblDatosFact().setModel(facDB.consultarFac());
            }
            //boton consultar en la BD
            if (e.getSource().equals(frmReg.getBtnConsultar())){
            //Datos de Persona
                frmReg.getTblDatosP().setModel(prDB.consultarP());
                switch(frmReg.getCmbVehiculo2().getSelectedIndex()){
                //Auto
                    case 0:
                        frmReg.getTblDatosV().setModel(vDB.consultarA());
                    break;
                    //Moto
                    case 1:
                        frmReg.getTblDatosV().setModel(vDB.consultarM());
                    break;
                }    
                frmReg.getBtnActualizarP().setEnabled(true);
                frmReg.getBtnActualizarV().setEnabled(true);
                frmReg.getBtnEliminarP().setEnabled(true);
                frmReg.getBtnEliminarV().setEnabled(true);
            }
            //boton registrar datos
            if (e.getSource()==frmReg.getBtnRegistrar()){
            
            try{
            objF.getUsuario().setNombre(frmReg.getTxtNom().getText());
            objF.getUsuario().setEmail(frmReg.getTxtEmail().getText());
            objF.getUsuario().setId(frmReg.getTxtId().getText());
            objF.getUsuario().setTelefono(frmReg.getTxtTel().getText());
            Calendar fech = frmReg.getjCalendar().getCalendar();
            objF.getUsuario().setfNac(new Fecha(fech.get(Calendar.DAY_OF_MONTH),
                                          fech.get(Calendar.MONTH)+1,
                                          fech.get(Calendar.YEAR)));
            //Datos de Vehiculo
            switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            //Datos Auto
                case 0:
                Auto objA = new Auto();
                    objA.setPlaca(frmReg.getTxtPlaca().getText());
                    objA.setMarca(frmReg.getTxtMarca().getText());
                    objA.setModelo((int)frmReg.getSldModel().getValue());
                    objA.setValor(Double.parseDouble(frmReg.getTxtValor().getText()));
                    objF.setTipoV("Auto");
                    objF.setVehi(objA);
                    
                    objR.getListaF().add(objF); 
                    vDB.setObjA((Auto) objF.getVehi());
                    facDB.setObjFrm(objF);
                    JOptionPane.showMessageDialog(frmReg, vDB.insertarA());
                    break;
                case 1:
                Moto objM = new Moto();
                    objM.setPlaca(frmReg.getTxtPlaca().getText());
                    objM.setMarca(frmReg.getTxtMarca().getText());
                    objM.setModelo((int)frmReg.getSldModel().getValue());
                    objM.setValor(Double.parseDouble(frmReg.getTxtValor().getText()));
                    objM.setCilindraje(Integer.parseInt(frmReg.getTxtCilind().getText()));
                    objF.setTipoV("Moto");
                    objF.setVehi(objM);
                    
                    objR.getListaF().add(objF); 
                    vDB.setObjM((Moto) objF.getVehi()); 
                    facDB.setObjFrm(objF);
                    JOptionPane.showMessageDialog(frmReg, vDB.insertarM());
                    break;
            }
            lPer.getlistaP().add(objF.getUsuario());
            agregarDatosP(objF, frmReg.getTblDatosP());
            agregarDatosV(objF, frmReg.getTblDatosV());
            agregarDatosFac(objF, frmFac.getTblDatosFact());
            
            JOptionPane.showMessageDialog(frmReg, objF.toString());
            prDB.setObjP(objF.getUsuario());
            facDB.setObjFrm(objF);
            prDB.insertarP();
            facDB.insertarFac();
                limpiar();
            }
            catch(NumberFormatException ex){
                    String []dato=ex.getMessage().split(":");
                JOptionPane.showMessageDialog(frmReg,"Error en dato numérico: "+dato[1]);
                JOptionPane.showMessageDialog(frmReg, "Error de escritura en archivo");
            } catch (FormatoExcetions ex) {
                JOptionPane.showMessageDialog(frmReg, ex.toString());
            }
            }
            //boton actualizar persona
            if (e.getSource().equals(frmReg.getBtnActualizarP())){
            enviarPersonaDAO(prDB, frmReg.getTblDatosP());
            JOptionPane.showMessageDialog(frmReg, prDB.actualizarP());
            }
            //boton actualizar vehiculo
            if (e.getSource().equals(frmReg.getBtnActualizarV())){
            switch(frmReg.getCmbVehiculo2().getSelectedIndex()){
                //Auto
                    case 0:
                        enviarVDAO(vDB, frmReg.getTblDatosV());
                        JOptionPane.showMessageDialog(frmReg, vDB.actualizarA());
                    break;
                    //Moto
                    case 1:
                        enviarVDAO(vDB, frmReg.getTblDatosV());
                        JOptionPane.showMessageDialog(frmReg, vDB.actualizarM());
                    break;
                }  
            }
            //boton eliminar persona
            if (e.getSource().equals(frmReg.getBtnEliminarP())){
                JTable tabla = frmReg.getTblDatosP();
                DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
                enviarPersonaDAO(prDB, tabla);
                JOptionPane.showMessageDialog(frmReg, prDB.eliminarP());
                plantilla.removeRow(tabla.getSelectedRow());
            }
            //boton eliminar vehiculo
            if (e.getSource().equals(frmReg.getBtnEliminarV())){
            JTable tabla = frmReg.getTblDatosV();
            DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
            switch(frmReg.getCmbVehiculo2().getSelectedIndex()){
                //Auto
                    case 0:
                        enviarVDAO(vDB, tabla);
                        JOptionPane.showMessageDialog(frmReg, vDB.eliminarA());
                        plantilla.removeRow(tabla.getSelectedRow());
                    break;
                    //Moto
                    case 1:
                        enviarVDAO(vDB, tabla);
                        JOptionPane.showMessageDialog(frmReg, vDB.eliminarM());
                        plantilla.removeRow(tabla.getSelectedRow());
                    break;
                }
            }
    }
    
    public void agregarDatosP(Formulario f, JTable tabla){
        Object datos[]= {f.getUsuario().getNombre(), f.getUsuario().getEmail(), f.getUsuario().getId(),
                         f.getUsuario().getTelefono(), f.getUsuario().getfNac().cantAnios()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    
    public void agregarDatosV(Formulario f, JTable tabla){   
        Object datos[]= {f.getVehi().getPlaca(),
                        f.getVehi().getMarca(), f.getVehi().getModelo(), 
                        f.getVehi().getValor()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    
    public void agregarDatosFac(Formulario f, JTable tabla){
        Object datos[]= {f.getNroF(), f.getTipoV(), f.getUsuario().getNombre(), f.getUsuario().getId(), f.getUsuario().getEmail(),
                         f.getUsuario().getTelefono(), f.getVehi().getMarca(), f.getVehi().getPlaca(), f.getVehi().getModelo(),
                         f.getVehi().getValor(), f.getVehi().impuesto()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    
    public void enviarVDAO(VehiculoDAO objVb, JTable tabla){
        int fila=tabla.getSelectedRow();
        switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            //Auto
            case 0:
                objVb.setObjA(new Auto(tabla.getValueAt(fila, 0).toString(),
                                       Integer.parseInt(tabla.getValueAt(fila, 1).toString()),
                                       tabla.getValueAt(fila, 2).toString(),
                                       Double.parseDouble(tabla.getValueAt(fila, 3).toString())));
            break;
            //Moto
            case 1:
                objVb.setObjM(new Moto(tabla.getValueAt(fila, 0).toString(),
                                       Integer.parseInt(tabla.getValueAt(fila, 1).toString()),
                                       tabla.getValueAt(fila, 2).toString(),
                                       Double.parseDouble(tabla.getValueAt(fila, 3).toString()),
                                       Integer.parseInt(tabla.getValueAt(fila, 4).toString())));
            break;
                
        }
    }
    
    public void enviarPersonaDAO(PersonaDAO objPb, JTable tabla){
        int fila=tabla.getSelectedRow();
        objPb.setObjP(new Persona(tabla.getValueAt(fila, 0).toString(),
                                  tabla.getValueAt(fila, 1).toString(),
                                  tabla.getValueAt(fila, 2).toString(),
                                  tabla.getValueAt(fila, 3).toString()));
    }
    
    public void enviarFacturaDAO(FormularioDAO objFb, JTable tabla){
        try {
            int fila=tabla.getSelectedRow();
            Formulario fm = new Formulario();
            fm.setNroF(tabla.getValueAt(fila, 0).toString());
            fm.setTipoV(tabla.getValueAt(fila, 1).toString());
            fm.getUsuario().setNombre(tabla.getValueAt(fila, 2).toString());
            fm.getUsuario().setId(tabla.getValueAt(fila, 3).toString());
            fm.getUsuario().setEmail(tabla.getValueAt(fila, 4).toString());
            fm.getUsuario().setTelefono(tabla.getValueAt(fila, 5).toString());
            fm.getVehi().setMarca(tabla.getValueAt(fila, 6).toString());
            fm.getVehi().setPlaca(tabla.getValueAt(fila, 7).toString());
            fm.getVehi().setModelo(Integer.parseInt(tabla.getValueAt(fila, 8).toString()));
            fm.getVehi().setValor(Double.parseDouble(tabla.getValueAt(fila, 9).toString()));
            objFb.setObjFrm(fm);
        } catch (FormatoExcetions ex) {
            Logger.getLogger(ControladorBD.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void limpiar (){
            frmReg.getTxtNom().setText("");
            frmReg.getTxtEmail().setText("");
            frmReg.getTxtId().setText("");
            frmReg.getTxtTel().setText("");
            frmReg.getTxtPlaca().setText("");
            frmReg.getTxtMarca().setText("");
            frmReg.getTxtCilind().setText("");
            frmReg.getTxtValor().setText("");
    }
}
