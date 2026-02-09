/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 *
 * @author Principal
 */
public class Producto {
    protected String cod,nom;
    protected double precio;
    protected int cant;

public Producto (String cod, String nom, double precio, int cant) {
    this.cod=cod; this.nom = nom;
    this.precio = precio; this.cant = cant;
}

public Producto () {
    int cod = (int) ( Math.random()) *999+100;
    this.cod = "P"+cod; this.nom = "";
    this.precio = 0; this.cant = 0;
}

public double IVA(){
    return precio * 0.19;
}

public double valorPago(){
    return precio*cant;
}

    @Override
    public String toString() {
        return  "\ncodigo: "+ cod + 
                "\n nombre: " + nom +
                "\nprecio: "+ precio +
                "\n cantidad:" + cant;
    }
    
    public String datosA() {
        return   cod + ";" + nom + ";"+ precio + ";" + cant;
    }
    
    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCant() {
        return cant;
    }

    public void setCant(int cant) {
        this.cant = cant;
    }
    
    
}
