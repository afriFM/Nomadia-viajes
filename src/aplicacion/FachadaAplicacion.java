
package aplicacion;

import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class FachadaAplicacion {
    Usuario usuarioLogin;
    gui.FachadaGui fgui;
    baseDatos.FachadaBaseDatos fbd;
    GestionUsuarios gu;
    GestionPaquetes gp;
    GestionOfertas go;
    GestionEmpresas ge;
    
    
    public FachadaAplicacion(){
      fgui=new gui.FachadaGui(this);
      fbd= new baseDatos.FachadaBaseDatos(this);
      gu= new GestionUsuarios(fgui, fbd);
      gp= new GestionPaquetes(fgui, fbd);
      go= new GestionOfertas(fgui, fbd);
      ge= new GestionEmpresas(fgui, fbd);
    }

    public static void main(String args[]) {
       FachadaAplicacion fa;

       fa= new FachadaAplicacion();
       fa.iniciaInterfazUsuario();
    }
    
    public void iniciaInterfazUsuario(){
       fgui.iniciaVista();
    }
    
    // Funcion que actualiza la tabla de paquetes de VPrincipal para mostrar al usuario la última información
    public void mostrarInfoPrincipal(){
        fgui.mostrarInfoPrincipal();
    }
    
    public void iniciaVGestionPaquetes(){
        fgui.nuevoPaquete();
    }
    
    public void iniciaVGestionPaquetes(Paquete paquete){
        fgui.editarPaquete(paquete);
    }
    
    public Usuario getUsuarioLogin(){ return this.usuarioLogin;}
    public void setUsuarioLogin(Usuario usuarioLogin){ this.usuarioLogin = usuarioLogin;}
    
    // FUNCIONES INTERMEDIAS PARA RELEVAR LAS DISTINTAS IMPLEMENTACIONES A LAS CLASES DE GESTION
    
    public void muestraExcepcion(String e){
       fgui.muestraExcepcion(e);
    }
    
    // FUNCIONES QUE SE DESVIAN A GESTION USUARIOS

    public Usuario comprobarAutentificacion(String idUsuario, String clave){
        return gu.comprobarAutentificacion(idUsuario, clave);
    }
    
    public List<Usuario> obtenerClientes(String dni, String nombre) {
        return gu.obtenerClientes(dni,nombre);
    }
    
    public boolean nuevoCliente(Usuario u){
        return gu.nuevoCliente(u);
    }
    
    public boolean editarCliente(Usuario u){
        return gu.editarCliente(u);
    }
    
    public void borrarCliente(Usuario u){
        gu.borrarCliente(u);
    }
    
    // FUNCIONES QUE SE DESVIAN A GESTION PAQUETES
    
    public List<Paquete> buscarPaquetes(Paquete datosFiltrado, String OrdenarPor, String ConOrden) {
        return gp.buscarPaquetes(datosFiltrado,OrdenarPor,ConOrden);
    }
    
    public void nuevoPaquete(){
        gp.nuevoPaquete();
    }
    
    public Integer actualizarPaquete(Paquete p){
        return gp.actualizarPaquete(p);
    }
    
    public void actualizarEmpresasPaquete(Integer idPaquete, java.util.List<Empresa> empresas){
        gp.actualizarEmpresasPaquete(idPaquete, empresas);
    }
    
    public void borrarPaquete(Integer idPaquete){
        gp.borrarPaquete(idPaquete);
    }
    
    // FUNCIONES QUE SE DESVIAN A GESTION EMPRESAS
    
    public List<Empresa> consultarEmpresas(){
        return ge.consultarEmpresas();
    }
    
    public List<Empresa> obtenerEmpresasPaquete(Integer ID_Paquete){
        return ge.obtenerEmpresasPaquete(ID_Paquete);
    }
    
    public List<Empresa> obtenerRestoEmpresasPaquete(Integer ID_Paquete){
        return ge.obtenerRestoEmpresasPaquete(ID_Paquete);
    }
    
    // FUNCIONES QUE SE DESVIAN A GESTION OFERTAS
    
    public Boolean paqueteTieneOFertas(Integer ID_Paquete){
        return go.paqueteTieneOfertas(ID_Paquete);
    }
    
    public List<Oferta> buscarOfertasActuales(Oferta datosFiltrado) {
        return go.buscarOfertasActuales(datosFiltrado);
    }

    public List<Oferta> buscarOfertas(Integer ID_Paquete, String Nombre) {
        return go.buscarOfertas(ID_Paquete, Nombre);
    }
    
    public void actualizarOfertas(List<Oferta> ofertas){
        go.actualizarOfertas(ofertas);
    }
    
    public void borrarOferta(Integer ID_Paquete, Integer ID_Oferta){
        go.borrarOferta(ID_Paquete, ID_Oferta);
    }
    
}
