
//Presentado por: Daniel Callejas
//20212578014
package modelo;

public class Vehiculo
{
    private String placa;
    private double galones;
    //constructores
    public Vehiculo(String placa, double galones) {
        this.placa = placa;
        this.galones = galones;
    }
    public Vehiculo() {
        this.placa = "";
        this.galones = 0.0;
    }
    //getter y setter
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGalones() {
        return galones;
    }

    public void setGalones(double galones) {
        this.galones = galones;
    }
    
    @Override
    public String toString()
    { 
        return "\nPlaca: " + placa +
               "\nGalones: " + galones;
    }   
}
