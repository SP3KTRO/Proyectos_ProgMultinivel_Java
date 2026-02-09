package modelo;

public class Administrador extends Persona{
    
    private int codigo;

    public Administrador(String nombreP, String idP, Fecha fNac, int codigo) {
        super(nombreP, idP, fNac);
        this.codigo = codigo;
    }

    public Administrador(int codigo, String nombreP, String idP) {
        super(nombreP, idP);
        this.codigo = codigo;
    }

    public Administrador() {
        super();
        this.codigo = 0;
    }
    //getter and setter
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return super.toString()+ "\nCodigo:" + codigo;
    }
    public String datosAdmin() {
        return  nombreP + ";" + idP + ";" + edadP() + ";" + codigo;
    }

    @Override
    public int edadP() {
        return fNac.cantAnios(); 
    }
}
