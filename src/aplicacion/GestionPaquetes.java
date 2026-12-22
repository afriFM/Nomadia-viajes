
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class GestionPaquetes {
    
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionPaquetes(FachadaGui fgui, FachadaBaseDatos fbd){
     this.fgui=fgui;
     this.fbd=fbd;
    } 
    
    // FUNCIONES INTERMEDIAS ENTRE FA Y FBD PARA IMPLEMENTAR FUNCIONALIDAD SOBRE LOS PAQUETES Y SU ACCESO A LA BASE DE DATOS

    public List<Paquete> buscarPaquetes(Paquete datosFiltrado, String OrdenarPor, String ConOrden) {
        String criterioOrden = null;
        
        if(ConOrden.equals("Ascendiente")) criterioOrden = "ASC";
        else if(ConOrden.equals("Descendiente")) criterioOrden = "DESC";
        
        return fbd.buscarPaquetes(datosFiltrado,OrdenarPor,criterioOrden);
    }
    
    public void borrarPaquete(Integer ID){
        List<Empresa> empresas = fbd.obtenerEmpresasPaquete(ID);
        if(!empresas.isEmpty()){
            fgui.muestraExcepcion("El paquete correspondiente tiene alguna empresa asociada. Para eliminar el paquete, se deberán eliminar todas las empresas asociadas a él.");
            return;
        }
        int filasAfectadas = fbd.borrarPaquete(ID);
        if(filasAfectadas<1) fgui.muestraExcepcion("No se ha eliminado ningún paquete existente. Verifica que la tabla muestre una versión actualizada de la base de datos, y vuelva a intentarlo.");// Código 
    }
    
    public void nuevoPaquete(){
        fgui.nuevoPaquete();
    }
    
    public Integer actualizarPaquete(Paquete p){
        
        if(p.getPrecio() > p.getPrecioMax() || p.getPrecio() < p.getPrecioMin()){
            fgui.muestraExcepcion("El precio de paquete debe estar acotado entre el precio máximo y mínimo asignado al paquete. Intente introducir información coherente, y vuelva a intentarlo.");
            return -1;
        }
        
        if(p.getPrecioMax() < p.getPrecioMin()){
            fgui.muestraExcepcion("El precio mínimo del paquete debe ser menor que el precio máximo del paquete. Intente introducir información coherente, y vuelva a intentarlo.");
            return -1;
        }
        
       Integer idPaquete;

       if (p.getID()==null){
            idPaquete=fbd.insertarPaquete(p);}
       else{
            fbd.modificarPaquete(p);
            idPaquete=p.getID();
       }

       return idPaquete;
    }
    
    public void actualizarEmpresasPaquete(Integer idPaquete, java.util.List<Empresa> empresas){
       fbd.modificarEmpresasPaquete(idPaquete, empresas);
    }
    
}
