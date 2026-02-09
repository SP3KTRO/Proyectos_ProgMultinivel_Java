//Presentado por: Daniel Callejas
//20212578014
package control;

import modelo.*;
import vista.*;

public class ControladorCajaMensaje
{
    private CajasMensaje objE; 
    private Recaudo objR;
    //constructores
    public ControladorCajaMensaje(CajasMensaje objE, Recaudo objR) {
        this.objE = objE;
        this.objR = objR;
    }
    public ControladorCajaMensaje() {
        this.objE = new CajasMensaje();
        this.objR = new Recaudo();
    }
    //getter y setter
    public CajasMensaje getObjE() {
        return objE;
    }

    public void setObjE(CajasMensaje objE) {
        this.objE = objE;
    }

    public Recaudo getObjR() {
        return objR;
    }

    public void setObjR(Recaudo objR) {
        this.objR = objR;
    }
    
    //metodo iniciar
    public void iniciar(){
        
            objE.setTitulo("Impuesto Vehiculos");
            do{
            Formulario objF = new Formulario();
            //datos propietario
            objE.mostrar("Datos del Propietario");
            objF.getUsuario().setNombre(objE.leerTexto("Nombre: "));
            objF.getUsuario().setEmail(objE.leerTexto("Email: "));
            objF.getUsuario().setId(objE.leerTexto("ID: "));
            objF.getUsuario().setTelefono(objE.leerTexto("Telefono: "));
            String [] fecha=objE.leerTexto("Fecha de nacimiento (DD/MM/AAAA): ").split("/");
            objF.getUsuario().setfNac(new Fecha(
                                      Integer.parseInt(fecha[0]),
                                      Integer.parseInt(fecha[1]),
                                      Integer.parseInt(fecha[2])));
            //datos vehiculo
            objE.mostrar("Datos Vehiculo");
            int opc= objE.leerEntero("Indique tipo de vehiculo"
                                    + "\n1. Auto \n2. Moto");
            switch(opc){
                case 1://carro
                //opcion 1 para agregar el auto al formulario
                /*Auto objA = new Auto();    
                    objA.setPlaca(objE.leerTexto("Placa: "));
                    objA.setMarca(objE.leerTexto("Marca: "));
                    objA.setModelo(objE.leerEntero("Modelo: "));
                    objA.setValor(objE.leerDecimal("Valor: "));
                objF.setObjV(objA);*/ //objeto polimorfismo
                
                //opcion 2 para agregar el auto al formulario
                objF.setVehi(new Auto(objE.leerTexto("Placa: "),
                                      objE.leerEntero("Modelo: "),
                                      objE.leerTexto("Marca: "),
                                      objE.leerDecimal("Valor: ")));
                    break;
                case 2://moto
                objF.setVehi(new Moto(objE.leerTexto("Placa: "),
                                      objE.leerEntero("Modelo: "),
                                      objE.leerTexto("Marca: "),
                                      objE.leerDecimal("Valor: "),
                                      objE.leerEntero("Cilindraje: ")));
                    break;
                default:
                    objE.mostrar("Error: El tipo de vehiculo no existe");
            }
            //mostrar
            objE.mostrar("\nDATOS FORMULARIO:\n" + objF.toString() +
                         "\nValor impuesto: " + objF.valorPago());
            objR.getListaF().add(objF);
            }
            while(objE.confirmar("¿Desea registrar otro vehiculo?"));
            objE.mostrar("DATOS REGISTRADOS: \n" + objR.toString() +
                        "\nTotal recaudo: " + objR.totalRecaudo());
        }
}
