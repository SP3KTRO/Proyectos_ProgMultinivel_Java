/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package modelo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Hashtable;
import javax.imageio.ImageIO;
//librería zxing 
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
//librerías itextpdf
import com.itextpdf.text.BadElementException;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.awt.List;
//archivos
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.logging.Level; 
import java.util.*;
import java.util.logging.Logger;
//librerias ajenas a itext
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
/**
 * Actualización que incorpora métodos agregar codigo de barras y código qr 
 * se usa la librería itextpdf  http://jc-mouse.blogspot.com/ autor mouse.
 * Para generar código qr se usa librería zxing https://github.com/zxing/zxing
 * @author Sonia Pinzón
 * @nice 2022
 */
public class ArchPdf {

    private File ruta_destino;
    
    ListaBebidas objF;
    java.util.List<ListaBebidas> personas;

    public ArchPdf(){
        ruta_destino = null;
    }

     public void crear_PDF(ListaUsuario objL, ListaBebidas objB) throws WriterException{
        //abre ventana de dialogo "guardar"
        Colocar_Destino();
        //si destino es diferente de null
        if(this.ruta_destino!=null){
            try {
                // se crea instancia del documento
                Document mipdf = new Document();
                // se establece una instancia a un documento pdf
                PdfWriter pw= PdfWriter.getInstance(mipdf, new FileOutputStream(this.ruta_destino + ".pdf"));
                mipdf.open();// se abre el documento
            Image image = null;
            try {
                image =  Image.getInstance("C:\\Users\\danie\\OneDrive\\Escritorio\\Java\\Multinivel\\ProyBarBD\\src\\img\\Logo.png");//carga imagen
                image.scaleAbsolute(150, 100);//cambia tamaño
                image.setAbsolutePosition(415, 750);//coloca imagen en la posicion
                
            } catch (BadElementException | IOException e) {
            }
                mipdf.add(image);
                mipdf.addTitle("Datos de la Factura"); // se añade el titulo
                mipdf.add(new Paragraph("\n"+objL.toString()));
                mipdf.add(Chunk.NEWLINE);
                
                PdfPTable tabla = new PdfPTable(1);
                tabla.setWidthPercentage(100);
                PdfPCell product = new PdfPCell(new Phrase("Producto"));
                product.setBackgroundColor(BaseColor.ORANGE);
                PdfPCell cantidad = new PdfPCell(new Phrase("Cantidad"));
                cantidad.setBackgroundColor(BaseColor.ORANGE);
                PdfPCell precio = new PdfPCell(new Phrase("Precio"));
                precio.setBackgroundColor(BaseColor.ORANGE);
                
                tabla.addCell(product);
                tabla.addCell(objB.nombre());
                tabla.addCell(cantidad);
                tabla.addCell(objB.cant()+"");
                tabla.addCell(precio);
                tabla.addCell(objB.precio()+"");
                
                mipdf.add(tabla);  
                mipdf.add(Chunk.NEWLINE);
                mipdf.add(new Paragraph("Total: " +objB.total()));
                
                mipdf.add(codBar(mipdf, pw, objB.toString()));
                mipdf.add(codQr(objB.toString()));
                
                mipdf.close(); //se cierra el PDF&
                JOptionPane.showMessageDialog(null,"Documento PDF creado");
            } catch (DocumentException ex) {
                JOptionPane.showMessageDialog(null,"Error: "+ex.getMessage());
            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(null,"Error: "+ex.getMessage());;
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null,"Error: "+ex.getMessage());
            }
        }
    }
    /* abre la ventana de dialogo GUARDAR*/
    public void Colocar_Destino(){
       FileNameExtensionFilter filter = new FileNameExtensionFilter("Archivo PDF","pdf","PDF");
       JFileChooser fileChooser = new JFileChooser();
       fileChooser.setFileFilter(filter);
       int result = fileChooser.showSaveDialog(null);
       if ( result == JFileChooser.APPROVE_OPTION ){
           this.ruta_destino = fileChooser.getSelectedFile().getAbsoluteFile();
        }
    }
public Image codBar(Document doc, PdfWriter pw, String datos)
{
PdfContentByte cimg = pw.getDirectContent();
Barcode128 code128 = new Barcode128();
code128.setCode(datos);
//tipo de codigo que se le va a enviar
code128.setCodeType(Barcode128.CODE128);
code128.setTextAlignment(Element.ALIGN_CENTER);
Image img= code128.createImageWithBarcode(cimg, BaseColor.BLACK, BaseColor.WHITE);
//para el posicionamiento y tamaÃƒÆ’Ã‚ ±o  
img.setAlignment(Element.ALIGN_CENTER);
return img;
}

public Image codQr(String datos)
			throws WriterException, IOException {
    Image img = null;   
    try {
            //se crea la matriz tipo byte para el codigo QR desde el String
            Hashtable<EncodeHintType, ErrorCorrectionLevel> hintMap = new Hashtable<>();
            hintMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
            int size=125;
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix byteMatrix = qrCodeWriter.encode(datos, BarcodeFormat.QR_CODE, size, size, hintMap);
            // se crea el BufferedImage para agregar el código QR
            int matrixWidth = byteMatrix.getWidth();
            BufferedImage image = new BufferedImage(matrixWidth, matrixWidth, BufferedImage.TYPE_INT_RGB);
            image.createGraphics();
            Graphics2D graphics = (Graphics2D) image.getGraphics();
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, matrixWidth, matrixWidth);
            // Se dibuja y almacena la imagen usando ByteMatrix
            graphics.setColor(Color.BLACK);
            for (int i = 0; i < matrixWidth; i++) {
                for (int j = 0; j < matrixWidth; j++) {
                    if (byteMatrix.get(i, j)) {
                        graphics.fillRect(i, j, 1, 1);
                    }
                }
            }
            String archiv = System.getProperty("user.dir") + "/QRCod.png";
            File qrFile = new File(archiv);
            ImageIO.write(image, "png", qrFile);
            img = Image.getInstance(archiv);
        } catch (BadElementException | MalformedURLException ex) {
           JOptionPane.showMessageDialog(null, ex.toString());
        }
        return img;
}
    public File getRuta_destino() {
        return ruta_destino;
    }

    public void setRuta_destino(File ruta_destino) {
        this.ruta_destino = ruta_destino;
    }
    
}