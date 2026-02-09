package control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

public class Controlador implements ActionListener{
    
    MDI frmM;
    FrmBebida frmBeb;
    FrmRegistro frmReg;
    FrmConsultarU frmCon;
    FrmInventario frmInv;
    ListaUsuario listU;
    ListaBebidas listBeb;
    
    //constructor
    
    public Controlador() {
        
        this.frmM = new MDI();
        this.frmBeb = new FrmBebida();
        this.frmReg = new FrmRegistro();
        this.frmCon = new FrmConsultarU();
        this.frmInv = new FrmInventario();
        this.listU = new ListaUsuario();
        this.listBeb = new ListaBebidas(); 
    }
    
    //

    public void iniciar(){
        frmM.getBtnPersona().addActionListener(this);
        frmM.getBtnBebida().addActionListener(this);
        frmM.getBtnConsultar().addActionListener(this);
        frmM.getBtnInventario().addActionListener(this);
        frmM.getLblFondo().setIcon(new ImageIcon("src/img/botello.png"));
        frmM.getLblFondo2().setIcon(new ImageIcon("src/img/Logo.png"));
        frmM.getLblFondo3().setIcon(new ImageIcon("src/img/botello.png"));
        frmM.getLblFondo4().setIcon(new ImageIcon("src/img/licores.jpg"));
        
        frmReg.getBtnRegistrar().addActionListener(this);
        frmReg.getCmbUsuario().addActionListener(this);
        frmReg.getJpnAdmin().setVisible(false);
        
        frmBeb.getCmbCervezas().addActionListener(this);
        frmBeb.getCmbLicores().addActionListener(this);
        frmBeb.getCmbSnacks().addActionListener(this);
        frmBeb.getBtnAddCerveza().addActionListener(this);
        frmBeb.getBtnAddLicor().addActionListener(this);
        frmBeb.getBtnAddSnack().addActionListener(this);
        frmBeb.getBtnPDF().addActionListener(this);
        
        frmCon.getCmbTipoPers().addActionListener(this);
        
        frmInv.getBtnVentas().addActionListener(this);
        
        frmM.setLocationRelativeTo(null);//centra la ventana
        frmM.setVisible(true);   
    }        
    boolean reg = false;

