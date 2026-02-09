
//Presentado por: Daniel Callejas
//20212578014
package modelo;


public class Factura
{
    private Fecha fech;
    private Vehiculo vehi;
    private int nroFactura;
    //constructores
    public Factura(Fecha fech,Vehiculo vehi,int nroFactura) {
        this.fech = fech;
        this.vehi = vehi;
        this.nroFactura = nroFactura;
    }  
    public Factura()
    {
        this.fech= new Fecha();
        this.vehi= new Vehiculo();
        this.nroFactura = (int) (Math.random()*1000);;
    }
    //getter y setter
    public Vehiculo getVehi() {
        return vehi;
    }

    public void setVehi(Vehiculo vehi) {
        this.vehi = vehi;
    }
    
    public Fecha getFech() {
        return fech;
    }

    public void setFech(Fecha fech) {
        this.fech = fech;
    }

    public int getNroFactura() {
        return nroFactura;
    }

    public void setNroFactura(int nroFactura) {
        this.nroFactura = nroFactura;
    }
    //metodo para calcular los galones a pagar
    public double pagar()
    {
        if(vehi.getGalones() > 0.0)
        {
            return vehi.getGalones()*9000;
        }
        else
        {
            return vehi.getGalones();
        }     
    }

    @Override
    public String toString()
    { 
        return "\nN° Factura: "+ nroFactura+
                "\nFecha de la Factura: "+ fech+
                "\nDatos Vehiculo: "+vehi;
    }     
}