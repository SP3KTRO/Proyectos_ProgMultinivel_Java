//Presentado por: Daniel Callejas
//20212578014
package modelo;

import java.util.ArrayList;

public class ListaFiguras {
    private ArrayList <Figura> lista;
    //constructores

    public ListaFiguras(ArrayList<Figura> lista) {
        this.lista = lista;
    }
    public ListaFiguras() {
        this.lista = new <Figura> ArrayList();
    }
    //getter and setter
    public ArrayList<Figura> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Figura> lista) {
        this.lista = lista;
    }
    
    //
    
    public double SumaArea(){
        double figs=0.0;
        for (int i=0; i<lista.size();i++)
            figs+=lista.get(i).area();
        return figs;
    }

    @Override
    public String toString() {
        String fig, figs;
        figs="\n";
        for (int i=0; i<lista.size();i++){
            if(lista.get(i) instanceof Circulo)
                fig="Circulo";
            else if(lista.get(i) instanceof Rectangulo)
                fig="Rectangulo";
            else
                fig="Pentagono";  
            
            figs+="\nFigura: "+ (i+1) +"\nTipo: "+ fig +"\n"+ lista.get(i).toString();
        }
        return "ListaFiguras: "+ figs;
    }   
}