    @Override
    public void actionPerformed(ActionEvent e) {  
        
        Formulario objF = new Formulario();
        //boton persona
        if(e.getSource()==frmM.getBtnPersona()){
            frmM.getEscritorio().add(frmReg);
            frmReg.setVisible(true);
        }
        //boton consulta
        if(e.getSource().equals(frmM.getBtnConsultar())){  
            int i=0;
            frmM.getEscritorio().add(frmCon);
            frmCon.setVisible(true);
            if(reg==true){
               agregarUsuarios(listU.getListaF().get(i),frmCon.getTblDatos());
               i++;
               reg = false;
            }
        }
        //boton bebida
        if(e.getSource()==frmM.getBtnBebida()){
            frmM.getEscritorio().add(frmBeb);
            frmBeb.setVisible(true);
        }
        //boton inventario
        if(e.getSource()==frmM.getBtnInventario()){
            frmM.getEscritorio().add(frmInv);
            frmInv.setVisible(true);
        }
        //combo button
        if(e.getSource().equals(frmReg.getCmbUsuario())){
        switch(frmReg.getCmbUsuario().getSelectedIndex()){
            case 0:
                frmReg.getJpnAdmin().setVisible(false);
            break;
            case 1:
                frmReg.getJpnAdmin().setVisible(true);
            break;
            }       
        }
        //boton registrar panel persona
        try{
            ConexionArch con = new ConexionArch();
        if(e.getSource() == frmReg.getBtnRegistrar()){
            //tipo de persona
            switch(frmReg.getCmbUsuario().getSelectedIndex()){
            //cliente
            case 0:
            Cliente objC = new Cliente();
                objC.setNombreP(frmReg.getTxtNom().getText());
                objC.setIdP(frmReg.getTxtId().getText());
                //fecha
                Calendar hb = frmReg.getFechNac().getCalendar();
                objC.setfNac(new Fecha(hb.get(Calendar.DAY_OF_MONTH),
                                   hb.get(Calendar.MONTH)+1,
                                   hb.get(Calendar.YEAR)));
                objF.setObjP(objC);
                listU.getListaF().add(objF);
                int cod = +(int)(Math.random()*999+100);
                String numF = "FMR-"+cod;
                con.EscribeDatos(numF+";"+"Cliente"+";"+objC.datosCliente(), "Clientes.txt");
                JOptionPane.showMessageDialog(this.frmReg, "Datos registrados" + objC.toString(), "Mensaje", 1);
                break;
            //admin
            case 1:
            Administrador objA = new Administrador();
                objA.setNombreP(frmReg.getTxtNom().getText());
                objA.setIdP(frmReg.getTxtId().getText());
                //fecha
                Calendar hb2 = frmReg.getFechNac().getCalendar();
                objA.setfNac(new Fecha(hb2.get(Calendar.DAY_OF_MONTH),
                                   hb2.get(Calendar.MONTH)+1,
                                   hb2.get(Calendar.YEAR)));
                objA.setCodigo(Integer.parseInt(frmReg.getTxtCod().getText()));
                objF.setObjP(objA);
                listU.getListaF().add(objF);
                int cod2 = +(int)(Math.random()*999+100);
                String numF2 = "FMR-"+cod2;
                con.EscribeDatos(numF2+";"+"Administrador"+";"+objA.datosAdmin(), "Admin.txt");
                JOptionPane.showMessageDialog(this.frmReg, "Datos registrados" + objA.toString(), "Mensaje", 1);
            break;
            }
            frmReg.getTxtNom().setText("");
            frmReg.getTxtId().setText("");
            frmReg.getTxtCod().setText("");
            reg = true;
        }
        }catch(NumberFormatException a){
            String [] m =a.getMessage().split(":");
            JOptionPane.showMessageDialog(frmM,m[1]+"Error en dato numérico: ");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frmM,"Error al registrar datos");
        }
        //imagenes licores
        if(e.getSource().equals(frmBeb.getCmbCervezas())){
        //Cervezas
        switch(frmBeb.getCmbCervezas().getSelectedIndex()){
            case 1:
                frmBeb.getLblImgCerv().setIcon(new ImageIcon("src/img/poker.png"));
                frmBeb.getLblPrecioCerv().setText("$3500");
            break;
            case 2:
                frmBeb.getLblImgCerv().setIcon(new ImageIcon("src/img/clubco.png"));
                frmBeb.getLblPrecioCerv().setText("$5000");
            break;
            case 3:
                frmBeb.getLblImgCerv().setIcon(new ImageIcon("src/img/corona.png"));
                frmBeb.getLblPrecioCerv().setText("$6000");
            break;
            case 4:
                frmBeb.getLblImgCerv().setIcon(new ImageIcon("src/img/heineken.png"));
                frmBeb.getLblPrecioCerv().setText("$4000");
            break;
            case 5:
                frmBeb.getLblImgCerv().setIcon(new ImageIcon("src/img/agua.png"));
                frmBeb.getLblPrecioCerv().setText("$2000");
            break;
            }
        }
        if(e.getSource().equals(frmBeb.getCmbLicores())){
        //licores
        switch(frmBeb.getCmbLicores().getSelectedIndex()){
            case 1:
                frmBeb.getLblImgLicores().setIcon(new ImageIcon("src/img/aguardiente.png"));
                frmBeb.getLblPrecioLicores().setText("$45000");
            break;
            case 2:
                frmBeb.getLblImgLicores().setIcon(new ImageIcon("src/img/ron.png"));
                frmBeb.getLblPrecioLicores().setText("$55000");
            break;
            case 3:
                frmBeb.getLblImgLicores().setIcon(new ImageIcon("src/img/whiskey.png"));
                frmBeb.getLblPrecioLicores().setText("$95000");
            break;
            case 4:
                frmBeb.getLblImgLicores().setIcon(new ImageIcon("src/img/vino.png"));
                frmBeb.getLblPrecioLicores().setText("$30000");
            break;
            }
        }
         if(e.getSource().equals(frmBeb.getCmbSnacks())){
        //snacks
        switch(frmBeb.getCmbSnacks().getSelectedIndex()){
            case 1:
                frmBeb.getLblImgSnacks().setIcon(new ImageIcon("src/img/todorico.jpg"));
                frmBeb.getLblPrecioSnacks().setText("$5000");
            break;
            case 2:
                frmBeb.getLblImgSnacks().setIcon(new ImageIcon("src/img/mani.png"));
                frmBeb.getLblPrecioSnacks().setText("$2000");
            break;
            case 3:
                frmBeb.getLblImgSnacks().setIcon(new ImageIcon("src/img/papas.png"));
                frmBeb.getLblPrecioSnacks().setText("$3500");
            break;
            case 4:
                frmBeb.getLblImgSnacks().setIcon(new ImageIcon("src/img/gomas.png"));
                frmBeb.getLblPrecioSnacks().setText("$2500");
            break;
            }
         }
        //boton registrar bebidas
        if (e.getSource().equals(frmBeb.getBtnAddCerveza())){
            ConexionArch conex = new ConexionArch();
            Bebidas bebs = new Bebidas();
            //cervezas
            try{
            switch(frmBeb.getCmbCervezas().getSelectedIndex()){
            case 0:
                  JOptionPane.showMessageDialog(frmBeb,"Error. No se ha registrado ningún producto");
            break;
            case 1:
                bebs.setNomProd("Poker ");
                bebs.setPrecio(3500);
                bebs.setCant((int)frmBeb.getSpnCervezas().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(this.frmBeb,"Añadido al Carrito");
            break;
            case 2:
                bebs.setNomProd("Club Colombia ");
                bebs.setPrecio(5000);
                bebs.setCant((int)frmBeb.getSpnCervezas().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 3:
                bebs.setNomProd("Corona ");
                bebs.setPrecio(6000);
                bebs.setCant((int)frmBeb.getSpnCervezas().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 4:
                bebs.setNomProd("Heineken ");
                bebs.setPrecio(4000);
                bebs.setCant((int)frmBeb.getSpnCervezas().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 5:
                bebs.setNomProd("Botella de Agua ");
                bebs.setPrecio(2000);
                bebs.setCant((int)frmBeb.getSpnCervezas().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            }
            reg = true;
        }catch (IOException ex) {
             JOptionPane.showMessageDialog(frmBeb,"Error al añadir producto");
        }
        }
        if (e.getSource().equals(frmBeb.getBtnAddLicor())){
            ConexionArch conex = new ConexionArch();
            Bebidas bebs = new Bebidas();
            //licores
            try{
            switch(frmBeb.getCmbLicores().getSelectedIndex()){
            case 0:
                  JOptionPane.showMessageDialog(frmBeb,"Error. No se ha registrado ningún producto");
            break;   
            case 1:
                bebs.setNomProd("Aguardiente ");
                bebs.setPrecio(45000);
                bebs.setCant((int)frmBeb.getSpnLicores().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 2:
                bebs.setNomProd("Ron ");
                bebs.setPrecio(55000);
                bebs.setCant((int)frmBeb.getSpnLicores().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 3:
                bebs.setNomProd("Whiskey ");
                bebs.setPrecio(95000);
                bebs.setCant((int)frmBeb.getSpnLicores().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 4:
                bebs.setNomProd("Vino ");
                bebs.setPrecio(30000);
                bebs.setCant((int)frmBeb.getSpnLicores().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            }
            reg = true;
        }catch (IOException ex) {
          JOptionPane.showMessageDialog(frmBeb,"Error al añadir producto");
        }
        }
        if (e.getSource().equals(frmBeb.getBtnAddSnack())){
            ConexionArch conex = new ConexionArch();
            Bebidas bebs = new Bebidas();
            //snacks
            try{
            switch(frmBeb.getCmbSnacks().getSelectedIndex()){
            case 0:
                  JOptionPane.showMessageDialog(frmBeb,"Error. No se ha registrado ningún producto");
            break;
            case 1:
                bebs.setNomProd("Todo Rico ");
                bebs.setPrecio(5000);
                bebs.setCant((int)frmBeb.getSpnSnacks().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 2:
                bebs.setNomProd("Maní ");
                bebs.setPrecio(2000);
                bebs.setCant((int)frmBeb.getSpnSnacks().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 3:
                bebs.setNomProd("Papas ");
                bebs.setPrecio(3500);
                bebs.setCant((int)frmBeb.getSpnSnacks().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            case 4:
                bebs.setNomProd("Gomitas ");
                bebs.setPrecio(2500);
                bebs.setCant((int)frmBeb.getSpnSnacks().getValue());
                listBeb.getlistaBeb().add(bebs);
                conex.EscribeDatos(bebs.datosA(), "Productos.txt");
                JOptionPane.showMessageDialog(frmBeb,"Añadido al Carrito");
            break;
            }
            reg = true;
        }catch (IOException ex) {
          JOptionPane.showMessageDialog(frmBeb,"Error al añadir producto");
        }
        }
        //boton pdf panel bebidas
        /*if(e.getSource().equals(frmBeb.getBtnPDF())){
            ArchPdf aPdf= new ArchPdf();
            enviarDatosDAO(prodBD, frmP.getTblDatos());
            aPdf.crear_PDF(prodBD.getObjP());
        }*/
        /*if (e.getSource().equals(frmBeb.getBtnPDF())){
            ArchPdf aPDF = new ArchPdf();
            if(listU != null || listBeb != null)
            {
                aPDF.crear_PDF(listU,listBeb);
            }
            else
            {
                JOptionPane.showMessageDialog(frmBeb,"No se ha registrado ninguna persona ni añadido ningún producto");
            }
        }*/
        //Opción cliente o admin en la tabla consulta
        if(e.getSource().equals(frmCon.getCmbTipoPers())){
            limpiarTabla();
            try{
                ConexionArch cx = new ConexionArch();
                switch(frmCon.getCmbTipoPers().getSelectedIndex()){
                    case 0:
                        Cliente cli = new Cliente();
                        
                        String [] strUsu = cx.leerDatos("Clientes.txt").split("\n");
                        for(String cliente: strUsu){
                        
                        Object Usu[]=cliente.split(";");
    
                        objF.setNumF(Usu[0].toString());
                        cli.setNombreP(Usu[2].toString());
                        cli.setIdP(Usu[3].toString());
                        objF.setObjP(cli);
                        
                        agregarUsuarios(objF, frmCon.getTblDatos());
                        }
                    break;
                    case 1:
                        Administrador ad = new Administrador();
                        
                        String [] strAdm = cx.leerDatos("Admin.txt").split("\n");
                        for(String administrador: strAdm){
                      
                        Object Adm[] = administrador.split(";");                  
                        objF.setNumF(Adm[0].toString());
                        ad.setNombreP(Adm[2].toString());
                        ad.setIdP(Adm[3].toString());
                        objF.setObjP(ad);
                        
                        agregarUsuarios(objF, frmCon.getTblDatos());
                        }
                    break;
                }           
            }catch (IOException ex) {
                JOptionPane.showMessageDialog(frmCon, "Error de Entrada y Salida del Archivo");
            } 
        }
        
        //agregar productos en la tabla inventario
        if(e.getSource().equals(frmInv.getBtnVentas())){
            limpiarTabla();
            try {
            ConexionArch conex = new ConexionArch();
            
            String[] productos=conex.leerDatos("Productos.txt").split("\n");
            for (String producto : productos) {
                Object[] prod=producto.split(";");
                Bebidas objB=new Bebidas(prod[0].toString(), Integer.parseInt((String)prod[1]), Integer.parseInt((String)prod[2]));
                
                agregarBebidas(objB, frmInv.getTblDatosInventario());
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frmInv, "Error de Entrada y Salida del Archivo");
        }
        }
} 
    //metodo agregar usuarios
    public void agregarUsuarios(Formulario frmF, JTable tablaU){    
        String tipo = "";
        if(frmF.getObjP() instanceof Cliente)
           tipo = "Cliente";
        if(frmF.getObjP() instanceof Administrador)
           tipo = "Administrador";
        
        Object datos[]={frmF.getNumF(), tipo,
                        frmF.getObjP().getNombreP(),
                        frmF.getObjP().getIdP(),
                        frmF.getObjP().edadP()};
        DefaultTableModel plantilla = (DefaultTableModel) tablaU.getModel();
        plantilla.addRow(datos);
    }
    //metodo agregar bebidas
    public void agregarBebidas(Bebidas bb, JTable tablaB){
        
        Object datos[]={bb.getNomProd(), 
                        bb.getPrecio(),
                        bb.getCant()};
        DefaultTableModel plantilla = (DefaultTableModel) tablaB.getModel();
        plantilla.addRow(datos);
    }
    
    public void limpiarTabla(){
       for(int i = (frmCon.getTblDatos().getRowCount())-1; i>=0; i--){
           ((DefaultTableModel)frmCon.getTblDatos().getModel()).removeRow(i);
       }
    } 
}