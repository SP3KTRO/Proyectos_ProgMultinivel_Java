package modelo;

public class Formulario {
    
    private String numF;
    private Fecha fRegistro;
    private Hora hour;
    private Persona objP;

    public Formulario(String numF, Fecha fRegistro, Hora hour, Persona objP) {
        this.numF = numF;
        this.fRegistro = fRegistro;
        this.hour = hour;
        this.objP = objP;
    }
    
    public Formulario() {
        int cod = (int)(Math.random()*999+100);
        this.numF = "FMR-"+cod;
        this.fRegistro = new Fecha();
        this.hour = new Hora();
        this.objP = null;
    }

    @Override
    public String toString() {
        return "\nN° Factura: " + numF + 
               "\nFecha:" + fRegistro.toString() +
               "\nHora:" + hour.getHh() + hour.getMm() + hour.incSS() +
               "\nDatos Personales: " + objP.toString();
    }
    public String getNumF() {
        return numF;
    }

    public void setNumF(String numF) {
        this.numF = numF;
    }

    public Fecha getfRegistro() {
        return fRegistro;
    }

    public void setfRegistro(Fecha fRegistro) {
        this.fRegistro = fRegistro;
    }

    public Persona getObjP() {
        return objP;
    }

    public void setObjP(Persona objP) {
        this.objP = objP;
    }  

    public Hora getHour() {
        return hour;
    }

    public void setHour(Hora hour) {
        this.hour = hour;
    }
    
}
