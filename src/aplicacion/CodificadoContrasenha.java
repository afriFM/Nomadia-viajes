
package aplicacion;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/*
 * @authors Miguel, Antón, África
 */

public class CodificadoContrasenha {

    // Parámetros de la derivación PBKDF2
    private static final int ITERATIONS = 100_000;
    private static final int KEY_LENGTH = 128; // bits
    private static final String ALGORITMO = "AES";
    private static final byte[] SALT = "SaltParaDerivar!".getBytes(); // 16 bytes de salt fijo (puedes cambiarlo)

    // Deriva una clave AES válida desde una contraseña maestra
    private static SecretKeySpec generarClaveAES(String clave) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), SALT, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] keyBytes = factory.generateSecret(spec).getEncoded();
        return new SecretKeySpec(keyBytes, ALGORITMO);
    }

    // Codifica (cifra) una contraseña usando una clave maestra
    public static String contrasenhaCodificada(String contrasenha) throws Exception {
        SecretKeySpec keySpec = generarClaveAES("miClaveSegura"); // Cambia esta clave si quieres
        Cipher cipher = Cipher.getInstance(ALGORITMO);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        byte[] cifrado = cipher.doFinal(contrasenha.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(cifrado);
    }

    // Decodifica (descifra) una contraseña codificada con la misma clave maestra
    public static String contrasenhaOriginal(String contrasenhaCodificada) throws Exception {
        SecretKeySpec keySpec = generarClaveAES("miClaveSegura");
        Cipher cipher = Cipher.getInstance(ALGORITMO);
        cipher.init(Cipher.DECRYPT_MODE, keySpec);
        byte[] descifrado = cipher.doFinal(Base64.getDecoder().decode(contrasenhaCodificada));
        return new String(descifrado, "UTF-8");
    }
}


