
//Presentado por: Daniel Callejas
//20212578014
package modelo;

public class Consulta {
    private Fecha fechaC;
    private Hora horaC;
    private String servicio;
    //constructores
    public Consulta(Fecha fechaC, Hora horaC, String servicio) {
        this.fechaC = fechaC;
        this.horaC = horaC;
        this.servicio = servicio;
    }
    public Consulta() {
        this.fechaC = new Fecha();
        this.horaC = new Hora();
        this.servicio = "";
    }
    //Getter and setter
    public Fecha getFechaC() {
        return fechaC;
    }

    public void setFechaC(Fecha fechaC) {
        this.fechaC = fechaC;
    }

    public Hora getHoraC() {
        return horaC;
    }

    public void setHoraC(Hora horaC) {
        this.horaC = horaC;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }
    //
    @Override
    public String toString() {
        return "\nFecha Consulta: " + fechaC +
                "\nHora Consulta: " + horaC +
                "\nServicio: " + servicio;
    }
}
