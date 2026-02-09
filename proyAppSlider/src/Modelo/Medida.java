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
public class Medida {
    
    private double ValorM;

    public Medida(double ValorM) {
        this.ValorM = ValorM;
    }
    
    public Medida(){
    
        this.ValorM = 0;
        
    }

    public double getValorM() {
        return ValorM;
    }

    public void setValorM(double ValorM) {
        this.ValorM = ValorM;
    }

    @Override
    public String toString() {
        return "Valor; " + ValorM;
    }
    
    public double convertirCm(){
    
        return ValorM * 100; 
        
    }
    
    public double convertirDm(){
    
        return ValorM * 10; 
        
    }
    
}
