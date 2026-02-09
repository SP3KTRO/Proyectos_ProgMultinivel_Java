package control;

/**
 * Es una clase que permite controlar todas las 
 * acciones de que comunican el código con la interfaz
 * @author Daniel Callejas y Stiven Velazquez
 */

import com.google.zxing.WriterException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

public class ControladorBD implements ActionListener{
    
    private MDI frmM;
    private FrmBebida frmB;
    private FrmConsultarU frmConP;
    private FrmConsultarB frmConB;
    private FrmRegistro frmReg;
    private ListaUsuario listU;
    private ListaBebidas listProd;
    
     /**
     *Constructor paramétrico permite crear una instancia
     * de de las demás clases e interfaces
     * @param frmM Interfaz del menu principal
     * @param frmB Interfaz del menu de seleccion de productos
     * @param frmConP Interfaz en donde se encuentra la tabla para consultar personas
     * @param frmConB Interfaz en donde se encuentra la tabla para consultar productos
     * @param frmReg Interfaz del formulario para regristrar persona
     * @param listU Arraylist de los usuarios
     * @param listProd  Arraylist de los productos
     */
    
    public ControladorBD(MDI frmM, FrmBebida frmB, FrmConsultarU frmConP, FrmConsultarB frmConB, FrmRegistro frmReg, ListaUsuario listU, ListaBebidas listProd) {
        this.frmM = frmM;
        this.frmB = frmB;
        this.frmConP = frmConP;
        this.frmConB = frmConB;
        this.frmReg = frmReg;
        this.listU = listU;
        this.listProd = listProd;
    }
    
    public ControladorBD(){
        this.frmM = new MDI();
        this.frmB = new FrmBebida();
        this.frmConP = new FrmConsultarU();
        this.frmConB = new FrmConsultarB();
        this.frmReg = new FrmRegistro();
        this.listU = new ListaUsuario();
        this.listProd = new ListaBebidas();
    }

    public MDI getFrmM() {
        return frmM;
    }

    public void setFrmM(MDI frmM) {
        this.frmM = frmM;
    }

    public FrmBebida getFrmB() {
        return frmB;
    }

    public void setFrmB(FrmBebida frmB) {
        this.frmB = frmB;
    }

    public FrmConsultarU getFrmConP() {
        return frmConP;
    }

    public void setFrmConP(FrmConsultarU frmConP) {
        this.frmConP = frmConP;
    }

    public FrmConsultarB getFrmConB() {
        return frmConB;
    }

    public void setFrmConB(FrmConsultarB frmConB) {
        this.frmConB = frmConB;
    }

    public FrmRegistro getFrmReg() {
        return frmReg;
    }

    public void setFrmReg(FrmRegistro frmReg) {
        this.frmReg = frmReg;
    }

    public ListaUsuario getListU() {
        return listU;
    }

    public void setListU(ListaUsuario listU) {
        this.listU = listU;
    }

    public ListaBebidas getListProd() {
        return listProd;
    }

    public void setListProd(ListaBebidas listProd) {
        this.listProd = listProd;
    } 
    
    /**
     * Metodo que inicializa los distintos componentes para su ejecución
     */
    public void iniciar(){
        
        frmM.getBtnBebida().addActionListener(this);
        frmM.getBtnPersona().addActionListener(this);
        frmM.getBtnConsultarPer().addActionListener(this);
        frmM.getBtnConsultarBeb().addActionListener(this);
        
        frmB.getCmbCervezas().addActionListener(this);
        frmB.getCmbLicores().addActionListener(this);
        frmB.getCmbSnacks().addActionListener(this);
        frmB.getBtnAddCerveza().addActionListener(this);
        frmB.getBtnAddLicor().addActionListener(this);
        frmB.getBtnAddSnack().addActionListener(this);
        frmB.getBtnPDF().addActionListener(this);
        
        frmReg.getBtnRegistrar().addActionListener(this);
        frmReg.getCmbUsuario().addActionListener(this);
        frmReg.getJpnAdmin().setVisible(false);

        frmConP.getCmbTipoPers().addActionListener(this);
        frmConP.getBtnBD().addActionListener(this);
        frmConP.getBtnActualizar().addActionListener(this);
        frmConP.getBtnEliminar().addActionListener(this);
        frmConP.getBtnActualizar().setEnabled(false);
        frmConP.getBtnEliminar().setEnabled(false);
        
        frmConB.getBtnBase().addActionListener(this);
        frmConB.getBtnActualizar().addActionListener(this);
        frmConB.getBtnEliminar().addActionListener(this);
        frmConB.getBtnActualizar().setEnabled(false);
        frmConB.getBtnEliminar().setEnabled(false);
        
        frmM.setLocationRelativeTo(null);
        frmM.setVisible(true);
    }
     /**
     * Metodo que genera la acción principal entre los componentes y la vista
     * @param e 
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        
        ConexionBD cx = new ConexionBD();
        BebidasDAO prodDB = new BebidasDAO();
        PersonaDAO perDB = new PersonaDAO();
        Bebidas bebs = new Bebidas();
        Formulario objF = new Formulario();
        
            /**
             * Botón bebida de la interfaz del menu principal
             */
            if(e.getSource()==frmM.getBtnBebida()){
                frmM.getEscritorio().add(frmB);
                frmB.setVisible(true);
            }
            
