
package aplicacion;

import gui.FachadaGui;
import baseDatos.FachadaBaseDatos;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class GestionUsuarios {
     
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionUsuarios(FachadaGui fgui, FachadaBaseDatos fbd){
        this.fgui=fgui;
        this.fbd=fbd;
    }  
    
    // FUNCIONES INTERMEDIAS ENTRE FA Y FBD PARA IMPLEMENTAR FUNCIONALIDAD SOBRE LOS USUARIOS Y SU ACCESO A LA BASE DE DATOS
    
    public Usuario comprobarAutentificacion(String idUsuario, String clave){
        return fbd.validarUsuario(idUsuario, clave);
    }
    
    List<Usuario> obtenerClientes(String dni, String nombre) {
        return fbd.obtenerClientes(dni, nombre);
    }
    
    public boolean nuevoCliente(Usuario u) {
        return fbd.nuevoCliente(u);
    }
    
    public boolean editarCliente(Usuario u) { 
        return fbd.editarCliente(u);
    }
    
    public void borrarCliente(Usuario u) {
        fbd.borrarCliente(u);
    }
    
    
    
  
}
