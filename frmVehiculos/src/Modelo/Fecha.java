
package Modelo;
//Johan Stiven Castañeda
import java.util.Calendar;

public class Fecha {
    private int aa, mm, dd;

    public Fecha(int dd, int mm, int aa) {
        this.aa = aa;
        this.mm = mm;
        this.dd = dd;
    }
    
    public Fecha() {
        //Inicializa con la fecha del sistema
        Calendar fechaSystem = Calendar.getInstance();
        aa = fechaSystem.get(Calendar.YEAR);
        mm = fechaSystem.get(Calendar.MONTH)+1;
        dd = fechaSystem.get(Calendar.DAY_OF_MONTH);
    }
    
    @Override
    public String toString() {
        return  dd+"/"+mm+"/"+aa;
    }

    public int getAa() {
        return aa;
    }
    
    public void setAa(int aa) {
        this.aa = aa;
    }
    
    public int getMm() {
        return mm;
    }
    
    public void setMm(int mm) {
        this.mm = mm;
    }
    
    public int getDd() {
        return dd;
    }
    
    public void setDd(int dd) {
        this.dd = dd;
    }
        
}
