
//Presentado por: Daniel Callejas
//20212578014
package control;

import modelo.Consulta;
import modelo.Fecha;
import modelo.Factura;
import modelo.Hora;
import modelo.Persona;
import vista.Entrada;

public class Controlador
{
    private Entrada objE; //Objeto de la vista
    private Factura objF; //Objeto de la factura
    //constructores
    public Controlador(Entrada objE, Factura objF) {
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
    public void iniciar()
    {
            objE.mostrar("| CONSULTORIO ODONTOLOGICO |");
            objE.mostrar("\nDigite sus datos personales: ");
            //Persona
            objF.setPaciente(new Persona (objE.leerTexto("Nombre: "),
                                          objE.leerTexto("Email: "),
                                          objE.leerTexto("ID: "),
                                          objE.leerTexto("telefono: "),
                                          new Fecha(objE.leerEntero("Fecha de Nacimiento: \nDia: "),
                                                    objE.leerEntero("Mes: "),
                                                    objE.leerEntero("Año: "))));
            //consulta
            objE.mostrar("\nDigite la fecha de la consulta: ");
            objF.setConsulta(new Consulta (new Fecha(objE.leerEntero("Dia: "),
                                                     objE.leerEntero("Mes: "),
                                                     objE.leerEntero("Año: ")),
                                           new Hora(objE.leerEntero("Digite la hora de la consulta (HH:MM:SS):\nHora: "),
                                                    objE.leerEntero("Minutos: "),
                                                    objE.leerEntero("Segundos: ")),
                                           objE.leerTexto("Digite el tipo de servicio: "
                                                        + "\n1. Ortodoncia"
                                                        + "\n2. Extraccion"
                                                        + "\n3. Limpieza"
                                                        + "\n4. Calzas")));
            //metodo mostrar
            objE.mostrar("\n*********FACTURA** ******");
            objE.mostrar(objF.toString()+"\nEdad: "+objF.years()+
                        "\n\nTOTAL A PAGAR: $"+objF.valorPago()+
                        "\n**************************");
    } 
}
