
package aplicacion;

/*
 * @authors Miguel, Antón, África
 */

public class Paquete {
    private final Integer ID;
    private final String nombre;
    private final String origen;
    private final String destino;
    private final Integer num_Personas;
    private final float precio;
    private final float precio_min;
    private final float precio_max;
    
    // Asegurarse de que se inserten valores nulos/inválidos cuando no se conozca el valor de un atributo, para poder filtrar condiciones correctamente dentro de las consultas SQL.
    // Para clases, utilizamos null para indicar que está vacío. Como float es tipo de dato primitivo, si está vacío utilizaremos -1 como valor inválido por defecto (porque no puede ser null).
    public Paquete(Integer ID, String nombre, String origen, String destino, Integer num_Personas, float precio, float precio_min, float precio_max){
        this.ID = ID;
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.num_Personas = num_Personas;
        this.precio = precio;
        this.precio_min = precio_min;
        this.precio_max = precio_max;
    }
    
    public Integer getID(){return this.ID;}
    public String getNombre(){return this.nombre;}
    public String getOrigen(){return this.origen;}
    public String getDestino(){return this.destino;}
    public Integer getNumPersonas(){return this.num_Personas;}
    public float getPrecio(){return this.precio;}
    public float getPrecioMin(){return this.precio_min;}
    public float getPrecioMax(){return this.precio_max;}
    
}
