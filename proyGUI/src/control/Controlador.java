
package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;
import modelo.Persona;
import vista.Ventana;
import vista.VentanaMostrar;

public class Controlador implements ActionListener{
    Persona objP;
    Ventana objV;
    VentanaMostrar objM;
    //constructor

    public Controlador() {
        this.objP = new Persona();
        this.objV = new Ventana();
        this.objM = new VentanaMostrar();
        //objV.getBtnEjecutar().addActionListener(this);
    }
    
    //
    
    public void iniciar(){
        objV.setTitle("Ejemplo uso Jframe MVC");
        objV.setLocationRelativeTo(null);//centra la ventana
        objV.getBtnEjecutar().addActionListener(this);
        objM.getBtnRegresar().addActionListener(this);
        objM.setLocationRelativeTo(null);
        objV.setVisible(true);
    }
    public void limpiar() {
        for(Object Control: objV.getContentPane().getComponents()){
            if (Control instanceof JTextField){
                ((JTextField) Control).setText("");
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        //codigo ejecucion
        if (e.getSource().equals(objV.getBtnEjecutar())){
            objP.setId(objV.getTxtId().getText());
            objP.setNombre(objV.getTxtNom().getText());
            objP.setTelefono(objV.getTxtTel().getText());
            //llamando la ventana mostrar
            objM.getTxtaResp().append("\nDatos registrados" + objP.toString());
            objM.setVisible(true);  
        }
        limpiar();
    }
}
