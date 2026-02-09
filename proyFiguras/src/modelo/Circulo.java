//Presentado por: Daniel Callejas
//20212578014
package modelo;

import java.util.ArrayList;

public class Circulo extends Figura{
    //constrcutores
    public Circulo(ArrayList<Punto> puntos) {
        super(puntos);
    }
    public Circulo() {
        super();
    }
    //metodos
    public double radio(){
        
        return Math.abs((this.getPuntos().get(1).getCx() - this.getPuntos().get(0).getCx()) /2);
    }
    @Override
    public double area() {
        return Math.PI*Math.pow(radio(), 2);
    }   
}