            /**
             * Botón Registrar de la interfaz del menu principal
             */
            if(e.getSource()==frmM.getBtnPersona()){
                frmM.getEscritorio().add(frmReg);
                frmReg.setVisible(true);
            }
            
            /**
             * Botón Consultar persona de la interfaz del menu principal
             */
            if(e.getSource().equals(frmM.getBtnConsultarPer())){
                frmM.getEscritorio().add(frmConP);     
                frmConP.setVisible(true);
            }
            
            /**
             * Botón Consultar bebidas y productos de la interfaz del menu principal
             */
            if(e.getSource().equals(frmM.getBtnConsultarBeb())){
                frmM.getEscritorio().add(frmConB);     
                frmConB.setVisible(true);
            }
            
            /**
             * Combo Box de la interfaz de registro personas
             */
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
            
            /**
             * Condicional para insertar imagenes de los productos en la interfaz del menu de seleccion de productos
             */
            if(e.getSource().equals(frmB.getCmbCervezas())){
            /**
             * Añadiendo las imagenes de Cervezas
             */
            switch(frmB.getCmbCervezas().getSelectedIndex()){
            case 1:
                frmB.getLblImgCerv().setIcon(new ImageIcon("src/img/poker.png"));
                frmB.getLblPrecioCerv().setText("$3500");
            break;
            case 2:
                frmB.getLblImgCerv().setIcon(new ImageIcon("src/img/clubco.png"));
                frmB.getLblPrecioCerv().setText("$5000");
            break;
            case 3:
                frmB.getLblImgCerv().setIcon(new ImageIcon("src/img/corona.png"));
                frmB.getLblPrecioCerv().setText("$6000");
            break;
            case 4:
                frmB.getLblImgCerv().setIcon(new ImageIcon("src/img/heineken.png"));
                frmB.getLblPrecioCerv().setText("$4000");
            break;
            case 5:
                frmB.getLblImgCerv().setIcon(new ImageIcon("src/img/agua.png"));
                frmB.getLblPrecioCerv().setText("$2000");
            break;
                }
            }
            if(e.getSource().equals(frmB.getCmbLicores())){
            /**
             * Añadiendo las imagenes de Licores
             */
            switch(frmB.getCmbLicores().getSelectedIndex()){
            case 1:
                frmB.getLblImgLicores().setIcon(new ImageIcon("src/img/aguardiente.png"));
                frmB.getLblPrecioLicores().setText("$45000");
            break;
            case 2:
                frmB.getLblImgLicores().setIcon(new ImageIcon("src/img/ron.png"));
                frmB.getLblPrecioLicores().setText("$55000");
            break;
            case 3:
                frmB.getLblImgLicores().setIcon(new ImageIcon("src/img/whiskey.png"));
                frmB.getLblPrecioLicores().setText("$95000");
            break;
            case 4:
                frmB.getLblImgLicores().setIcon(new ImageIcon("src/img/vino.png"));
                frmB.getLblPrecioLicores().setText("$30000");
            break;
                }
            }
            if(e.getSource().equals(frmB.getCmbSnacks())){
            /**
             * Añadiendo las imagenes de Snacks
             */
            switch(frmB.getCmbSnacks().getSelectedIndex()){
            case 1:
                frmB.getLblImgSnacks().setIcon(new ImageIcon("src/img/todorico.jpg"));
                frmB.getLblPrecioSnacks().setText("$5000");
            break;
            case 2:
                frmB.getLblImgSnacks().setIcon(new ImageIcon("src/img/mani.png"));
                frmB.getLblPrecioSnacks().setText("$2000");
            break;
            case 3:
                frmB.getLblImgSnacks().setIcon(new ImageIcon("src/img/papas.png"));
                frmB.getLblPrecioSnacks().setText("$3500");
            break;
            case 4:
                frmB.getLblImgSnacks().setIcon(new ImageIcon("src/img/gomas.png"));
                frmB.getLblPrecioSnacks().setText("$2500");
            break;
                }
            }
            
