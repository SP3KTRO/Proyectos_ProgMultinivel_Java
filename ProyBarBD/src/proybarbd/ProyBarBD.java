/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package proybarbd;

import control.ControladorBD;
import modelo.ConexionBD;

/**
 *
 * @author AngelDarkerZ
 */
public class ProyBarBD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        ControladorBD objC = new ControladorBD();
        objC.iniciar();

    }
    
}
