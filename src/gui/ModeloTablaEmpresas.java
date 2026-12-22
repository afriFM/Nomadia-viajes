
package gui;

import aplicacion.Empresa;
import javax.swing.table.AbstractTableModel;

/*
 * @authors Miguel, Antón, África
 */

public class ModeloTablaEmpresas extends AbstractTableModel{
    
    private java.util.List<Empresa> empresas;
    
    public ModeloTablaEmpresas(){
        this.empresas = new java.util.ArrayList<>();
    }
    
    @Override
    public int getColumnCount(){
        return 2;
    }

    @Override
    public int getRowCount(){
        return empresas.size();
    }

    @Override
    public String getColumnName(int col){
        String nombre="";

        switch (col){
            case 0: nombre= "CIF"; break;
            case 1: nombre= "Nombre"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col){
        Class clase=null;

        switch (col){
            case 0: clase= java.lang.String.class; break;
            case 1: clase= java.lang.String.class; break;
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
            case 0: resultado= empresas.get(row).getCIF(); break;
            case 1: resultado= empresas.get(row).getNombre(); break;
        }
        return resultado;
    }

    public void setFilas(java.util.List<Empresa> empresas){
        this.empresas=empresas;
        fireTableDataChanged();
    }

    public Empresa obtenerEmpresa(int i){
        return this.empresas.get(i);
    }
    
    public void anhadirEmpresa(Empresa empresa){
        this.empresas.add(empresa);
       fireTableRowsInserted(this.empresas.size() - 1, this.empresas.size() - 1);
    }
    
    public void eliminarEmpresa(int row){
        this.empresas.remove(row);
        fireTableRowsDeleted(row, row);
    }
    
    public java.util.List<Empresa> getEmpresas(){
        return this.empresas;
    }
    
}
