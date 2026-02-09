
//Presentado por: Daniel Callejas
//20212578014
package modelo;

public class Factura {
    private int nroF;
    private Fecha fechaF;
    private Consulta consulta;
    private Persona paciente;
    //constructores
    public Factura(int nroF, Fecha fechaF, Consulta consulta, Persona paciente) {
        this.nroF = nroF;
        this.fechaF = fechaF;
        this.consulta = consulta;
        this.paciente = paciente;
    }
     public Factura() {
        this.nroF = 1;
        this.fechaF = new Fecha();
        this.consulta = new Consulta();
        this.paciente = new Persona();
    }
     //getter anda setter
    public int getNroF() {
        return nroF;
    }

    public void setNroF(int nroF) {
        this.nroF = nroF;
    }

    public Fecha getFechaF() {
        return fechaF;
    }

    public void setFechaF(Fecha fechaF) {
        this.fechaF = fechaF;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public Persona getPaciente() {
        return paciente;
    }

    public void setPaciente(Persona paciente) {
        this.paciente = paciente;
    }
    //metodos
    public double valorPago()
    {
        double pago = 0;
        if (null != consulta.getServicio())
        switch (consulta.getServicio()) {
            case "1":
                pago=100000;
                break;
            case "2":
                pago=50000;
                break;
            case "3":
                pago=80000;
                break;
            case "4":
                pago=60000;
            default:
                break;
        }
        return pago;
    }
    //metodo edad
    public int years()
    {
        return paciente.edad();
    }
    @Override
    public String toString() {
        return "\nN° factura: " + nroF + "\nFecha factura: " + fechaF
                + "\nConsulta: " + consulta + "\nPaciente: " + paciente;
    }
}

