//Presentado por: Daniel Callejas
//20212578014
package modelo;

public class Punto {
    protected int cx, cy;
    //constructores
    public Punto(int cx, int cy) {
        this.cx = cx;
        this.cy = cy;
    }
    public Punto() {
        this.cx = 0;
        this.cy = 0;
    }
    //getter and setter
    public int getCx() {
        return cx;
    }

    public void setCx(int cx) {
        this.cx = cx;
    }

    public int getCy() {
        return cy;
    }

    public void setCy(int cy) {
        this.cy = cy;
    }
    
    //
    
    @Override
    public String toString() {
        return "\n[" +cx+ "," +cy+ "]";
    }
}
