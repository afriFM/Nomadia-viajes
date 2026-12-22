
package gui;

import aplicacion.Usuario;
import javax.swing.table.AbstractTableModel;

/*
 * @authors Miguel, Antón, África
 */

public class ModeloTablaClientes extends AbstractTableModel {
    private java.util.List<Usuario> clientes;
    
    public ModeloTablaClientes(){
        this.clientes = new java.util.ArrayList<>();
    }
    
    @Override
    public int getColumnCount(){
        return 4;
    }

    @Override
    public int getRowCount(){
        return clientes.size();
    }

    @Override
    public String getColumnName(int col){
        String nombre="";

        switch (col){
            case 0: nombre= "DNI"; break;
            case 1: nombre= "Nombre"; break;
            case 2: nombre= "Correo"; break;
            case 3: nombre= "Teléfono"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col){
        Class clase=null;

        switch (col){
            case 0: clase= java.lang.String.class; break;
            case 1: clase= java.lang.String.class; break;
            case 2: clase= java.lang.String.class; break;
            case 3: clase= java.lang.String.class; break;
        }
        return clase;
    }

    @Override
    public boolean isCellEditable(int row, int col){
        return false;
    }

    @Override
    public Object getValueAt(int row, int col){
        Object resultado=null;

        switch (col){
            case 0: resultado= clientes.get(row).getDNI(); break;
            case 1: resultado= clientes.get(row).getNombre(); break;
            case 2: resultado= clientes.get(row).getCorreo(); break;
            case 3: resultado= clientes.get(row).getTelefono(); break;
        }
        return resultado;
    }

    public void setFilas(java.util.List<Usuario> clientes){
        this.clientes=clientes;
        fireTableDataChanged();
    }

    public Usuario obtenerCliente(int i){
        return this.clientes.get(i);
    }
}