            /**
             * Boton que genera la acción de registrar los datos de la persona
             */
            if(e.getSource().equals(frmReg.getBtnRegistrar())){
            
            try{
                ConexionArch con = new ConexionArch();
                /**
                 * Selecciona el tipo de persona
                 */
                switch(frmReg.getCmbUsuario().getSelectedIndex()){
                    /**
                     * En el caso 0 se instancia el tipo de persona como Cliente
                     */
                    case 0:
                    Cliente objC = new Cliente();
                    objC.setNombreP(frmReg.getTxtNom().getText());
                    objC.setIdP(frmReg.getTxtId().getText());
                    //Fecha
                    Calendar hb = frmReg.getFechNac().getCalendar();
                    objC.setfNac(new Fecha(hb.get(Calendar.DAY_OF_MONTH),
                                           hb.get(Calendar.MONTH)+1,
                                           hb.get(Calendar.YEAR)));
                    objF.setObjP(objC);
                    listU.getListaF().add(objF);
                    perDB.setObjCli((Cliente) objF.getObjP());
                    JOptionPane.showMessageDialog(frmReg, perDB.insertarCli());
                    
                    con.EscribeDatos(objF.getNumF()+ ";" + objC.datosCliente(), "Clientes.txt");
                    JOptionPane.showMessageDialog(this.frmReg, "Datos registrados" + objC.toString(), "Mensaje", 1);
                    break;
                    /**
                     * En el caso 1 se instancia el tipo de persona como Administrador
                     */
                    case 1:
                    Administrador objA = new Administrador();
                    objA.setNombreP(frmReg.getTxtNom().getText());
                    objA.setIdP(frmReg.getTxtId().getText());
                    objA.setCodigo(Integer.parseInt(frmReg.getTxtCod().getText()));
                    /**
                     * Uso del componente Jcalendar para registar la fecha de nacimiento
                     */
                    Calendar hb2 = frmReg.getFechNac().getCalendar();
                    objA.setfNac(new Fecha(hb2.get(Calendar.DAY_OF_MONTH),
                                           hb2.get(Calendar.MONTH)+1,
                                           hb2.get(Calendar.YEAR)));
                    
                    objF.setObjP(objA);
                    listU.getListaF().add(objF);
                    perDB.setObjAdm((Administrador) objF.getObjP());
                    JOptionPane.showMessageDialog(frmReg, perDB.insertarAdm());
                    
                    con.EscribeDatos(objF.getNumF()+ ";" + objA.datosAdmin(), "Admin.txt");
                    JOptionPane.showMessageDialog(this.frmReg, "Datos registrados" + objA.toString(), "Mensaje", 1);
                    break;
                }
                agregarUsuarios(objF, frmConP.getTblDatosPer());
                frmReg.getTxtNom().setText("");
                frmReg.getTxtId().setText("");
                frmReg.getTxtCod().setText("");
            
            }catch(NumberFormatException a){
            String [] m =a.getMessage().split(":");
            JOptionPane.showMessageDialog(frmReg, m[1]+"Error en dato numérico: ");
            } catch (IOException ex) {
            JOptionPane.showMessageDialog(frmReg,"Error al registrar datos");
            }
            }
            /**
             * Boton que genera la acción de registrar los productos
             */
            if (e.getSource().equals(frmB.getBtnAddCerveza())){
            try{
            /**
             * Boton que registra las cervezas
             */
            switch (frmB.getCmbCervezas().getSelectedIndex()) {
                case 0:
                    JOptionPane.showMessageDialog(frmB,"Error. No se ha registrado ningún producto");
                    break;
                case 1:
                    bebs.setNomProd("Poker ");
                    bebs.setPrecio(3500);
                    bebs.setCant((int)frmB.getSpnCervezas().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 2:
                    bebs.setNomProd("Club Colombia ");
                    bebs.setPrecio(5000);
                    bebs.setCant((int)frmB.getSpnCervezas().getValue());

                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 3:
                    bebs.setNomProd("Corona ");
                    bebs.setPrecio(6000);
                    bebs.setCant((int)frmB.getSpnCervezas().getValue());
                    prodDB.setObjB(bebs);
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 4:
                    bebs.setNomProd("Heineken ");
                    bebs.setPrecio(4000);
                    bebs.setCant((int)frmB.getSpnCervezas().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 5:
                    bebs.setNomProd("Botella de Agua ");
                    bebs.setPrecio(2000);
                    bebs.setCant((int)frmB.getSpnCervezas().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
            }
        }catch(NumberFormatException a){
            String [] m =a.getMessage().split(":");
            JOptionPane.showMessageDialog(frmReg, m[1]+"Error en dato numérico: ");
        }
        }
        if (e.getSource().equals(frmB.getBtnAddLicor())){
        try{
            /**
             * Boton que registra los licores
             */
            switch (frmB.getCmbLicores().getSelectedIndex()) {
                case 0:
                    JOptionPane.showMessageDialog(frmB,"Error. No se ha registrado ningún producto");
                    break;
                case 1:
                    bebs.setNomProd("Aguardiente ");
                    bebs.setPrecio(45000);
                    bebs.setCant((int)frmB.getSpnLicores().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 2:
                    bebs.setNomProd("Ron ");
                    bebs.setPrecio(55000);
                    bebs.setCant((int)frmB.getSpnLicores().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 3:
                    bebs.setNomProd("Whiskey ");
                    bebs.setPrecio(95000);
                    bebs.setCant((int)frmB.getSpnLicores().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 4:
                    bebs.setNomProd("Vino ");
                    bebs.setPrecio(30000);
                    bebs.setCant((int)frmB.getSpnLicores().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
            }
        }catch(NumberFormatException a){
            String [] m =a.getMessage().split(":");
            JOptionPane.showMessageDialog(frmReg, m[1]+"Error en dato numérico: ");
        }
        }
        if (e.getSource().equals(frmB.getBtnAddSnack())){
        try{
            /**
             * Boton que registra los snacks
             */
            switch (frmB.getCmbSnacks().getSelectedIndex()) {
                case 0:
                    JOptionPane.showMessageDialog(frmB,"Error. No se ha registrado ningún producto");
                    break;
                case 1:
                    bebs.setNomProd("Todo Rico ");
                    bebs.setPrecio(5000);
                    bebs.setCant((int)frmB.getSpnSnacks().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 2:
                    bebs.setNomProd("Mani ");
                    bebs.setPrecio(2000);
                    bebs.setCant((int)frmB.getSpnSnacks().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 3:
                    bebs.setNomProd("Papas ");
                    bebs.setPrecio(3500);
                    bebs.setCant((int)frmB.getSpnSnacks().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
                case 4:
                    bebs.setNomProd("Gomitas ");
                    bebs.setPrecio(2500);
                    bebs.setCant((int)frmB.getSpnSnacks().getValue());
                    
                    listProd.getlistaBeb().add(bebs);
                    prodDB.setObjB(bebs);
                    JOptionPane.showMessageDialog(frmB, prodDB.insertarProd());
                    agregarDatosB(bebs, frmConB.getTblDatosBeb());
                    break;
            }
        }catch(NumberFormatException a){
        String [] m =a.getMessage().split(":");
        JOptionPane.showMessageDialog(frmReg, m[1]+"Error en dato numérico: ");
        }
        }
            /**
             * Boton que genera el PDF y los datos de la factura
             */
            if (e.getSource().equals(frmB.getBtnPDF())){
            ArchPdf aPDF = new ArchPdf();
            if(listU != null || listProd != null)
            {
                try {
                    aPDF.crear_PDF(listU,listProd);
                } catch (WriterException ex) {
                    Logger.getLogger(ControladorBD.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            else
            {
                JOptionPane.showMessageDialog(frmB,"No se ha registrado ninguna persona ni añadido ningún producto");
            }
            }
            /**
             * Boton que genera la consulta de productos desde la base de datos
             */
            if(e.getSource()==frmConB.getBtnBase()){
                frmConB.getTblDatosBeb().setModel(prodDB.consultarProd());
                frmConB.getBtnActualizar().setEnabled(true);
                frmConB.getBtnEliminar().setEnabled(true);
            }
            /**
             * Boton que genera la consulta de personas en la base de datos
             */
            if (e.getSource().equals(frmConP.getBtnBD())){
            /**
             * Tipo de persona
             */
                switch(frmConP.getCmbTipoPers().getSelectedIndex()){
                    case 0:
                        /**
                         * Persona tipo cliente
                         */
                        frmConP.getTblDatosPer().setModel(perDB.consultarCli());
                    break;
                    case 1:
                        /**
                         * Persona tipo Administrador
                         */
                        frmConP.getTblDatosPer().setModel(perDB.consultarAdm());
                    break;
                }
                frmConP.getBtnActualizar().setEnabled(true);
                frmConP.getBtnEliminar().setEnabled(true);
            }
            /**
             * Boton que actualiza la tabla y la base de datos de los productos
             */
            if(e.getSource()==frmConB.getBtnActualizar()){
                enviarBebidaDAO(prodDB, frmConB.getTblDatosBeb());
                JOptionPane.showMessageDialog(frmConB, prodDB.actualizarProd());
            }
            /**
             * Boton que actualiza la tabla y la base de datos de las personas
             */
            if (e.getSource().equals(frmConP.getBtnActualizar())){
            switch(frmConP.getCmbTipoPers().getSelectedIndex()){
                //cliente
                    case 0:
                        enviarClienteDAO(perDB, frmConP.getTblDatosPer());
                        JOptionPane.showMessageDialog(frmConP, perDB.actualizarCli());
                    break;
                    //administrador
                    case 1:
                        enviarAdminDAO(perDB, frmConP.getTblDatosPer());
                        JOptionPane.showMessageDialog(frmConP, perDB.actualizarAdm());
                    break;
                }  
            }
            /**
             * Boton que elimina los datos de la tabla y la base de datos de los productos
             */
            if (e.getSource().equals(frmConB.getBtnEliminar())){
                JTable tabla = frmConB.getTblDatosBeb();
                DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
                enviarBebidaDAO(prodDB, tabla);
                JOptionPane.showMessageDialog(frmConB, prodDB.eliminarProd());
                plantilla.removeRow(tabla.getSelectedRow());
            }
            /**
             * Boton que elimina los datos de la tabla y la base de datos de las personas
             */
            if (e.getSource().equals(frmConP.getBtnEliminar())){
                JTable tabla = frmConP.getTblDatosPer();
                DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
            switch(frmConP.getCmbTipoPers().getSelectedIndex()){
                    //cliente
                    case 0:
                        enviarClienteDAO(perDB, tabla);
                        JOptionPane.showMessageDialog(frmConP, perDB.eliminarCli());
                        plantilla.removeRow(tabla.getSelectedRow());
                    break;
                    //administrador
                    case 1:
                        enviarAdminDAO(perDB, tabla);
                        JOptionPane.showMessageDialog(frmConP, perDB.eliminarAdm());
                        plantilla.removeRow(tabla.getSelectedRow());
                    break;
                }
            }
}
    /**
     * Metodo para agregar los datos del usuario
     * @param frmF
     * @param tablaU 
     */
    public void agregarUsuarios(Formulario frmF, JTable tablaU){    
        Object datos[]={frmF.getNumF(),
                        frmF.getObjP().getNombreP(),
                        frmF.getObjP().getIdP(),
                        frmF.getObjP().edadP()};
        DefaultTableModel plantilla = (DefaultTableModel) tablaU.getModel();
        plantilla.addRow(datos);
    } 
    /**
     * Metodo para agregar los datos de producto
     * @param f
     * @param tabla 
     */
    public void agregarDatosB(Bebidas f, JTable tabla){   
        Object datos[]= {f.getNomProd(),
                        f.getPrecio(), f.getCant(), 
                        f.getvalorProd()};
        DefaultTableModel plantilla= (DefaultTableModel) tabla.getModel();
        plantilla.addRow(datos);
    }
    /**
     * Metodo que envia los datos de las bebidas a la base de datos
     * @param objBD
     * @param tabla 
     */
    public void enviarBebidaDAO(BebidasDAO objBD, JTable tabla){
        int fila=tabla.getSelectedRow();
        objBD.setObjB(new Bebidas(tabla.getValueAt(fila, 0).toString(),
                                  Integer.parseInt(tabla.getValueAt(fila, 1).toString()),
                                  Integer.parseInt(tabla.getValueAt(fila, 2).toString()),
                                  Double.parseDouble(tabla.getValueAt(fila, 3).toString())));   
    }
    
    /**
     * Metodo que envio los datos del clientes a la base de datos
     * @param objPer
     * @param tabla 
     */
    public void enviarClienteDAO(PersonaDAO objPer, JTable tabla){
        int fila=tabla.getSelectedRow();
        objPer.setObjCli(new Cliente(tabla.getValueAt(fila, 0).toString(),
                                    (tabla.getValueAt(fila, 1).toString())));  
    }
    /**
     * Metodo que envia los datos del administrador a la base de datos
     * @param objPer
     * @param tabla 
     */
    public void enviarAdminDAO(PersonaDAO objPer, JTable tabla){
        int fila=tabla.getSelectedRow();
        objPer.setObjAdm(new Administrador(Integer.parseInt(tabla.getValueAt(fila, 0).toString()),
                                                   tabla.getValueAt(fila, 1).toString(),
                                                   tabla.getValueAt(fila, 2).toString()));
    }      
    
}
