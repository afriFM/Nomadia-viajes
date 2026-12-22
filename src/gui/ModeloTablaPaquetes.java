
package gui;

import aplicacion.Paquete;
import javax.swing.table.AbstractTableModel;

/*
 * @authors Miguel, Antón, África
 */

public class ModeloTablaPaquetes extends AbstractTableModel {
    
    private java.util.List<Paquete> paquetes;
    
    public ModeloTablaPaquetes(){
        this.paquetes = new java.util.ArrayList<>();
    }
    
    @Override
    public int getColumnCount(){
        return 6;
    }

    @Override
    public int getRowCount(){
        return paquetes.size();
    }

    @Override
    public String getColumnName(int col){
        String nombre="";

        switch (col){
            case 0: nombre= "ID"; break;
            case 1: nombre= "Nombre"; break;
            case 2: nombre= "Nº Personas"; break;
            case 3: nombre= "Origen"; break;
            case 4: nombre = "Destino"; break;
            case 5: nombre = "Precio"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col){
        Class clase=null;

        switch (col){
            case 0: clase = java.lang.Integer.class; break;
            case 1: clase= java.lang.String.class; break;
            case 2: clase= java.lang.Integer.class; break;
            case 3: clase= java.lang.String.class; break;
            case 4: clase= java.lang.String.class; break;
            case 5: clase= float.class; break;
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
            case 0: resultado= paquetes.get(row).getID(); break;
            case 1: resultado= paquetes.get(row).getNombre(); break;
            case 2: resultado= paquetes.get(row).getNumPersonas(); break;
            case 3: resultado= paquetes.get(row).getOrigen(); break;
            case 4: resultado= paquetes.get(row).getDestino(); break;
            case 5: resultado= paquetes.get(row).getPrecio(); break;
        }
        return resultado;
    }

    public void setFilas(java.util.List<Paquete> paquetes){
        this.paquetes=paquetes;
        fireTableDataChanged();
    }

    public Paquete obtenerPaquete(int i){
        return this.paquetes.get(i);
    }
    
    public void eliminarPaquete(int row){
        this.paquetes.remove(row);
        fireTableRowsDeleted(row, row);
    }
    
}
