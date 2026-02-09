
package Modelo;

public class Formulario {
    private String numF;
    private Fecha fRegistro;
    private Persona propietario;
    private Vehiculo objV;
    
    public Formulario(String numF, Fecha fRegistro, Persona propietario, Vehiculo objV) {
        this.numF = numF;
        this.fRegistro = fRegistro;
        this.propietario = propietario;
        this.objV = objV;
    }   
    
    public Formulario() {
        int cod = (int)(Math.random()*999+100);
        this.numF = "FMR-"+cod;
        this.fRegistro = new Fecha();
        this.propietario = new Persona();
        this.objV = null;
    }

    @Override
    public String toString() {
        return "Formulario Imupesto" + 
                "\nNumero Formulario:" + numF + 
                "\nRegistro:" + fRegistro.toString() + 
                "\nPropietario: " + propietario.toString() + 
                "\nVehiculo: " + objV.toString();
    }
    
    public double valorPago(){
        return objV.impuesto();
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

    public Persona getPropietario() {
        return propietario;
    }

    public void setPropietario(Persona propietario) {
        this.propietario = propietario;
    }

    public Vehiculo getObjV() {
        return objV;
    }

    public void setObjV(Vehiculo objV) {
        this.objV = objV;
    }  
}
