
//Presentado por: Daniel Callejas
//20212578014
package vista;

import java.util.Scanner;

public class Entrada
{
    private Scanner entrada;
    private String titulo;
    //constructores
    public Entrada(Scanner entrada, String titulo) {
        this.entrada = entrada;
        this.titulo = titulo;
    }
    public Entrada() {
        this.entrada = new Scanner(System.in);
        this.titulo = "";
    }
    //getter and setter
    public Scanner getEntrada() {
        return entrada;
    }

    public void setEntrada(Scanner entrada) {
        this.entrada = entrada;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    //metodos
    public String leerTexto(String msj){
        System.out.println(msj);
        return entrada.next();
    }
    public int leerEntero(String msj){
        System.out.println(msj);
        return entrada.nextInt();
    }
    public double leerDecimal(String msj){
        System.out.println(msj);
        return entrada.nextDouble();
    }
    public void mostrar(String msj){
        System.out.println(msj);
    }
}
