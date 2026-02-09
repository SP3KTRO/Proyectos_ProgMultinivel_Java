//Presentado por: Daniel Callejas
//20212578014
package control;

import modelo.Circulo;
import modelo.Figura;
import modelo.ListaFiguras;
import modelo.Pentagono;
import modelo.Punto;
import modelo.Rectangulo;
import vista.CajasMensaje;

public class Controlador {
    private ListaFiguras lista;
    private CajasMensaje objCM;
    //constructores
    public Controlador(ListaFiguras lista, CajasMensaje objCM) {
        this.lista = lista;
        this.objCM = objCM;
    }
    public Controlador() {
        this.lista = new ListaFiguras();
        this.objCM = new CajasMensaje();
    }
    //getter and setter
    public ListaFiguras getLista() {
        return lista;
    }

    public void setLista(ListaFiguras lista) {
        this.lista = lista;
    }

    public CajasMensaje getObjCM() {
        return objCM;
    }

    public void setObjCM(CajasMensaje objCM) {
        this.objCM = objCM;
    }
    //metodo iniciar
    
    public void iniciar(){
        do{
        objCM.setTitulo("Figuras");
        //
        int opc=objCM.leerEntero("Figuras \n1. Circulo \n2. Rectangulo \n3. Pentagono");
        Figura objF=null;
        switch(opc){
            case 1:
                objF=new Circulo();
                for (int i=0; i<2; i++){
                    objF.getPuntos().add(new Punto(
                                    objCM.leerEntero("Coordenada X punto "+(i+1)),
                                    objCM.leerEntero("Coordenada Y punto "+(i+1))));                     
                }
            //mostrar
            objCM.mostrar("Datos Circulo: "+ objF.toString() +
                          "\nArea: "+ objF.area());
            break;
            case 2:
                objF=new Rectangulo();
                for (int i=0; i<2; i++){
                   objF.getPuntos().add(new Punto(
                                    objCM.leerEntero("Coordenada X punto "+(i+1)),
                                    objCM.leerEntero("Coordenada Y punto "+(i+1))));                       
                }
            //mostrar
            objCM.mostrar("Datos Rectangulo: "+ objF.toString() +
                          "\nArea: "+ objF.area());
                break;
            case 3:
                objF = new Pentagono();
                for (int i=0; i<5; i++){
                   objF.getPuntos().add(new Punto(
                                    objCM.leerEntero("Coordenada X punto "+(i+1)),
                                    objCM.leerEntero("Coordenada Y punto "+(i+1))));                       
                }
            //mostrar
            objCM.mostrar("Datos Pentagono: "+ objF.toString() +
                          "\nArea: "+ objF.area());
        }
        lista.getLista().add(objF); //polimorfismo
        }
        while(objCM.confirmar("¿Desea registrar otra figura?"));
        //
        objCM.mostrar("Lista de figuras: "+ lista.toString() +
                      "\nSuma de las areas: "+ lista.SumaArea());
    }
}
