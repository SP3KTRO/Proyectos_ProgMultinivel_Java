//Presentado por: Daniel Callejas
//20212578014
package modelo;

import java.util.ArrayList;

public class Rectangulo extends Figura{

    //constructores
    public Rectangulo(ArrayList<Punto> puntos) {
        super(puntos);
        
    }
    public Rectangulo() {  
        super();
    }
    //metodos
    public double ancho(){
        return Math.abs(this.getPuntos().get(1).getCx() - this.getPuntos().get(0).getCx());
    }
    public double alto(){
        return Math.abs(this.getPuntos().get(1).getCy() - this.getPuntos().get(0).getCy());
    }
    @Override
    public double area() {
        return alto()*ancho();
    }
}
