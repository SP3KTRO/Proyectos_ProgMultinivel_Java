
package modelo;

import java.util.ArrayList;

public class ListaUsuario {
    
    private ArrayList<Formulario> listaF;

    public ListaUsuario(ArrayList<Formulario> listaF){
        this.listaF = listaF;
    }

    public ListaUsuario(){
        this.listaF = new ArrayList<>();
    }

    public ArrayList<Formulario> getListaF() {
        return listaF;
    }

    public void setListaF(ArrayList<Formulario> listaF) {
        this.listaF = listaF;
    }

    @Override
    public String toString() {
        
        String Usuarios = "", tipoP;
        for(int i = 0; i < listaF.size(); i++){
            if(listaF.get(i).getObjP()instanceof Cliente){
                tipoP = "Factura Cliente\n"; 
            }else{
                tipoP = "Datos Administrador\n";
            }
            Usuarios+= listaF.get(i).toString();
        }   
        return Usuarios + "\n";   
    }

}
