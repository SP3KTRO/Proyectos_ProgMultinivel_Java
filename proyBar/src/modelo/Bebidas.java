package modelo;

public class Bebidas {
    protected String nomProd;
    protected int precio, cant;
    //

    public Bebidas(String nomProd, int precio, int cant) {
        this.nomProd = nomProd;
        this.precio = precio;
        this.cant = cant;
    }
    public Bebidas() {
        this.nomProd = "";
        this.precio = 0;
        this.cant = 0;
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
    public double valorPago(){
        return (precio*cant);
    }
    @Override
    public String toString() {
        return ""+ nomProd +
               "$" + precio +
               " --- Cantidad: " + cant +
               " --- Subtotal: $" + valorPago();
    }
    public String datosA() {
        return nomProd + ";" + precio + ";" + cant + ";" + valorPago();
    }
}
