//Presentado por: Daniel Callejas
//20212578014
package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

public class ControladorBD implements ActionListener{
    private ListaProductos listaP;
    private Ventana frmP;
    //constructores

    public ControladorBD(ListaProductos listaP, Ventana frmP) {
        this.listaP = listaP;
        this.frmP = frmP;
    } 
    public ControladorBD() {
        this.listaP = new ListaProductos();
        this.frmP = new Ventana();
    }
    //getter and setter

    public ListaProductos getListaP() {
        return listaP;
    }

    public void setListaP(ListaProductos listaP) {
        this.listaP = listaP;
    }

    public Ventana getFrmP() {
        return frmP;
    }

    public void setFrmP(Ventana frmP) {
        this.frmP = frmP;
    }
    
    //iniciar
    public void iniciar(){
        frmP.setTitle("Lista de Productos (JTable)");
        frmP.setLocationRelativeTo(null);
        frmP.getTxtCod().setEnabled(false);
        frmP.getBtnRegistrar().addActionListener(this);
        frmP.getBtnArchivo().addActionListener(this);
        frmP.getBtnConectar().addActionListener(this);
        frmP.getBtnActualiza().addActionListener(this);
        frmP.getBtnEliminar().addActionListener(this);
        frmP.getBtnActualiza().setEnabled(false);
        frmP.getBtnEliminar().setEnabled(false);
        frmP.getBtnPdf().addActionListener(this);
        frmP.setVisible(true);
   }

    @Override
    public void actionPerformed(ActionEvent e) {
        ProductoDAO prodBD = new ProductoDAO();
        if (e.getSource().equals(frmP.getBtnConectar())){
            /*ConexionBD con = new ConexionBD();
            con.conectar();
            JOptionPane.showMessageDialog(frmP, con.getMensaje());*/
            frmP.getTblDatos().setModel(prodBD.consultar());
            frmP.getBtnActualiza().setEnabled(true);
            frmP.getBtnEliminar().setEnabled(true);
        }
        if (e.getSource().equals(frmP.getBtnArchivo())){
        try {
            ConexionArch con = new ConexionArch();
            /*JOptionPane.showMessageDialog(frmP,"Contenido Archivo \n" + con.leerDatos());*/
            String[] productos=con.leerDatos().split("\n");
            for (String producto : productos) {
                Object[] prod=producto.split(",");
                Producto objP=new Producto(prod[0].toString(), prod[1].toString(), Double.parseDouble((String)prod[2]),
                                           Integer.parseInt((String)prod[3]));
                agregarProductos(objP, frmP.getTblDatos());
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frmP, "Error de I/O en archivo");
        }
       }
    if (e.getSource().equals(frmP.getBtnRegistrar())){
        Producto objP = new Producto();
        try{
        objP.setNom(frmP.getTxtNom().getText());
        objP.setPrecio(Double.parseDouble(frmP.getTxtPre().getText()));
        objP.setCant(Integer.parseInt(frmP.getTxtCant().getText()));
        frmP.getTxtCod().setText(objP.getCod());
        /*ConexionArch con= new ConexionArch();
        con.EscribeDatos(objP.datosA());*/
        listaP.getlistaP().add(objP);
        agregarProductos(objP, frmP.getTblDatos());
        JOptionPane.showMessageDialog(frmP, objP.toString()+
                                      "\nSub Total: " + objP.valorPago()+
                                      "\nIVA: "+ objP.IVA());
        prodBD.setObjP(objP); //agregar al objeto DAO
        //JOptionPane.showMessageDialog(frmP,prodBD.insertar());
        JOptionPane.showMessageDialog(frmP,prodBD.insertar2());
        }
        catch(NumberFormatException ex){
            String []dato=ex.getMessage().split(":");
            JOptionPane.showMessageDialog(frmP,"Error en dato numérico: "+dato[1]);
        //} catch (IOException ex) {
            JOptionPane.showMessageDialog(frmP, "Error de escritura en archivo");
        }
    }
    
    if (e.getSource().equals(frmP.getBtnActualiza())){
        enviarDatosDAO(prodBD, frmP.getTblDatos());
        JOptionPane.showMessageDialog(frmP,prodBD.actualizar());
    }
    if (e.getSource().equals(frmP.getBtnEliminar())){
        JTable tabla = frmP.getTblDatos();
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        enviarDatosDAO(prodBD, tabla);
        JOptionPane.showMessageDialog(frmP, prodBD.eliminar());
        plantilla.removeRow(tabla.getSelectedRow());
    }
    if (e.getSource().equals(frmP.getBtnPdf())){
        ArchPdf aPdf = new ArchPdf();
        enviarDatosDAO(prodBD, frmP.getTblDatos());
        aPdf.crear_PDF(prodBD.getObjP());  
    }
    }
    public void agregarProductos(Producto prod, JTable tabla){
        Object datos[]= {prod.getCod(), prod.getNom(), prod.getPrecio(),
                         prod.getCant(), prod.valorPago()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    public void enviarDatosDAO(ProductoDAO objP, JTable tabla){
        int fila=tabla.getSelectedRow();
        objP.setObjP(new Producto(tabla.getValueAt(fila, 0).toString(),
                                  tabla.getValueAt(fila, 1).toString(),
                                  Double.parseDouble(tabla.getValueAt(fila, 2).toString()),
                                  Integer.parseInt(tabla.getValueAt(fila, 3).toString())));
    }
}
