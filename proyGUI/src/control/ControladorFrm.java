
package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import modelo.*;
import vista.*;

public class ControladorFrm implements ActionListener{
    FrmRegistro objV;
    Persona objP;
    ArchPdf aPDF;
    //constructor

    public ControladorFrm() {
        this.objP = new Persona();
        this.objV = new FrmRegistro();
        this.aPDF = new ArchPdf();
        
        objV.getBtnEjecutar().addActionListener(this);
        objV.getBtnPDF().addActionListener(this);
    }
    
    //
    
    public void iniciar(){
        objV.setTitle("Registrar datos persona en PDF");
        objV.setLocationRelativeTo(null);//centra la ventana
        objV.getBtngGenero().add(objV.getRdbMujer()); //agrupando en el button group
        objV.getBtngGenero().add(objV.getRdbHombre());
        objV.getRdbHombre().addActionListener(this);
        objV.getRdbMujer().addActionListener(this);
        objV.getRdbMujer().setSelected(true);
        objV.setVisible(true);
    }
    public void Control() {
        for(Object Control: objV.getContentPane().getComponents()){
            if (Control instanceof JTextField){
                ((JTextField) Control).setText("");
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        //codigo ejecucion
        if (e.getSource().equals(objV.getRdbMujer())){
        objV.getLbImg().setIcon(new ImageIcon("src/img/mujer.png"));
        }
        if (e.getSource().equals(objV.getRdbHombre())){
        objV.getLbImg().setIcon(new ImageIcon("src/img/hombre.png"));
        }
        if (e.getSource().equals(objV.getBtnEjecutar())){
            Persona contacto = new Persona();
            contacto.setId(objV.getTxtId().getText());
            contacto.setNombre(objV.getTxtNom().getText());
            contacto.setTelefono(objV.getTxtTel().getText());
            objP = contacto;
            //fecha sin componente
            /*objP.setfNac(new Fecha(objV.getCmbDia().getSelectedIndex()+1, //Posicion
                                   objV.getCmbMes().getSelectedIndex()+1,
                                   Integer.parseInt(
                                   objV.getCmbAnios().getSelectedItem().toString()))); //Contenido*/
            
            //fecha con el componente calendar 
            Calendar fech= objV.getFnac().getCalendar();
            objP.setfNac(new Fecha(fech.get(Calendar.DAY_OF_MONTH),
                                   fech.get(Calendar.MONTH)+1,
                                   fech.get(Calendar.YEAR)));
            objP = contacto;
            JOptionPane.showMessageDialog(objV,"Datos Registrados" + objP.getfNac().toString(),"\nMensaje: ",1);
            
            //llamando la ventana mostrar
            JOptionPane.showMessageDialog(objV,"Datos Registrados" + objP.toString()); //+ "\nEdad: " + objP.edad());
        }
        if (e.getSource().equals(objV.getBtnPDF())){
            if(objP != null)
            {
                aPDF.crear_PDF(objP);
            }
            else
            {
                JOptionPane.showMessageDialog(objV,"No se ha registrado ninguna persona...");
            }
        }
    }
}
