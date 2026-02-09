/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.util.ArrayList;

/**
 *
 * @author AngelDarkerZ
 */
public class ListaProductos {
    
    private ArrayList<Productos> listaP;

    public ListaProductos(ArrayList<Productos> listaP) {
        this.listaP = listaP;
    }
    
    public ListaProductos(){
    
        this.listaP = new ArrayList<Productos>();
    
    }

    public ArrayList<Productos> getListaP() {
        return listaP;
    }

    public void setListaP(ArrayList<Productos> listaP) {
        this.listaP = listaP;
    }

    @Override
    public String toString() {
        
        String productos = "";
        for(int i = 0; i < listaP.size(); i++){
        
            productos += "Producto "+ (i+1) + ":" + listaP.get(i).toString() +
                         "\nValor de pago: "+ listaP.get(i).valorPago()+"\n";
        
        }
        
        return "ListaProductos: \n "+ productos;
        
    }
    
}
