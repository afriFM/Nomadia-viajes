
package aplicacion;

/*
 * @authors Miguel, Antón, África
 */

public class Usuario {
    private final String DNI;
    private final String clave;
    private final String nombre;
    private final String telefono;
    private final String direccion;
    private final String correo;
    private final String iban;
    
    // Non me decido si usar un enum ou directamente un String.
    
    private final String tipo;

   public Usuario (String DNI, String clave, String nombre,String telefono, String direccion, String correo, String iban, String tipo){
    this.DNI=DNI;
    this.clave=clave;
    this.nombre=nombre;
    this.telefono=telefono;
    this.direccion=direccion;
    this.correo=correo;
    this.iban=iban;
    this.tipo=tipo;
   }

   public String getDNI(){return this.DNI;}
   public String getClave(){return this.clave;}
   public String getNombre(){return this.nombre;}
   public String getTelefono(){return this.telefono;}
   public String getDireccion(){return this.direccion;}
   public String getCorreo(){return this.correo;}
   public String getIBAN(){return this.iban;}
   public String getTipoUsuario(){return this.tipo;}

}
