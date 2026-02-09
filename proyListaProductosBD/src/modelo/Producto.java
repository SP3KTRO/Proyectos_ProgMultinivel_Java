//Presentado por: Daniel Callejas
//20212578014
package modelo;

public class Producto {
    protected String cod, nom;
    protected double precio;
    protected int cant;
    //constructores
    public Producto(String cod, String nom, double precio, int cant) {
        this.cod = cod;
        this.nom = nom;
        this.precio = precio;
        this.cant = cant;     
    }
    public Producto() {
        int cod = (int)(Math.random()*1000);
        this.cod = "P"+cod;
        this.nom = "";
        this.precio = 0.0;
        this.cant = 0;     
    }
    //getter and setter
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
    //metodos
    public double IVA(){
        return (precio*cant)*0.19;
    }
    public double valorPago(){
        return (precio*cant)+IVA();
    }

    @Override
    public String toString() {
        return "\nCodigo: " + cod +
               "\nNombre: " + nom +
               "\nPrecio: " + precio +
               "\nCantidad: " + cant;
    }
    public String datosA() {
        return cod + "," + nom + "," + precio + "," + cant;
    }
}
