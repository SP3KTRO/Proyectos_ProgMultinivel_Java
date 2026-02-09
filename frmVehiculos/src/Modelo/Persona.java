/*
 ID nombre y telefono
 */
package Modelo;

public class Persona {
    String ID, nom, tel, email;
    Fecha dNac;

    public Persona(String ID, String nom, String tel, String email, Fecha dNac) {
        this.ID = ID;
        this.nom = nom;
        this.tel = tel;
        this.email = email;
        this.dNac = dNac;
    }
    
    public Persona() {
        ID = "";
        nom = "";
        tel = "";
        email = "";
        dNac = new Fecha();
    }    

    @Override
    public String toString() {
        return "Propietario:\n" + "ID: " + ID + 
               "\nNombre: " + nom + 
               "\nTelefono: " + tel +
               "\nCorreo: " + email +
               "\nFecha de Nacimiento: " + dNac.toString();
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Fecha getdNac() {
        return dNac;
    }

    public void setdNac(Fecha dNac) {
        this.dNac = dNac;
    }
}
