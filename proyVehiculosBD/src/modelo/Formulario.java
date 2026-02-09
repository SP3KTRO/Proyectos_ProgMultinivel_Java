
package modelo;

public class Formulario {
    private String nroF, tipoV;
    private Fecha fech;
    private Hora hour;
    private Persona usuario;
    private Vehiculo vehi;
   //constructores
    public Formulario(String nroF, Fecha fech, Hora hour, Persona usuario, Vehiculo vehi, String tipoV) {
        this.nroF = nroF;
        this.tipoV = tipoV;
        this.fech = fech;
        this.hour = hour;
        this.usuario = usuario;
        this.vehi = vehi;
    }  
    public Formulario() {
        int cod = (int)(Math.random()*999+100);
        this.nroF = "FMR-"+cod;
        this.tipoV = "";
        this.fech = new Fecha();
        this.hour = new Hora();
        this.usuario = new Persona();
        this.vehi = null;
    }
    //getter and setter

    public String getNroF() {
        return nroF;
    }

    public void setNroF(String nroF) {
        this.nroF = nroF;
    }

    public String getTipoV() {
        return tipoV;
    }

    public void setTipoV(String tipoV) {
        this.tipoV = tipoV;
    }
    
    public Fecha getFech() {
        return fech;
    }

    public void setFech(Fecha fech) {
        this.fech = fech;
    }

    public Hora getHour() {
        return hour;
    }

    public void setHour(Hora hour) {
        this.hour = hour;
    }

    public Persona getUsuario() {
        return usuario;
    }

    public void setUsuario(Persona usuario) {
        this.usuario = usuario;
    }

    public Vehiculo getVehi() {
        return vehi;
    }

    public void setVehi(Vehiculo vehi) {
        this.vehi = vehi;
    }
    
    //metodos
    public double valorPago(){
        return vehi.impuesto();
    }
    
    @Override
    public String toString()
    {
        return "\nFormulario N°: " + nroF+
               "\nFecha: " + fech.toString()+
               "\nHora: " + hour.toString() +
               "\nDatos Propietario: " + usuario.toString()+
               "\nEdad: " + usuario.edad()+
               "\nTipo De Vehiculo: "+ tipoV +
               "\nDatos Vehiculo: " + vehi.toString();                 
    }
}