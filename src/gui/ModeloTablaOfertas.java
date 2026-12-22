
package gui;

import aplicacion.Oferta;
import javax.swing.table.AbstractTableModel;

/*
 * @authors Miguel, Antón, África
 */

public class ModeloTablaOfertas extends AbstractTableModel {
    
    private java.util.List<Oferta> ofertas;
    
    public ModeloTablaOfertas(){
        this.ofertas = new java.util.ArrayList<>();
    }
    
    @Override
    public int getColumnCount(){
        return 8;
    }

    @Override
    public int getRowCount(){
        return ofertas.size();
    }

    @Override
    public String getColumnName(int col){
        String nombre="";

        switch (col){
            case 0: nombre= "ID"; break;
            case 1: nombre= "Nombre"; break;
            case 2: nombre= "Nº Personas"; break;
            case 3: nombre= "Origen"; break;
            case 4: nombre= "Destino"; break;
            case 5: nombre= "Precio"; break;
            case 6: nombre= "Fecha Inicio"; break;
            case 7: nombre= "Fecha Fin"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col){
        Class clase=null;

        switch (col){
            case 0: clase= java.lang.Integer.class; break;
            case 1: clase= java.lang.String.class; break;
            case 2: clase= java.lang.Integer.class; break;
            case 3: clase= java.lang.String.class; break;
            case 4: clase= java.lang.String.class; break;
            case 5: clase= Float.class; break;
            case 6: clase= java.lang.String.class; break;
            case 7: clase= java.lang.String.class; break;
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
            case 0: resultado= ofertas.get(row).getIDPaquete(); break;
            case 1: resultado= ofertas.get(row).getNombre(); break;
            case 2: resultado= ofertas.get(row).getNumPersonas(); break;
            case 3: resultado= ofertas.get(row).getOrigen(); break;
            case 4: resultado= ofertas.get(row).getDestino(); break;
            case 5: resultado= ofertas.get(row).getPrecioOferta(); break;
            case 6: resultado= ofertas.get(row).getFechaInicio(); break;
            case 7: resultado= ofertas.get(row).getFechaFin(); break;
        }
        return resultado;
    }

    public void setFilas(java.util.List<Oferta> ofertas){
        this.ofertas=ofertas;
        fireTableDataChanged();
    }

    public Oferta obtenerOferta(int i){
        return this.ofertas.get(i);
    }
}
