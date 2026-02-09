package modelo;

public class Bebidas {
    protected String nomProd;
    protected int precio, cant;
    protected double valorProd;
    //

    public Bebidas(String nomProd, int precio, int cant, double valorProd) {
        this.nomProd = nomProd;
        this.precio = precio;
        this.cant = cant;
        this.valorProd = valorProd;
    }
    public Bebidas() {
        this.nomProd = "";
        this.precio = 0;
        this.cant = 0;
        this.valorProd = 0;
    }
    //

    public String getNomProd() {
        return nomProd;
    }

    public void setNomProd(String nomProd) {
        this.nomProd = nomProd;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getCant() {
        return cant;
    }

    public void setCant(int cant) {
        this.cant = cant;
    }
   
    public double getvalorProd(){
        return (precio*cant);
    }
    
    public void setvalorProd(int valorProd){
        this.valorProd = valorProd;
    }
    
    @Override
    public String toString() {
        return "" + nomProd +
               "$" + precio +
               "Cantidad: " + cant +
               "Subtotal: $" + getvalorProd();
    }
    public String datosA() {
        return nomProd + ";" + precio + ";" + cant + ";" + getvalorProd();
    }
}
