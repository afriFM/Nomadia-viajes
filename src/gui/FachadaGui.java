
package gui;

import aplicacion.Paquete;

/*
 * @authors Miguel, Antón, África
 */

public class FachadaGui {
    aplicacion.FachadaAplicacion fa;
    VPrincipal vp;
    VGestionClientes vgc;
    
    
    public FachadaGui(aplicacion.FachadaAplicacion fa){
      this.fa=fa;
      this.vp = new VPrincipal(fa);
    } 
    
    public void iniciaVista(){
      VAutentificacion va;
    
      va = new VAutentificacion(vp, true, fa);
      vp.setVisible(true);
      va.setVisible(true);
    }
    
    // METODO DE UNICO USO, QUE MUESTRA INICIALMENTE LA INFORMACION DE LA TABLA DE PAQUETES AL INICIAR SESION CORRECTAMENTE
    
    public void mostrarInfoPrincipal(){
        vp.buscarPaquetes();
    }
    
    // METODOS QUE CREAN VENTANAS INFORMATIVAS
    
    public void muestraExcepcion(String txtExcepcion){
       VAviso va;
       
       va = new VAviso(vp, true, txtExcepcion);
       va.setVisible(true);
    }   
    
    // METODOS QUE CREAN VENTANAS VGESTIONPAQUETES
    
    public void nuevoPaquete(){
        VGestionPaquetes vgp = new VGestionPaquetes(vp, true, fa);
        vgp.setVisible(true);
    }
    
    public void editarPaquete(Paquete paquete){
        VGestionPaquetes vgp = new VGestionPaquetes(vp,true,fa,paquete);
        vgp.setVisible(true);
    }
   
}
