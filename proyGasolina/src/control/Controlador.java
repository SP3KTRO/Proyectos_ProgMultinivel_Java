/*Generar los datos de facturación por el servicio de tanqueo de un vehículo, donde el valor del
galón es de 9000 pesos, se registra la placa del vehículo y la cantidad de galones consumidos. La
Factura generada deberá contener los siguientes datos: Nro Factura, Fecha de la factura, los datos
del vehículo (Placa, galones consumidos) y el valor a pagar.*/

//Presentado por: Daniel Callejas
//20212578014
package control;

import modelo.Factura;
import modelo.Vehiculo;
import vista.Entrada;

public class Controlador
{
    private Entrada objE;
    private Factura objF;
    //constructores
    public Controlador(Entrada objE,Factura objF) {
        this.objE = objE;
        this.objF = objF;
    }
    public Controlador() {
        this.objE = new Entrada();
        this.objF = new Factura();
    }
    //getter y setter 
    public Entrada getObjE() {
        return objE;
    }

    public void setObjE(Entrada objE) {
        this.objE = objE;
    }

    public Factura getObjF() {
        return objF;
    }

    public void setObjF(Factura objF) {
        this.objF = objF;
    }
    //metodo iniciar
    public void iniciar(){
            objE.mostrar("|| GASOLINERA ||");
            //Vehiculo
            objE.mostrar("\nDigite los datos de su Vehiculo");
            objF.setVehi(new Vehiculo (objE.leerTexto("Placa: "),
                                       objE.leerDecimal("cantidad de galones de gasolina: ")));
            //mostrar
            objE.mostrar("\n*********FACTURA********* \n"
                    +objF.toString()
                    +"\n\nTOTAL A PAGAR: $"+objF.pagar()
                    +"\n**************************");
    } 
}