//Presentado por: Daniel Callejas
//20212578014
package control;

import modelo.ListaProductos;
import modelo.Producto;
import vista.CajasMensaje;

public class Controlador {
    private CajasMensaje objE;
    private ListaProductos listaP;
    //constructores
    public Controlador(CajasMensaje objE, ListaProductos listaP) {
        this.objE = objE;
        this.listaP = listaP;
    }
    public Controlador() {
        this.objE = new CajasMensaje();
        this.listaP = new ListaProductos();
    }
    //getter and setter
    public CajasMensaje getObjE() {
        return objE;
    }

    public void setObjE(CajasMensaje objE) {
        this.objE = objE;
    }

    public ListaProductos getListaP() {
        return listaP;
    }

    public void setListaP(ListaProductos listaP) {
        this.listaP = listaP;
    }
    //iniciar
    public void iniciar(){
        int resp=0;
        objE.setTitulo("Lista de productos");
        do{
            objE.mostrar("Datos de producto: ");
            listaP.getlistaP().add(new Producto(objE.leerTexto("Código: "),
                                                objE.leerTexto("Nombre: "),
                                                objE.leerDecimal("Precio: "),
                                                objE.leerEntero("Cantidad: ")));
            resp= objE.leerEntero("Desea registrar otro producto? \n1. Si\n2. No");
        }
        while (resp==1);
            objE.mostrar("\nDatos Registrados \n"+listaP.toString());         
    }
}
