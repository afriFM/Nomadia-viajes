
package gui;

import aplicacion.Oferta;
import javax.swing.JOptionPane;
import java.sql.Timestamp;
import javax.swing.table.AbstractTableModel;

/*
 * @authors Miguel, Antón, África
 */

public class ModeloTablaGestionOfertas extends AbstractTableModel {
    
    private java.util.List<Oferta> ofertas;
    
    public ModeloTablaGestionOfertas(){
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
    public boolean isCellEditable(int row, int col) {
        switch (col) {
            case 0:
                Object valor = getValueAt(row, 1);
                if (valor instanceof String) {
                    String texto = ((String) valor).trim();
                    return texto.isEmpty();
                }
                return true;

            case 1:
                return false;
                
            case 2:
                return false;
            
            case 3:
                return false;
                
            case 4:
                return false;

            default:
                return true;
        }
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
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) { 

        Oferta oferta = ofertas.get(rowIndex); 

        try { 

            switch (columnIndex) { 

                case 0:

                    oferta.setIDPaquete(Integer.valueOf(aValue.toString())); 

                    break; 

                case 1:

                    // Non se chegaría a usar nunca

                    break; 

                case 2:

                    // Non se chegaría a usar nunca

                    break; 

                case 3:
                    
                    // Non se chegaría a usar nunca 

                    break;
                
                case 4:

                    // Non se chegaría a usar nunca

                    break;
                    
                case 5:

                    oferta.setPrecioOferta(Float.parseFloat(aValue.toString())); 

                    break; 
                    
                case 6: // Fecha inicio (Timestamp) 

                    oferta.setFechaInicio(Timestamp.valueOf(aValue.toString())); 

                    break; 
                
                case 7: // Fecha inicio (Timestamp) 

                    oferta.setFechaFin(Timestamp.valueOf(aValue.toString())); 

                    break; 
                    
            } 

            fireTableCellUpdated(rowIndex, columnIndex); 

        } catch (Exception e) { 

            // COMO UN USUARIO DA APLICACION PODERIA ESTAR A METADE DA EDICION, NON O MOLESTAREMOS CON MENSAXES DE EXCEPCION MENTRES EDITA
            // PERO SI QUE SE COMPROBARÁ SE O FORMATO É CORRECTO CANDO TERMINE DE EDITAR E QUEIRA GARDAR OS CAMBIOS
                    
        } 

    } 
    
    public void agregarFilaVacia(){
        ofertas.add(new Oferta(null, null, null, null, null, null, -1, -1, -1, -1, null, null, null));
        fireTableRowsInserted(ofertas.size()-1,ofertas.size()-1);
    }

    public void setFilas(java.util.List<Oferta> ofertas){
        this.ofertas=ofertas;
        fireTableDataChanged();
    }

    public Oferta obtenerOferta(int i){
        return this.ofertas.get(i);
    }
    
    public java.util.List<Oferta> getOfertas(){
        return this.ofertas;
    }
    
    public void eliminarOferta(int row){
        if(row >= 0 && row < ofertas.size()){
            ofertas.remove(row);
            fireTableRowsDeleted(row,row);
        }
    }
    
}