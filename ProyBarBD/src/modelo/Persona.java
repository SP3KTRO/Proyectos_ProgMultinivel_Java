package modelo;

public abstract class Persona {
    
    protected String nombreP, idP;
    protected Fecha fNac;

    public Persona(String nombreP, String idP, Fecha fNac) {
        this.nombreP = nombreP;
        this.idP = idP;
        this.fNac = fNac;
    }

    public Persona(String nombreP, String idP) {
        this.nombreP = nombreP;
        this.idP = idP;
    }
    
    public Persona(String nombreP){
        this.nombreP = nombreP;
    }
    
    public Persona(){
    
        this.nombreP = "";
        this.idP = "";
        this.fNac = new Fecha();     
    }

    public String getNombreP() {
        return nombreP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }

    public String getIdP() {
        return idP;
    }

    public void setIdP(String idP) {
        this.idP = idP;
    }

    public Fecha getfNac() {
        return fNac;
    }

    public void setfNac(Fecha fNac) {
        this.fNac = fNac;
    }

    @Override
    public String toString(){
    
        return  "\nNombre: " + nombreP + 
                "\nCedula de Ciudadania: " + idP + 
                "\nFecha de Nacimiento: " + fNac.toString() +
                "\nEdad: "+ fNac.cantAnios();
    } 
    public abstract int edadP();
    
}
