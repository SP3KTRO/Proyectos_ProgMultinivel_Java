package modelo;

import java.util.ArrayList;

public class ListaBebidas {
    private ArrayList <Bebidas> listaBeb;
    //constructores
    public ListaBebidas(ArrayList<Bebidas> listaBeb) {
        this.listaBeb = listaBeb;
    }
    public ListaBebidas() {
        this.listaBeb = new ArrayList <Bebidas>();
    }
    //getter and setter
    public ArrayList<Bebidas> getlistaBeb() {
        return listaBeb;
    }
    public void setlistaBeb(ArrayList<Bebidas> listaBeb) {
        this.listaBeb = listaBeb;
    }
    
    @Override
    public String toString() {
        String bebidas = "";
        for (int i=0; i<listaBeb.size();i++){
            bebidas+= listaBeb.get(i).toString()+"\n";
        }
        return "\nProductos Consumidos: \n"+ bebidas + " \n " + "\nTOTAL: $"+total();
    }
    
    public int total() {
        int form = 0;
        for(int i=0; i<listaBeb.size(); i++) {
            form+=listaBeb.get(i).getvalorProd();      
        }   
        return form;
    }
    
    public String nombre() {
        String form = "";
        for(int i=0; i<listaBeb.size(); i++) {
            form+=listaBeb.get(i).getNomProd();      
        }   
        return form;
    }
    
    public int cant() {
        int form = 0;
        for(int i=0; i<listaBeb.size(); i++) {
            form+=listaBeb.get(i).getCant();      
        }   
        return form;
    }
    
    public int precio() {
        int form = 0;
        for(int i=0; i<listaBeb.size(); i++) {
            form+=listaBeb.get(i).getPrecio();      
        }   
        return form;
    }
    
}