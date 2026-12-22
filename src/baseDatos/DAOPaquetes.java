
package baseDatos;

import aplicacion.Empresa;
import aplicacion.Paquete;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class DAOPaquetes extends AbstractDAO {
    
    public DAOPaquetes (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public List<Paquete> buscarPaquetes(Paquete datosFiltrado, String OrdenarPor, String ConOrden) {
        List<Paquete> Paquetes = new ArrayList<>();
        
        Connection con;
        PreparedStatement stmPaquete = null;
        ResultSet rsPaquete;
        Paquete resultadoPaquete;

        con=this.getConexion();
        
        StringBuilder consulta = new StringBuilder("select ID, Nombre, Origen, Destino, Num_Personas, Precio, Precio_Min, Precio_Max from Paquete ");
        
        Boolean hayCondiciones = false;
        
        if(datosFiltrado.getID()!=null){
            consulta.append(" WHERE");
            consulta.append(" ID=?");
            hayCondiciones = true;
        }
        
        if(datosFiltrado.getNombre()!=null){
            if(hayCondiciones) consulta.append(" AND");
            else consulta.append(" WHERE");
            consulta.append(" Nombre LIKE ?");
            hayCondiciones = true;
        }
        
        if(datosFiltrado.getOrigen()!=null){
            if(hayCondiciones) consulta.append(" AND");
            else consulta.append(" WHERE");
            consulta.append(" Origen LIKE ?");
            hayCondiciones = true;
        }
        
        if(datosFiltrado.getDestino()!=null){
            if(hayCondiciones) consulta.append(" AND");
            else consulta.append(" WHERE");
            consulta.append(" Destino LIKE ?");
            hayCondiciones = true;
        }
        
        if(datosFiltrado.getNumPersonas()!=null){
            if(hayCondiciones) consulta.append(" AND");
            else consulta.append(" WHERE");
            consulta.append(" Num_Personas=?");
            hayCondiciones = true;
        }
        
        if(datosFiltrado.getPrecio()!=-1){
            if(hayCondiciones) consulta.append(" AND");
            else consulta.append(" WHERE");
            consulta.append(" Precio=?");
        }
        
        consulta.append(" ORDER BY ").append(OrdenarPor).append(" ").append(ConOrden);
        
        try {
            stmPaquete=con.prepareStatement(consulta.toString());
            
            int indice = 1;
            
            if(datosFiltrado.getID()!=null){
                stmPaquete.setInt(indice, datosFiltrado.getID());
                indice++;
            }

            if(datosFiltrado.getNombre()!=null){
                stmPaquete.setString(indice, "%"+datosFiltrado.getNombre()+"%");
                indice++;
            }

            if(datosFiltrado.getOrigen()!=null){
                stmPaquete.setString(indice, "%"+datosFiltrado.getOrigen()+"%");
                indice++;
            }

            if(datosFiltrado.getDestino()!=null){
                stmPaquete.setString(indice, "%"+datosFiltrado.getDestino()+"%");
                indice++;
            }

            if(datosFiltrado.getNumPersonas()!=null){
                stmPaquete.setInt(indice, datosFiltrado.getNumPersonas());
                indice++;
            }

            if(datosFiltrado.getPrecio()!=-1){
                stmPaquete.setFloat(indice, datosFiltrado.getPrecio());
                indice++;
            }
            
            rsPaquete = stmPaquete.executeQuery();
            while(rsPaquete.next())
            {
                resultadoPaquete = new Paquete(rsPaquete.getInt("ID"),rsPaquete.getString("Nombre"),rsPaquete.getString("Origen"),rsPaquete.getString("Destino"),
                                                rsPaquete.getInt("Num_Personas"),rsPaquete.getFloat("Precio"),rsPaquete.getFloat("Precio_Min"),rsPaquete.getFloat("Precio_Max"));
                
                Paquetes.add(resultadoPaquete);
            }
            
        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmPaquete.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        
        return Paquetes;
        
    }
    
    public int borrarPaquete(Integer ID) {
        Connection con;
        PreparedStatement stmPaquete = null;
        int filasAfectadas = 0;

        con = this.getConexion();

        String consulta = "DELETE FROM Paquete WHERE ID=?";

        try {
            // Desactivar autocommit si está activado
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }

            // Nivel de aislamiento más restrictivo
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmPaquete = con.prepareStatement(consulta);
            stmPaquete.setInt(1, ID);

            filasAfectadas = stmPaquete.executeUpdate();

            // Confirmar transacción
            con.commit();

        } catch (SQLException e) {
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
            try {
                if (stmPaquete != null) stmPaquete.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }

        return filasAfectadas;
    }

    public Integer insertarPaquete(Paquete paquete) {
        Connection con;
        PreparedStatement stmPaquete = null;
        PreparedStatement stmIdPaquete = null;
        ResultSet rsIdPaquete;
        Integer idPaquete = null;

        con = super.getConexion();

        try {
            // Desactivar autocommit y configurar aislamiento
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmPaquete = con.prepareStatement(
                "INSERT INTO Paquete(Nombre, Origen, Destino, Num_Personas, Precio, Precio_Min, Precio_Max) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)"
            );

            stmPaquete.setString(1, paquete.getNombre());
            stmPaquete.setString(2, paquete.getOrigen());
            stmPaquete.setString(3, paquete.getDestino());
            stmPaquete.setInt(4, paquete.getNumPersonas());
            stmPaquete.setFloat(5, paquete.getPrecio());
            stmPaquete.setFloat(6, paquete.getPrecioMin());
            stmPaquete.setFloat(7, paquete.getPrecioMax());

            stmPaquete.executeUpdate();

            stmIdPaquete = con.prepareStatement("SELECT currval('seq_paquete_id_paquete') AS idPaquete");
            rsIdPaquete = stmIdPaquete.executeQuery();
            if (rsIdPaquete.next()) {
                idPaquete = rsIdPaquete.getInt("idPaquete");
            }

            // Confirmar transacción
            con.commit();

        } catch (SQLException e) {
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
            try {
                if (stmPaquete != null) stmPaquete.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar stmPaquete");
            }
            try {
                if (stmIdPaquete != null) stmIdPaquete.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar stmIdPaquete");
            }
        }

        return idPaquete;
    }

    public void modificarPaquete(Paquete paquete) {
        Connection con;
        PreparedStatement stmPaquete = null;

        con = super.getConexion();

        try {
            // Desactivar autocommit y establecer aislamiento serializable
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmPaquete = con.prepareStatement(
                "UPDATE Paquete SET " +
                "Nombre=?, Origen=?, Destino=?, Num_Personas=?, Precio=?, Precio_Min=?, Precio_Max=? " +
                "WHERE ID=?"
            );

            stmPaquete.setString(1, paquete.getNombre());
            stmPaquete.setString(2, paquete.getOrigen());
            stmPaquete.setString(3, paquete.getDestino());
            stmPaquete.setInt(4, paquete.getNumPersonas());
            stmPaquete.setFloat(5, paquete.getPrecio());
            stmPaquete.setFloat(6, paquete.getPrecioMin());
            stmPaquete.setFloat(7, paquete.getPrecioMax());
            stmPaquete.setInt(8, paquete.getID());

            stmPaquete.executeUpdate();

            // Confirmar transacción
            con.commit();

        } catch (SQLException e) {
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
            try {
                if (stmPaquete != null) stmPaquete.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar stmPaquete");
            }
        }
    }
    public void modificarEmpresasPaquete(Integer idPaquete, java.util.List<Empresa> empresas) {
        Connection con;
        PreparedStatement stmBorrado = null;
        PreparedStatement stmInsercion = null;

        con = super.getConexion();

        try {
            // Desactivar autocommit y establecer aislamiento SERIALIZABLE
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            // Borrar las relaciones anteriores
            stmBorrado = con.prepareStatement("delete from Conformar where Paquete = ?");
            stmBorrado.setInt(1, idPaquete);
            stmBorrado.executeUpdate();

            // Insertar nuevas relaciones
            stmInsercion = con.prepareStatement("insert into Conformar(Empresa, Paquete) values (?, ?)");
            for (Empresa e : empresas) {
                stmInsercion.setString(1, e.getCIF());
                stmInsercion.setInt(2, idPaquete);
                stmInsercion.executeUpdate();
            }

            // Confirmar cambios
            con.commit();

        } catch (SQLException e) {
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
            try {
                if (stmBorrado != null) stmBorrado.close();
                if (stmInsercion != null) stmInsercion.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
    }     
}
