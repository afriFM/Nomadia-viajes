
package aplicacion;

/*
 * @authors Miguel, Antón, África
 */

public class Empresa {
    
    private final String CIF;
    private final String nombre;
    // ATRIBUTOS QUE NON FARIAN FALTA NA NOSA IMPLEMENTACION, PERO QUEDAN POR AHI POR SI ACASO
    
    /*
    private String Ubicacion;
    private String Telefono;
    private String Correo;
    private String IBAN;
    private boolean Aerolinea = false;
    private String tipoAerolinea;
    private boolean Actividad = false;
    private String tipoActividad;
    private boolean Hotel = false;
    private Integer Estrellas;
    private boolean Operador_Transporte = false;
    private String Medio_Transporte;
    private boolean Restaurante = false;
    private String Tipo_Comida;
    */
    
    public Empresa(String CIF, String Nombre){
        this.CIF = CIF;
        this.nombre = Nombre;
    }
    
    public String getCIF(){return this.CIF;}
    public String getNombre(){return this.nombre;}
    
}
