
package aplicacion;

import java.sql.Timestamp;
import java.time.LocalDateTime;

/*
 * @authors Miguel, Antón, África
 */

public class Oferta extends Paquete{
    
    private Integer ID_Paquete;
    private float precio_Oferta;
    private Timestamp fecha_Inicio;
    private Timestamp fecha_Fin;
    private Integer cantidad;
    
    public Oferta(Integer ID_Paquete, Integer ID, String nombre, String origen, String destino, Integer num_Personas, float precioPaquete, float precio_min, float precio_max, float precio_Oferta, Timestamp fecha_Inicio, Timestamp fecha_Fin, Integer cantidad) {
        super(ID, nombre, origen, destino, num_Personas, precioPaquete, precio_min, precio_max);
        this.precio_Oferta = precio_Oferta;
        this.fecha_Inicio = fecha_Inicio;
        this.fecha_Fin = fecha_Fin;
        this.cantidad = cantidad;
        this.ID_Paquete = ID_Paquete;
    }
    
    @Override
    public Integer getID(){return super.getID();}
    @Override
    public String getNombre(){return super.getNombre();}
    @Override
    public String getOrigen(){return super.getOrigen();}
    @Override
    public String getDestino(){return super.getDestino();}
    @Override
    public Integer getNumPersonas(){return super.getNumPersonas();}
    @Override
    public float getPrecioMin(){return super.getPrecioMin();}
    @Override
    public float getPrecioMax(){return super.getPrecioMax();}
    
    public float getPrecioPaquete(){return super.getPrecio();}
    public float getPrecioOferta(){return this.precio_Oferta;}
    public Timestamp getFechaInicio(){return this.fecha_Inicio;}
    public Timestamp getFechaFin(){return this.fecha_Fin;}
    public Integer getCantidad(){return this.cantidad;}
    public Integer getIDPaquete(){return this.ID_Paquete;}
    
    public void setIDPaquete(Integer ID_Paquete){ this.ID_Paquete = ID_Paquete; }
    public void setPrecioOferta(float precio_Oferta){ this.precio_Oferta = precio_Oferta; }
    public void setFechaInicio(Timestamp fecha_Inicio){ this.fecha_Inicio = fecha_Inicio; }
    public void setFechaFin(Timestamp fecha_Fin){ this.fecha_Fin = fecha_Fin; }
    public void setCantidad(Integer cantidad){ this.cantidad = cantidad; }

}
