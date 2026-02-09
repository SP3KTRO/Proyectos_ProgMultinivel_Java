/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author Principal
 */
public class ListaProductos {
     private ArrayList <Producto> ListaP;
     
  
public ListaProductos (ArrayList<Producto> ListaP){
   this.ListaP = ListaP;
}

public ListaProductos (){
   this.ListaP = new ArrayList<Producto>();
}

  @Override
  public String toString() {
    String productos="";
    for (int i = 0; i < ListaP.size(); i++) {
        productos+= "\nProducto "+ (i+1)+":"+ ListaP.get(i).toString()+
                    "\nPago: "+ListaP.get(i).valorPago()+"\n";  
      } 
    return "ListaProductos :\n" + productos;
  }

    public ArrayList<Producto> getListaP() {
        return ListaP;
    }

    public void setListaP(ArrayList<Producto> ListaP) {
        this.ListaP = ListaP;
    }
  
}
