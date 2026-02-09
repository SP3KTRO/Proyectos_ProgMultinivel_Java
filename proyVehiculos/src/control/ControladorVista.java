
package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

public class ControladorVista implements ActionListener{
    private MDI frmM;
    private Registro frmReg;
    private Consulta frmCon;
    private Recaudo objR;
    
    //constructor
    
    public ControladorVista() {
        frmM = new MDI();
        frmReg = new Registro();
        frmCon = new Consulta();
        objR = new Recaudo();

        frmM.getEscritorio().add(frmReg);
        frmM.getEscritorio().add(frmCon);
        frmM.getOpcRegistrar().addActionListener(this);
        frmM.getOpcLista().addActionListener(this);
        frmM.getOpcSalir().addActionListener(this);
        frmM.getBtnCon().addActionListener(this);
        frmM.getBtnSalir().addActionListener(this);
        frmM.getBtnReg().addActionListener(this);
        
        frmCon.getBtnGroup().add(frmCon.getRdbAutos());//agrupando en el button group
        frmCon.getBtnGroup().add(frmCon.getRdbMotos());
        frmCon.getBtnGroup().add(frmCon.getRdbTodo());
        frmCon.getRdbMotos().addActionListener(this);
        frmCon.getRdbAutos().addActionListener(this);
        frmCon.getRdbTodo().addActionListener(this);
        frmCon.getRdbAutos().setSelected(true);
        
        frmReg.getBtnRegistrar().addActionListener(this);
        frmReg.getCmbVehiculo().addActionListener(this);
        frmReg.getCmbModelo().addActionListener(this);
        frmReg.getJpnMoto().setVisible(false);
    }
    
    //

    public void iniciar(){       
        frmM.setTitle("Impuesto Vehiculo");
        frmM.setLocationRelativeTo(null);//centra la ventana
        frmM.setVisible(true);   
    }        

    @Override
    public void actionPerformed(ActionEvent e) {      
        if(e.getSource()==frmM.getBtnCon()|| e.getSource()==frmM.getOpcLista()){
            frmM.getEscritorio().add(frmCon);
            frmCon.setTitle("Consulta");
            frmCon.setVisible(true);
        }
        if(e.getSource()==frmM.getBtnReg()|| e.getSource()==frmM.getOpcRegistrar()){
            frmM.getEscritorio().add(frmReg);
            frmReg.setTitle("Registrar Datos");
            frmReg.setVisible(true);
        }
        //imagenes
        if(e.getSource().equals(frmReg.getCmbVehiculo())){
        switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            case 0:
                frmReg.getLbImg().setIcon(new ImageIcon("src/img/carro.png"));
            break;
            case 1:
                frmReg.getLbImg().setIcon(new ImageIcon("src/img/moto.png"));
            break;
            }       
        }
        //moto o carro
        if (e.getSource().equals(frmReg.getCmbVehiculo())){
        switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            case 0:
                frmReg.getJpnMoto().setVisible(false);
            break;
            case 1:
                frmReg.getJpnMoto().setVisible(true);
            break;
            }
        }
        if (e.getSource().equals(frmReg.getBtnRegistrar())){
        Formulario form = new Formulario();
        try{    
            //datos propietario
            form.getUsuario().setNombre(frmReg.getTxtNom().getText());
            form.getUsuario().setEmail(frmReg.getTxtEmail().getText());
            form.getUsuario().setId(frmReg.getTxtId().getText());
            form.getUsuario().setTelefono(frmReg.getTxtTel().getText());
            form.getUsuario().setfNac(new Fecha(frmReg.getCmbDia().getSelectedIndex()+1, //Posicion
                                                frmReg.getCmbMes().getSelectedIndex()+1,
                                                Integer.parseInt(frmReg.getCmbAnio().getSelectedItem().toString()))); //Contenido
            //datos vehiculo
        switch(frmReg.getCmbVehiculo().getSelectedIndex()){
            //Auto
            case 0:
            Auto objA = new Auto();
                    objA.setPlaca(frmReg.getTxtPlaca().getText());
                    objA.setMarca(frmReg.getTxtMarca().getText());
                    objA.setModelo(Integer.parseInt(frmReg.getCmbModelo().getSelectedItem().toString()));
                    objA.setValor(Double.parseDouble(frmReg.getTxtValor().getText()));
                form.setVehi(objA);
                    break;
            //Moto
            case 1:
            Moto objM = new Moto();
                    objM.setPlaca(frmReg.getTxtPlaca().getText());
                    objM.setMarca(frmReg.getTxtMarca().getText());
                    objM.setModelo(frmReg.getCmbModelo().getSelectedIndex()+1);
                    objM.setValor(Double.parseDouble(frmReg.getTxtValor().getText()));
                    objM.setCilindraje(Integer.parseInt(frmReg.getTxtCilind().getText()));
                form.setVehi(objM);
                    break;
            }
            objR.getListaF().add(form);
            
            agregarVehiculos(form, frmCon.getTblDatos());
            JOptionPane.showMessageDialog(frmReg, form.toString());
            }
        catch(NumberFormatException ex){
            String []dato=ex.getMessage().split(":");
            JOptionPane.showMessageDialog(frmM,"Error en dato numérico: "+dato[1]);
            }
        }
    }
        public void agregarVehiculos(Formulario formu, JTable tabla){
        Object datos[]= {formu.getNroF(), formu.getUsuario().getNombre(), formu.getVehi().getPlaca(),
                        formu.getVehi().getMarca(), formu.getVehi().getModelo(), formu.getVehi().getValor(),
                        formu.getVehi().impuesto()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
        }
}
