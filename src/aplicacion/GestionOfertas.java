
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class GestionOfertas {
    
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
   
    public GestionOfertas(FachadaGui fgui, FachadaBaseDatos fbd){
     this.fgui=fgui;
     this.fbd=fbd;
    } 
    
    // FUNCIONES INTERMEDIAS ENTRE FA Y FBD PARA IMPLEMENTAR FUNCIONALIDAD SOBRE LAS OFERTAS Y SU ACCESO A LA BASE DE DATOS
    
    public Boolean paqueteTieneOfertas(Integer ID_Paquete){
        return fbd.paqueteTieneOfertas(ID_Paquete);
    }
    
    public List<Oferta> buscarOfertasActuales(Oferta datosFiltrado){
        return fbd.obtenerOfertasActuales(datosFiltrado);
    }

    List<Oferta> buscarOfertas(Integer ID_Paquete, String Nombre) {
        return fbd.buscarOfertas(ID_Paquete, Nombre);
    }
    
    public void actualizarOfertas(List<Oferta> ofertas){
        for(Oferta oferta : ofertas){
            if(oferta.getID()!=null) fbd.editarOferta(oferta);
            else{
                oferta.setCantidad(10);
                fbd.insertarOferta(oferta);
            }
        }
    }
    
    public void borrarOferta(Integer ID_Paquete, Integer ID_Oferta){
        fbd.borrarOferta(ID_Paquete, ID_Oferta);
    }
    
}
