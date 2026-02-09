//Presentado por: Daniel Callejas
//20212578014
package vista;

import javax.swing.JOptionPane;

public class CajasMensaje {
 private String titulo,msj;
//constructores
public CajasMensaje(String titulo, String msj) {
	this.titulo = titulo;
	this.msj = msj;
}
public CajasMensaje() {
	this.titulo = "";
	this.msj = "";
}
//getter and setter
public String getTitulo() {
	return titulo;
}
public void setTitulo(String titulo) {
	this.titulo = titulo;
}
public String getMsj() {
	return msj;
}
public void setMsj(String msj) {
	this.msj = msj;
}
//metodos
public int leerEntero(String msj) {
	int valor;
	valor=Integer.parseInt(
			JOptionPane.showInputDialog(null,
					msj,titulo,1));
	return valor;
}
public double leerDecimal(String msj) {
	double valor;
	valor=Double.parseDouble(
			JOptionPane.showInputDialog(null,
					msj,titulo,1));
	return valor;
}
public String leerTexto(String msj) {
	return	JOptionPane.showInputDialog(null,
			msj,titulo,1);
}
//metodo mostrar
 public void mostrar(String msj) {
	JOptionPane.showMessageDialog(null,
			             msj, titulo, 1); 
 }
 //metodo confirmar
 public boolean confirmar(String msj) {
  int resp=JOptionPane.showConfirmDialog(
          null, msj, titulo, 0,JOptionPane.QUESTION_MESSAGE);
   if (resp==JOptionPane.YES_OPTION)
       return true;
   else
       return false;
 }
}
