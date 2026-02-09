package modelo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Persona
{
    private String nombre, email, id, telefono;
    private Fecha fNac;
    //constructores
    public Persona(String nombre, String email, String id, String telefono, Fecha fNac) {
        this.nombre = nombre;
        this.email = email;
        this.id = id;
        this.telefono = telefono;
        this.fNac = fNac;
    }
    
    public Persona(String nombre, String email, String id, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.id = id;
        this.telefono = telefono;
    }
    
    public Persona()
    {
        this.nombre = "";
        this.email = "";
        this.id = "";
        this.telefono = "";
        this.fNac= new Fecha();
    }
    //getter y setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws FormatoExcetions{
        Pattern pa= Pattern.compile("[0-9]");
        Matcher ma= pa.matcher(nombre);
        if(nombre.equals("")){
            throw new FormatoExcetions(111);
        }else if(ma.find()){
            throw new FormatoExcetions(112, "Nombre");
        }else
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws FormatoExcetions {
        if(email.equals("")){
            throw new FormatoExcetions(111);
        }else
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id)throws FormatoExcetions{
        Pattern pa= Pattern.compile("[.,-]");
        Matcher ma= pa.matcher(nombre);
        if(nombre.equals("")){
            throw new FormatoExcetions(111);
        }else if(ma.find()){
            throw new FormatoExcetions(113, "ID");
        }else
        this.id = id;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) throws FormatoExcetions {
        if(telefono.equals("")){
        throw new FormatoExcetions(111);
        }else
        this.telefono = telefono;
    }

    public Fecha getfNac() {
        return fNac;
    }

    public void setfNac(Fecha fNac) {
        this.fNac = fNac;
    }
    
    public int edad()
    {
        return fNac.cantAnios();
    }
    
    @Override
    public String toString()
    { 
        return 
               "\nNombre: "+ nombre +
               "\nEmail: "+ email +
               "\nIdentificación: "+ id +
               "\nTelefono: "+ telefono +
               "\nFecha de nacimiento: "+ fNac.toString();
    }      
}