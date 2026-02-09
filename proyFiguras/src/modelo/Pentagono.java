//Presentado por: Daniel Callejas
//20212578014
package modelo;

import java.util.ArrayList;

public class Pentagono extends Figura{
    
    //constructores
    public Pentagono(ArrayList<Punto> puntos) {    
        super(puntos);
    }
    public Pentagono() {
        super();
    }
    //metodos
    public double perimetro(){
        double perimetro = 0.0;
        for (int i=0; i<puntos.size();i++){
            perimetro+=puntos.get(i).getCx()- puntos.get(i).getCy();
            perimetro++;
        }
        return perimetro;
    }
    public double radio() {
        return Math.abs((this.getPuntos().get(1).getCx() - this.getPuntos().get(0).getCx())/2);
    }
    public double apotema(){
        return Math.abs(Math.sqrt(Math.pow(radio(), 2) - Math.pow(this.getPuntos().get(1).getCx(), 2)/2));
    } 
    @Override
    public double area() {
        return (perimetro()*apotema())/2;
    } 
}
