/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author AngelDarkerZ
 */
public class Productos {
    
    private String codP, descP;
    private double precioP;
    private int cantP;

    public Productos(String codP, String descP, double precioP, int cantP) {
        this.codP = codP;
        this.descP = descP;
        this.precioP = precioP;
        this.cantP = cantP;
    }
    
    public Productos(){
    
        int codP = (int)(Math.random()*999 + 100);
        this.codP = "P"+codP;
        this.descP = "";
        this.precioP = 0;
        this.cantP = 0;
        
    }

    public String getCodP() {
        return codP;
    }

    public void setCodP(String codP) {
        this.codP = codP;
    }

    public String getDescP() {
        return descP;
    }

    public void setDescP(String descP) {
        this.descP = descP;
    }

    public double getPrecioP() {
        return precioP;
    }

    public void setPrecioP(double precioP) {
        this.precioP = precioP;
    }

    public int getCantP() {
        return cantP;
    }

    public void setCantP(int cantP) {
        this.cantP = cantP;
    }
    
    public double IVA(){
    
        double iva = 0;
        
        return iva = precioP*0.19;
        
    }
    
    public double valorPago(){
    
        return precioP+IVA()*cantP;
    
    }

    @Override
    public String toString() {
        return  "\nCodigoP: " + codP + 
                "\nDescripciónP: " + descP + 
                "\nPrecioP: " + precioP + 
                "\nCantidadP: " + cantP;
    }
    
    public String datosA() {
        return  codP + ";" + descP + ";" + precioP + ";" + cantP;
    }
    
}
