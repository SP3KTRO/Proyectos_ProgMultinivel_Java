
package modelo;

public class FormatoExcetions extends Exception{
    public int nro;
    public String msj;

    public FormatoExcetions(int nro, String dato) {
        this.nro = nro;
        switch(nro){
            case 111:msj="No se admite valores nulos";
                break;
            case 112:msj="No se admiten valores numéricos";
                break;
            case 113:msj="No se admiten carácteres";
                break;
        }
        msj+="Generado por: "+dato;
    }

    public FormatoExcetions(int nro) {
        this.nro = nro;
        switch(nro){
            case 111:msj="No se admite valores nulos";
                break;
            case 112:msj="No se admiten valores numéricos";
                break;
            case 113:msj="No se admiten carácteres";
                break;
        }
    }
    
    @Override
    public String toString() {
        return "FormatoEntradaException: " + "nro=" + nro + ": msj=" + msj + ":";
    }
    

    public int getNro() {
        return nro;
    }

    public void setNro(int nro) {
        this.nro = nro;
    }

    public String getMsj() {
        return msj;
    }

    public void setMsj(String msj) {
        this.msj = msj;
    }
    
    
    
}
