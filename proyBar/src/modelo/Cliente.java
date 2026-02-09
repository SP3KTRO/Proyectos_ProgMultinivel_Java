
package modelo;

public class Cliente extends Persona{

    public Cliente(String nombreP, String idP, Fecha fNac) {
        super(nombreP, idP, fNac);
    }

    public Cliente() {
        super();
    }
            
    public String datosCliente() {
    return  nombreP + ";" + idP + ";" + edadP();
    }

    @Override
    public int edadP() {
        return fNac.cantAnios();
    }
}
