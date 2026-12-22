
package baseDatos;
import aplicacion.Usuario;
import java.sql.*;
import java.util.List;

/*
 * @authors Miguel, Antón, África
 */

public class DAOUsuarios extends AbstractDAO {

    public DAOUsuarios (Connection conexion, aplicacion.FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public Usuario validarUsuario(String idUsuario, String clave){
        Usuario resultado=null;
        Connection con;
        PreparedStatement stmUsuario=null;
        ResultSet rsUsuario;
        Boolean encontrado = false;

        con=this.getConexion();

        try {
            if(!encontrado){
                stmUsuario=con.prepareStatement("select DNI, Nombre, Correo, Telefono, Direccion, iban "+
                                            "from Cliente "+
                                            "where DNI = ? and Clave = ?");
                stmUsuario.setString(1, idUsuario);
                stmUsuario.setString(2, clave);
                rsUsuario=stmUsuario.executeQuery();
                if (rsUsuario.next())
                {
                    resultado = new Usuario(rsUsuario.getString("DNI"), null,
                                              rsUsuario.getString("Nombre"), rsUsuario.getString("Telefono"),
                                               rsUsuario.getString("Direccion"), rsUsuario.getString("Correo"),
                                                rsUsuario.getString("iban"),"Cliente");
                    encontrado = true;
                }
            }
            if(!encontrado){
                stmUsuario=con.prepareStatement("select DNI, Nombre, Correo, Telefono, Direccion, iban "+
                                            "from Trabajador "+
                                            "where DNI = ? and Clave = ?");
                stmUsuario.setString(1, idUsuario);
                stmUsuario.setString(2, clave);
                rsUsuario=stmUsuario.executeQuery();
                if (rsUsuario.next())
                {
                    resultado = new Usuario(rsUsuario.getString("DNI"), null,
                                              rsUsuario.getString("Nombre"), rsUsuario.getString("Telefono"),
                                               rsUsuario.getString("Direccion"), rsUsuario.getString("Correo"),
                                                rsUsuario.getString("iban"),"Trabajador");
                    encontrado = true;
                }
            }
            if(!encontrado){
                stmUsuario=con.prepareStatement("select DNI, Nombre, Correo, Telefono, Direccion, iban "+
                                            "from Jefe "+
                                            "where DNI = ? and Clave = ?");
                stmUsuario.setString(1, idUsuario);
                stmUsuario.setString(2, clave);
                rsUsuario=stmUsuario.executeQuery();
                if (rsUsuario.next())
                {
                    resultado = new Usuario(rsUsuario.getString("DNI"), null,
                                              rsUsuario.getString("Nombre"), rsUsuario.getString("Telefono"),
                                               rsUsuario.getString("Direccion"), rsUsuario.getString("Correo"),
                                                rsUsuario.getString("iban"),"Jefe");
                }
            }
        } catch (SQLException e){
          System.out.println(e.getMessage());
          this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        }finally{
          try {stmUsuario.close();} catch (SQLException e){System.out.println("Imposible cerrar cursores");}
        }
        return resultado;
    }
    
    public boolean existeUsuario(String dni) {
        boolean existe = false;
        Connection con = this.getConexion();
        PreparedStatement stm = null;
        ResultSet rs;

        try {
            // Consulta con LEFT OUTER JOIN para verificar en cliente, trabajadores y jefe
            String sql = "SELECT tipo FROM (" +
                        "  SELECT 'cliente' AS tipo FROM cliente WHERE dni = ? " +
                        "  UNION ALL " +
                        "  SELECT 'trabajador' FROM trabajador WHERE dni = ? " +
                        "  UNION ALL " +
                        "  SELECT 'jefe' FROM jefe WHERE dni = ? " +
                        ") AS tipos " +
                        "GROUP BY tipo " +
                        "ORDER BY tipo " +
                        "LIMIT 1";

            stm = con.prepareStatement(sql);
            stm.setString(1, dni);
            stm.setString(2, dni);
            stm.setString(3, dni);

            rs = stm.executeQuery();

            // Si existe algún resultado, significa que el DNI se encuentra en alguna de las tablas
            if (rs.next()) {
                existe = true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        } finally {
            try {
                if (stm != null) stm.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }

        return existe;
    }

    List<Usuario> obtenerClientes(String dni, String nombre) {
        List<Usuario> resultado = new java.util.ArrayList<Usuario>();
        Usuario usuarioActual;
        Connection con;
        PreparedStatement stmUsuarios = null;
        ResultSet rsUsuarios;

        con = this.getConexion();

        String consulta = "SELECT dni, clave, nombre, correo, telefono, direccion, iban FROM cliente";

        if (!dni.isEmpty()) {
            consulta += " WHERE dni LIKE ?";
            if (!nombre.isEmpty()) {
                consulta += " AND nombre LIKE ?";
            }
        } else if (!nombre.isEmpty()) {
            consulta += " WHERE nombre LIKE ?";
        }

        try {
            stmUsuarios = con.prepareStatement(consulta);

            // Set de parámetros en orden
            int index = 1;
            if (!dni.isEmpty()) {
                stmUsuarios.setString(index++, "%" + dni + "%");
                if (!nombre.isEmpty()) {
                    stmUsuarios.setString(index++, "%" + nombre + "%");
                }
            } else if (!nombre.isEmpty()) {
                stmUsuarios.setString(index++, "%" + nombre + "%");
            }

            rsUsuarios = stmUsuarios.executeQuery();

            while (rsUsuarios.next()) {
                usuarioActual = new Usuario(
                    rsUsuarios.getString("dni"),
                    rsUsuarios.getString("clave"),
                    rsUsuarios.getString("nombre"),
                    rsUsuarios.getString("telefono"),
                    rsUsuarios.getString("direccion"),
                    rsUsuarios.getString("correo"),
                    rsUsuarios.getString("iban"),
                    "Cliente" // tipo fijo
                );

                resultado.add(usuarioActual);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        } finally {
            try {
                if (stmUsuarios != null) stmUsuarios.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }

        return resultado;
    }
    
    public Boolean nuevoCliente(Usuario usuario) {
        Boolean modificacionExitosa = true;

        if (existeUsuario(usuario.getDNI())) {
            this.getFachadaAplicacion().muestraExcepcion("Ya existe un usuario registrado con ese DNI.");
            return false;
        }

        Connection con = super.getConexion();
        PreparedStatement stmUsuario = null;

        try {
            if (con.getAutoCommit()) con.setAutoCommit(false);
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmUsuario = con.prepareStatement(
                "INSERT INTO cliente (dni, clave, nombre, correo, telefono, direccion, iban) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)"
            );
            stmUsuario.setString(1, usuario.getDNI());
            stmUsuario.setString(2, usuario.getClave());
            stmUsuario.setString(3, usuario.getNombre());
            stmUsuario.setString(4, usuario.getCorreo());
            stmUsuario.setString(5, usuario.getTelefono());
            stmUsuario.setString(6, usuario.getDireccion());
            stmUsuario.setString(7, usuario.getIBAN());

            int filasAfectadas = stmUsuario.executeUpdate();
            if (filasAfectadas != 1) modificacionExitosa = false;

            con.commit();

        } catch (SQLException e) {
            modificacionExitosa = false;
            try { con.rollback(); } catch (SQLException ex) { System.out.println("Error al hacer rollback"); }
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        } finally {
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo estableces Autocomit");}
            try {
                if (stmUsuario != null) stmUsuario.close();
            } catch (SQLException e) {
                modificacionExitosa = false;
                System.out.println("Imposible cerrar cursores");
            }
        }

        return modificacionExitosa;
    }

    public Boolean editarCliente(Usuario usuario) {
        if (!existeUsuario(usuario.getDNI())) return false;

        Connection con = super.getConexion();
        PreparedStatement stmUsuario = null;
        Boolean modificacionExitosa = true;

        try {
            if (con.getAutoCommit()) con.setAutoCommit(false);
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmUsuario = con.prepareStatement(
                "UPDATE cliente SET clave = ?, nombre = ?, correo = ?, telefono = ?, direccion = ?, iban = ? " +
                "WHERE dni = ?"
            );
            stmUsuario.setString(1, usuario.getClave());
            stmUsuario.setString(2, usuario.getNombre());
            stmUsuario.setString(3, usuario.getCorreo());
            stmUsuario.setString(4, usuario.getTelefono());
            stmUsuario.setString(5, usuario.getDireccion());
            stmUsuario.setString(6, usuario.getIBAN());
            stmUsuario.setString(7, usuario.getDNI());

            int filasAfectadas = stmUsuario.executeUpdate();
            if (filasAfectadas != 1) modificacionExitosa = false;

            con.commit();

        } catch (SQLException e) {
            modificacionExitosa = false;
            try { con.rollback(); } catch (SQLException ex) { System.out.println("Error al hacer rollback"); }
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        } finally {
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo estableces Autocomit");}
            try {
                if (stmUsuario != null) stmUsuario.close();
            } catch (SQLException e) {
                modificacionExitosa = false;
                System.out.println("Imposible cerrar cursores");
            }
        }

        return modificacionExitosa;
    }


    public void borrarCliente(Usuario usuario) {
        if (!existeUsuario(usuario.getDNI())) return;

        Connection con = super.getConexion();
        PreparedStatement stmUsuario = null;

        try {
            if (con.getAutoCommit()) con.setAutoCommit(false);
            con.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

            stmUsuario = con.prepareStatement("DELETE FROM cliente WHERE dni = ?");
            stmUsuario.setString(1, usuario.getDNI());
            stmUsuario.executeUpdate();

            con.commit();

        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { System.out.println("Error al hacer rollback"); }
            System.out.println(e.getMessage());
            this.getFachadaAplicacion().muestraExcepcion(e.getMessage());
        } finally {
            try{ con.setAutoCommit(true);} catch (SQLException e) { System.out.println("No se pudo estableces Autocomit");}
            try {
                if (stmUsuario != null) stmUsuario.close();
            } catch (SQLException e) {
                System.out.println("Imposible cerrar cursores");
            }
        }
    }

}
