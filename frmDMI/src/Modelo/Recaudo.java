
package Modelo;

import java.util.ArrayList;

public class Recaudo {
    private ArrayList<Formulario> listaF;

    public Recaudo(ArrayList<Formulario> listaF) {
        this.listaF = listaF;
    }

    public Recaudo() {
        this.listaF = new ArrayList<>();
    }

    @Override
    public String toString() {
        String form = "", tipoV;
        for(int i=0; i<listaF.size(); i++) {
            if(listaF.get(i).getObjV() instanceof Auto){
                tipoV = "Formulario Auto\n"; 
            }else{
                tipoV = "Formulario Moto\n";
            }
            form+=listaF.get(i).toString()+"\n"+
                    "Valor Impuesto: "+listaF.get(i).valorPago();
        }   
        return "Recaudo " + form + "\n";
    }

    public double totalRecaudo() {
        double form = 0;
        for(int i=0; i<listaF.size(); i++) {
            form+=listaF.get(i).valorPago();
            
        }   
        return form;
    }
    
    public int cantAutos() {
        int cant = 0;
        for(int i=0; i<listaF.size(); i++) {
            if(listaF.get(i).getObjV() instanceof Auto)
                cant++; 
        }   
        return cant;
    }
    
    public int cantMoto() {
        int cant = 0;
        for(int i=0; i<listaF.size(); i++) {
            if(listaF.get(i).getObjV() instanceof Moto)
                cant++; 
        }   
        return cant;
    }   
    
    public ArrayList<Formulario> getListaF() {
        return listaF;
    }

    public void setListaF(ArrayList<Formulario> listaF) {
        this.listaF = listaF;
    }    
}