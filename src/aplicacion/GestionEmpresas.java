
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class GestionEmpresas {
    
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionEmpresas(FachadaGui fgui, FachadaBaseDatos fbd){
     this.fgui=fgui;
     this.fbd=fbd;
    } 
    
    // FUNCIONES INTERMEDIAS ENTRE FA Y FBD PARA IMPLEMENTAR FUNCIONALIDAD SOBRE LAS EMPRESAS Y SU ACCESO A LA BASE DE DATOS
    
    public List<Empresa> consultarEmpresas(){
        return fbd.consultarEmpresas();
    }
    
    public List<Empresa> obtenerEmpresasPaquete(Integer ID_Paquete){
        return fbd.obtenerEmpresasPaquete(ID_Paquete);
    }
    
    public List<Empresa> obtenerRestoEmpresasPaquete(Integer ID_Paquete){
        return fbd.obtenerRestoEmpresasPaquete(ID_Paquete);
    }
}
