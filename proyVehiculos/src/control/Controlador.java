//Presentado por: Daniel Callejas
//20212578014
package control;

import modelo.Auto;
import modelo.Fecha;
import modelo.Formulario;
import modelo.Moto;
import vista.*;

public class Controlador
{
    private Entrada objE; //Objeto de la vista
    private Formulario objF;//objeto formulario
    //constructores
    public Controlador(Entrada objE, Formulario objF) {
        this.objE = objE;
        this.objF =objF;
    }
    public Controlador() {
        this.objE = new Entrada();
        this.objF = new Formulario();
    }
    //getter y setter

    public Formulario getObjF() {
        return objF;
    }

    public void setObjF(Formulario objF) {
        this.objF = objF;
    }
    
    public Entrada getObjE() {
        return objE;
    }

    public void setObjE(Entrada objE) {
        this.objE = objE;
    }
    //metodo iniciar
    public void iniciar(){
            //Desarrolla la accion de la app
            //envio a la vista
            objE.mostrar("| DATOS PROPIETARIO |");
            //datos propietario
            objF.getUsuario().setNombre(objE.leerTexto("Nombre: "));
            objF.getUsuario().setEmail(objE.leerTexto("Email: "));
            objF.getUsuario().setId(objE.leerTexto("ID: "));
            objF.getUsuario().setTelefono(objE.leerTexto("Telefono: "));
            String [] fecha=objE.leerTexto("Fecha de nacimiento (DD/MM/AAAA): ").split("/");
            objF.getUsuario().setfNac(new Fecha(
                                      Integer.parseInt(fecha[0]),
                                      Integer.parseInt(fecha[1]),
                                      Integer.parseInt(fecha[2])));
            //dato vehiculo
            objE.mostrar("| DATOS VEHICULO |");
            //Pasar de vista a modelo
            int opc= objE.leerEntero("Indique tipo de vehiculo"
                                    + "\n1. Auto \n2. Moto");
            switch(opc){
                case 1://auto
                //opcion 1 para agregar el auto al formulario
                /*Auto objA = new Auto();    
                    objA.setPlaca(objE.leerTexto("Placa: "));
                    objA.setMarca(objE.leerTexto("Marca: "));
                    objA.setModelo(objE.leerEntero("Modelo: "));
                    objA.setValor(objE.leerDecimal("Valor: "));
                objF.setObjV(objA);*/
                
                //opcion 2 para agregar el auto al formulario
                //auto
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
         
            //Pasa del modelo a al vista
            objE.mostrar("\n| DATOS FORMULARIO: |"+
                        objF.toString()+"\nValor impuesto: " + objF.valorPago());                       
    } 
}
