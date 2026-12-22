
package baseDatos;

import aplicacion.Empresa;
import aplicacion.Oferta;
import aplicacion.Paquete;
import aplicacion.Usuario;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

/*
 * @authors Miguel, Antón, África
 */

public class FachadaBaseDatos {
    private aplicacion.FachadaAplicacion fa;
    private java.sql.Connection conexion;
    private DAOUsuarios daoUsuarios;
    private DAOPaquetes daoPaquetes;
    private DAOOfertas daoOfertas;
    private DAOEmpresas daoEmpresas;

    public FachadaBaseDatos (aplicacion.FachadaAplicacion fa){
        
        Properties configuracion = new Properties();
        this.fa=fa;
        FileInputStream arqConfiguracion;

        try {
            arqConfiguracion = new FileInputStream("baseDatos.properties");
            configuracion.load(arqConfiguracion);
            arqConfiguracion.close();

            Properties usuario = new Properties();
     

            String gestor = configuracion.getProperty("gestor");

            usuario.setProperty("user", configuracion.getProperty("usuario"));
            usuario.setProperty("password", configuracion.getProperty("clave"));
            this.conexion=java.sql.DriverManager.getConnection("jdbc:"+gestor+"://"+
                    configuracion.getProperty("servidor")+":"+
                    configuracion.getProperty("puerto")+"/"+
                    configuracion.getProperty("baseDatos"),
                    usuario);

            daoUsuarios = new DAOUsuarios(conexion, fa);
            daoPaquetes = new DAOPaquetes(conexion, fa);
            daoOfertas = new DAOOfertas(conexion, fa);
            daoEmpresas = new DAOEmpresas(conexion, fa);

        } catch (FileNotFoundException f){
            System.out.println(f.getMessage());
            fa.muestraExcepcion(f.getMessage());
        } catch (IOException | java.sql.SQLException i){
            System.out.println(i.getMessage());
            fa.muestraExcepcion(i.getMessage());
        }
        
    }
    
    ////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////
    
    // MÉTODOS INTERMEDIOS ENTRE GESTION USUARIOS Y DAO USUARIOS

    public Usuario validarUsuario(String idUsuario, String clave){
        return daoUsuarios.validarUsuario(idUsuario, clave);
    }
    
    public List<Usuario> obtenerClientes(String dni, String nombre) {
        return daoUsuarios.obtenerClientes(dni, nombre);
    }
    
    public boolean nuevoCliente(Usuario usuario){
       return daoUsuarios.nuevoCliente(usuario);
    }
    
    public boolean editarCliente(Usuario usuario){
       return daoUsuarios.editarCliente(usuario);
    }
    
    public void borrarCliente(Usuario usuario){
       daoUsuarios.borrarCliente(usuario);
    }
    
    // MÉTODOS INTERMEDIOS ENTRE GESTION EMPRESAS Y DAO EMPRESAS
    
    public List<Empresa> consultarEmpresas(){
        return daoEmpresas.consultarEmpresas();
    }
    
    public List<Empresa> obtenerEmpresasPaquete(Integer ID_Paquete){
        return daoEmpresas.obtenerEmpresasPaquete(ID_Paquete);
    }
    
    public List<Empresa> obtenerRestoEmpresasPaquete(Integer ID_Paquete){
        return daoEmpresas.obtenerRestoEmpresasPaquete(ID_Paquete);
    }
    
    // MÉTODOS INTERMEDIOS ENTRE GESTION PAQUETES Y DAO PAQUETES

    public List<Paquete> buscarPaquetes(Paquete datosFiltrado, String OrdenarPor, String ConOrden) {
        return daoPaquetes.buscarPaquetes(datosFiltrado, OrdenarPor, ConOrden);
    }

    public int borrarPaquete(Integer ID){
        return daoPaquetes.borrarPaquete(ID);
    }
    
    public Integer insertarPaquete(Paquete paquete){
       return daoPaquetes.insertarPaquete(paquete);
    }
    
    public void modificarPaquete(Paquete paquete){
        daoPaquetes.modificarPaquete(paquete);
    }
    
    public void modificarEmpresasPaquete(Integer idPaquete, java.util.List<Empresa> empresas){
       daoPaquetes.modificarEmpresasPaquete(idPaquete, empresas);
    }
    
    // MÉTODOS INTERMEDIOS ENTRE GESTION OFERTAS Y DAO OFERTAS
    
    public Boolean paqueteTieneOfertas(Integer ID_Paquete){
        return daoOfertas.paqueteTieneOfertas(ID_Paquete);
    }

    public List<Oferta> obtenerOfertasActuales(Oferta datosFiltrado) {
        return daoOfertas.obtenerOfertasActuales(datosFiltrado);
    }

    public List<Oferta> buscarOfertas(Integer ID_Paquete, String Nombre) {
        return daoOfertas.obtenerOfertas(ID_Paquete, Nombre);
    }
    
    public void insertarOferta(Oferta oferta) {
        daoOfertas.insertarOferta(oferta);
    }
    
    public void editarOferta(Oferta oferta) {
        daoOfertas.editarOferta(oferta);
    }
    
    public void borrarOferta(Integer ID_Paquete, Integer ID_Oferta){
        daoOfertas.borrarOferta(ID_Paquete, ID_Oferta);
    }
    
}
