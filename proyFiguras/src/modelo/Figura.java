//Presentado por: Daniel Callejas
//20212578014
package modelo;

import java.util.ArrayList;

public abstract class Figura {
    protected ArrayList <Punto> puntos;
    //constructores
    public Figura(ArrayList<Punto> puntos) {
        this.puntos = puntos;
    }
    public Figura() {
        this.puntos = new <Punto> ArrayList() ;
    }
    //getter and setter
    public ArrayList<Punto> getPuntos() {
        return puntos;
    }

    public void setPuntos(ArrayList<Punto> puntos) {
        this.puntos = puntos;
    }
    //metodos
    public abstract double area();

    @Override
    public String toString() {
        String pts = "";
        for (int i=0; i<puntos.size();i++)
            pts+=puntos.get(i).toString()+"\n";          
        return pts;
    }
}
