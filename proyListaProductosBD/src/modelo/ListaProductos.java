//Presentado por: Daniel Callejas
//20212578014
package modelo;

import java.util.ArrayList;

public class ListaProductos {
    private ArrayList <Producto> listaP;
    //constructores
    public ListaProductos(ArrayList<Producto> listaP) {
        this.listaP = listaP;
    }
    public ListaProductos() {
        this.listaP = new ArrayList <Producto>();
    }
    //getter and setter
    public ArrayList<Producto> getlistaP() {
        return listaP;
    }
    public void setlistaP(ArrayList<Producto> listaP) {
        this.listaP = listaP;
    }

    
    @Override
    public String toString() {
        String productos = "";
        for (int i=0; i<listaP.size();i++){
            productos+= "Producto " + (i+1)+":"+listaP.get(i).toString()+
                        "\nIVA: $"+listaP.get(i).IVA()+"\nValor a pagar: $" + listaP.get(i).valorPago()+"\n";
        }
        return "\nListaProductos: \n"+productos;
    }
}
