
package baseDatos;

import aplicacion.Empresa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class DAOEmpresas extends AbstractDAO{
    
    public DAOEmpresas (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public java.util.List<Empresa> consultarEmpresas() {
        java.util.List<Empresa> resultado = new java.util.ArrayList<Empresa>();
        Empresa empresaActual;
        Connection con;
        PreparedStatement stmEmpresas = null;
        ResultSet rsEmpresas;

        con = this.getConexion();

        try {
            // Desactivar autocommit si está activado
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }

            // Establecer el aislamiento de transacción a SERIALIZABLE
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmEmpresas = con.prepareStatement("SELECT CIF, Nombre FROM Empresa");
            rsEmpresas = stmEmpresas.executeQuery();

            while (rsEmpresas.next()) {
                empresaActual = new Empresa(rsEmpresas.getString("CIF"), rsEmpresas.getString("Nombre"));
                resultado.add(empresaActual);
            }

            // Confirmar la transacción
            con.commit();

        } catch (SQLException e) {
            // En caso de error, revertir la transacción
            try {
                con.rollback();
                System.out.println("Conflicto de serialización, intenta de nuevo");
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }

            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());

        } finally {
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo estableces Autocomit");}
            try { if (stmEmpresas != null) stmEmpresas.close();} 
            catch (SQLException e) {System.out.println("Imposible cerrar cursores");}
        }

        return resultado;
    }

    
    public List<Empresa> obtenerEmpresasPaquete(Integer ID_Paquete){
        
        Connection con;
        PreparedStatement stmEmpresas = null;
        ResultSet rsEmpresas;
        Empresa resultadoEmpresa;

        con=this.getConexion();
        
        ArrayList<Empresa> empresasPaquete = new ArrayList<>();
        
        String consulta = "select CIF, Nombre "+
                          " from Empresa "+
                          " where CIF IN "+
                          " (select Empresa from Conformar where Paquete=? AND Empresa IS NOT NULL)";
        
        try  {
            
            stmEmpresas=con.prepareStatement(consulta);
            stmEmpresas.setInt(1, ID_Paquete);
            rsEmpresas=stmEmpresas.executeQuery();

            while (rsEmpresas.next())
            {
                resultadoEmpresa = new Empresa(rsEmpresas.getString("CIF"),rsEmpresas.getString("Nombre"));
                empresasPaquete.add(resultadoEmpresa);
            }

        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmEmpresas.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        
        return empresasPaquete;
    }
    
    public List<Empresa> obtenerRestoEmpresasPaquete(Integer ID_Paquete){
        
        Connection con;
        PreparedStatement stmEmpresas = null;
        ResultSet rsEmpresas;
        Empresa resultadoEmpresa;

        con=this.getConexion();
        
        ArrayList<Empresa> empresasPaquete = new ArrayList<>();
        
        String consulta = "select CIF, Nombre "+
                          " from Empresa "+
                          " where CIF NOT IN "+
                          " (select Empresa from Conformar where Paquete=? AND Empresa IS NOT NULL)";
        
        try  {
            
            stmEmpresas=con.prepareStatement(consulta);
            stmEmpresas.setInt(1, ID_Paquete);
            rsEmpresas=stmEmpresas.executeQuery();

            while (rsEmpresas.next())
            {
                resultadoEmpresa = new Empresa(rsEmpresas.getString("CIF"),rsEmpresas.getString("Nombre"));
                empresasPaquete.add(resultadoEmpresa);
            }

        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmEmpresas.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        
        return empresasPaquete;
    }
    
}
