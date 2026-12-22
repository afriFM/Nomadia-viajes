
package baseDatos;

import aplicacion.Oferta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class DAOOfertas extends AbstractDAO {
   
    public DAOOfertas (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public boolean paqueteTieneOfertas(Integer ID_Paquete){
        Connection con;
        
        PreparedStatement stmTieneOfertas=null;
        ResultSet rsTieneOfertas;
        boolean tieneOfertas = false;

        con=super.getConexion();
        
        try{
            
            stmTieneOfertas = con.prepareStatement("select * from Oferta where Paquete=?");
            stmTieneOfertas.setInt(1, ID_Paquete);
            
            rsTieneOfertas = stmTieneOfertas.executeQuery();
            if(rsTieneOfertas.next()){
                tieneOfertas = true;
            }
            
        }catch (SQLException e){
            System.out.append(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
            try {stmTieneOfertas.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        
        return tieneOfertas;
    }

    public List<Oferta> obtenerOfertasActuales(Oferta datosFiltrado) {
        List<Oferta> Ofertas = new ArrayList<>();
        
        Connection con;
        PreparedStatement stmOfertas = null;
        ResultSet rsOfertas;
        Oferta resultadoOferta;

        con=this.getConexion();
        
        StringBuilder consulta = new StringBuilder("select Paquete.id as ID_Paquete, Oferta.id as ID_Oferta, num_personas, origen , destino, Oferta.precio as precio_Oferta, fecha_inicio, fecha_fin, cantidad " +
                            " from Oferta join Paquete on paquete=Paquete.id " +
                            " where fecha_inicio < current_timestamp AND fecha_fin > current_timestamp ");
        
        if(datosFiltrado.getIDPaquete()!=null){ consulta.append(" AND Paquete.id=? ");}
        
        if(datosFiltrado.getNombre()!=null){ consulta.append(" AND CONCAT('Oferta',Oferta.id) LIKE ? ");}
        
        if(datosFiltrado.getNumPersonas()!=null){ consulta.append(" AND num_personas=? ");}
        
        if(datosFiltrado.getDestino()!=null){ consulta.append(" AND destino LIKE ? ");}
        
        if(datosFiltrado.getOrigen()!=null){ consulta.append(" AND origen LIKE ? ");}
        
        if(datosFiltrado.getPrecio()!=-1){ consulta.append(" AND Oferta.precio=? ");}
        
        if(datosFiltrado.getFechaInicio()!=null){ consulta.append(" AND fecha_inicio=? ");}
        
        if(datosFiltrado.getFechaFin()!=null){ consulta.append(" AND fecha_fin=? ");}
        
        try {
            
            stmOfertas=con.prepareStatement(consulta.toString());
            
            int indice = 1;
            
            if(datosFiltrado.getIDPaquete()!=null){ 
                stmOfertas.setInt(indice, datosFiltrado.getIDPaquete());
                indice++;
            }
        
            if(datosFiltrado.getNombre()!=null){ 
                stmOfertas.setString(indice, "%"+datosFiltrado.getNombre()+"%");
                indice++;
            }

            if(datosFiltrado.getNumPersonas()!=null){ 
                stmOfertas.setInt(indice, datosFiltrado.getNumPersonas());
                indice++;
            }

            if(datosFiltrado.getDestino()!=null){ 
                stmOfertas.setString(indice, "%"+datosFiltrado.getDestino()+"%");
                indice++;
            }

            if(datosFiltrado.getOrigen()!=null){ 
                stmOfertas.setString(indice, "%"+datosFiltrado.getOrigen()+"%");
                indice++;
            }

            if(datosFiltrado.getPrecioOferta()!=-1){ 
                stmOfertas.setFloat(indice, datosFiltrado.getPrecio());
                indice++;
            }

            if(datosFiltrado.getFechaInicio()!=null){ 
                stmOfertas.setTimestamp(indice, datosFiltrado.getFechaInicio());
                indice++;
            }

            if(datosFiltrado.getFechaFin()!=null){ 
                stmOfertas.setTimestamp(indice, datosFiltrado.getFechaFin());
            }
            
            rsOfertas = stmOfertas.executeQuery();
            
            while(rsOfertas.next())
            {
                String NombreOferta = "Oferta"+rsOfertas.getInt("ID_Oferta");
                
                resultadoOferta = new Oferta(rsOfertas.getInt("ID_Paquete"), rsOfertas.getInt("ID_Oferta"), NombreOferta, rsOfertas.getString("origen"), 
                                            rsOfertas.getString("destino"), rsOfertas.getInt("num_personas"), -1, -1, -1, rsOfertas.getFloat("precio_Oferta"),
                                            rsOfertas.getTimestamp("fecha_inicio"), rsOfertas.getTimestamp("fecha_fin"), rsOfertas.getInt("cantidad"));
                
                Ofertas.add(resultadoOferta);
            }
            
        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmOfertas.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        
        return Ofertas;
        
    }
    
    public List<Oferta> obtenerOfertas(Integer ID_Paquete, String Nombre) {
        List<Oferta> Ofertas = new ArrayList<>();
        
        Connection con;
        PreparedStatement stmOfertas = null;
        ResultSet rsOfertas;
        Oferta resultadoOferta;

        con=this.getConexion();
        
        StringBuilder consulta = new StringBuilder("select Paquete.id as ID_Paquete, Oferta.id as ID_Oferta, num_personas, origen , destino, Oferta.precio as precio_Oferta, Paquete.precio as precio_Paquete, fecha_inicio, fecha_fin, cantidad, Precio_Max, Precio_Min " +
                            " from Oferta join Paquete on paquete=Paquete.id ");
        
        Boolean hayCondiciones = false;
        
        if(ID_Paquete!=null){ 
            consulta.append(" WHERE");
            consulta.append(" Paquete.id=? ");
            hayCondiciones = true;
        }
        
        if(Nombre!=null){
            
            if(hayCondiciones) consulta.append(" AND");
            else consulta.append(" WHERE");
            consulta.append(" CONCAT('Oferta',Oferta.id) LIKE ? ");
            hayCondiciones = true;
        }
        
        try {
            
            stmOfertas=con.prepareStatement(consulta.toString());
            
            int indice = 1;
            
            if(ID_Paquete!=null){ 
                stmOfertas.setInt(indice, ID_Paquete);
                indice++;
            }
        
            if(Nombre!=null){ 
                stmOfertas.setString(indice, "%"+Nombre+"%");
                indice++;
            }
            
            rsOfertas = stmOfertas.executeQuery();
            
            while(rsOfertas.next())
            {
                String NombreOferta = "Oferta"+rsOfertas.getInt("ID_Oferta");
                
                resultadoOferta = new Oferta(rsOfertas.getInt("ID_Paquete"), rsOfertas.getInt("ID_Oferta"), NombreOferta, rsOfertas.getString("origen"), rsOfertas.getString("destino"), 
                                            rsOfertas.getInt("num_personas"), rsOfertas.getFloat("precio_Paquete"), rsOfertas.getFloat("Precio_Min"), rsOfertas.getFloat("Precio_Max"), rsOfertas.getFloat("precio_Oferta"), 
                                            rsOfertas.getTimestamp("fecha_inicio"), rsOfertas.getTimestamp("fecha_fin"), rsOfertas.getInt("cantidad"));
                
                Ofertas.add(resultadoOferta);
            }
            
        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmOfertas.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        
        return Ofertas;
        
    }
    
    public int insertarOferta(Oferta oferta) {
        int filasAfectadas = 0;

        Connection con;
        PreparedStatement stmOferta = null;

        con = super.getConexion();

        try {
            // Desactivar autocommit si está activado
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }

            // Establecer nivel de aislamiento más alto para evitar conflictos
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmOferta = con.prepareStatement(
                "INSERT INTO Oferta(Paquete, Precio, Fecha_Inicio, Fecha_Fin, Cantidad) VALUES (?, ?, ?, ?, ?)"
            );

            stmOferta.setInt(1, oferta.getIDPaquete());
            stmOferta.setFloat(2, oferta.getPrecioOferta());
            stmOferta.setTimestamp(3, oferta.getFechaInicio());
            stmOferta.setTimestamp(4, oferta.getFechaFin());
            stmOferta.setInt(5, oferta.getCantidad());

            filasAfectadas = stmOferta.executeUpdate();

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
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo establecer Autocomit");}
            try {
                if (stmOferta != null) stmOferta.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }

        return filasAfectadas;
    }

    
    public int editarOferta(Oferta oferta) {
        int filasAfectadas = 0;

        Connection con;
        PreparedStatement stmOferta = null;

        con = super.getConexion();

        try {
            // Desactivar autocommit si está activado
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }

            // Establecer nivel de aislamiento
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmOferta = con.prepareStatement(
                "UPDATE Oferta " +
                "SET Precio = ?, Fecha_Inicio = ?, Fecha_Fin = ?, Cantidad = ? " +
                "WHERE ID = ? AND Paquete = ?"
            );

            stmOferta.setFloat(1, oferta.getPrecioOferta());
            stmOferta.setTimestamp(2, oferta.getFechaInicio());
            stmOferta.setTimestamp(3, oferta.getFechaFin());
            stmOferta.setInt(4, oferta.getCantidad());
            stmOferta.setInt(5, oferta.getID());
            stmOferta.setInt(6, oferta.getIDPaquete());

            filasAfectadas = stmOferta.executeUpdate();

            // Confirmar transacción
            con.commit();

        } catch (SQLException e) {
            try {
                con.rollback();  // Revertir en caso de error
                System.out.println("Conflicto de serialización, intenta de nuevo");
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }

            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());

        } finally {
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo establecer Autocomit");}
            try {
                if (stmOferta != null) stmOferta.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }

        return filasAfectadas;
    }

    
    public int borrarOferta(Integer ID_Paquete, Integer ID_Oferta) {
        int filasAfectadas = 0;

        Connection con;
        PreparedStatement stmPaquete = null;

        con = this.getConexion();

        String consulta = "DELETE FROM Oferta WHERE ID=? AND Paquete=?";

        try {
            // Desactivar autocommit si está activado
            if (con.getAutoCommit()) {
                con.setAutoCommit(false);
            }

            // Establecer nivel de aislamiento
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            // Ejecutar consulta
            stmPaquete = con.prepareStatement(consulta);
            stmPaquete.setInt(1, ID_Oferta);
            stmPaquete.setInt(2, ID_Paquete);
            filasAfectadas = stmPaquete.executeUpdate();

            // Confirmar transacción
            con.commit();

        } catch (SQLException e) {
            try {
                con.rollback(); // Revertir transacción en caso de error
                System.out.println("Conflicto de serialización, intenta de nuevo");
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }

            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());

        } finally {
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo establecer Autocomit");}
            try {
                if (stmPaquete != null) stmPaquete.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }

        return filasAfectadas;
    }

}
    
