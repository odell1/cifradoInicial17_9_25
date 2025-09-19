/* Ejemplo de cifrado Simétrico, Asimétrico y Función Hash */

import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class App {


    public static void main(String[] args) throws Exception {

        Persona p1=new Persona("Judas", 33);
        System.out.println(p1.toString());
        System.out.println(p1.hashCode());

        Persona p2=new Persona("JudasIscariote", 33);
        System.out.println(p2.toString());
        System.out.println(p2.hashCode());


        System.out.println(p1.mismoHash(p2));

        String mensajeOriginal="Vivan los feos. Y ciframos cuando hablamos con parejas guapas";
        System.out.println("Empezando el ejemplo. ");
        System.out.println("Mensaje original: " + mensajeOriginal);
        System.out.println();

        //1. Cifrado Simétrico con AES
        System.out.println("Cifrado Simétrico con AES ");
        ejemploCifradoSimetrico(mensajeOriginal);
        System.out.println();

        //2. Cifrado Asimétrico con RSA
        System.out.println("Cifrado Asimétrico con RSA ");
        ejemploCifradoAsimetrico(mensajeOriginal);
        System.out.println();

        //3. Función Hash
        System.out.println("Función Hash ");
        ejemploFuncionHash(mensajeOriginal);
        System.out.println();

    }//main


////////////////
/// ejemploFuncionHash 
/// ////////////
    private static void ejemploFuncionHash(String mensaje) throws Exception  {

        MessageDigest digest=MessageDigest.getInstance("SHA-256");
        byte[] hash=digest.digest(mensaje.getBytes(StandardCharsets.UTF_8));

        //convertimos en hexadecimal
        StringBuilder hexString=new StringBuilder();
        for(byte b:hash){
            String hex=Integer.toHexString(0xff & b);//Es así porque el mundo me hizo así
            hexString.append(hex);
        }//for

        //escupimos el resultado
        System.out.println("Hash SHA-256 (hex) "+hexString.toString());

        //Comprobamos la integridad
        byte[] hash2=digest.digest(mensaje.getBytes(StandardCharsets.UTF_8));
        boolean esIgual=MessageDigest.isEqual(hash, hash2);
        System.out.println("Verificamos la integridad " + (esIgual ? "Válido" : "Inválido"));
    }//ejemploFuncionHash

////////////////
/// ejemploCifradoAsimetrico 
/// ////////////
private static void ejemploCifradoAsimetrico(String mensaje) throws Exception {
       
    // 1 Generamos la pareja de claves. 
        // Ponemos el generador con los parámetros
    KeyPairGenerator keyPairGen=KeyPairGenerator.getInstance("RSA");
    keyPairGen.initialize(2048);
        //Generamos las claves
    KeyPair keyPair=keyPairGen.generateKeyPair();
        //Cogemos las claves
    PublicKey clavePublica=keyPair.getPublic();
    PrivateKey clavePrivada=keyPair.getPrivate();

    // 2 Ciframos con la clave pública
    Cipher cipher=Cipher.getInstance("RSA");
    cipher.init(Cipher.ENCRYPT_MODE, clavePublica);
    byte[] mensajeCifrado=cipher.doFinal(mensaje.getBytes(StandardCharsets.UTF_8));

    // 3 Desciframos con la clave privada
    cipher.init(Cipher.DECRYPT_MODE, clavePrivada);
    byte[] mensajeDescifrado=cipher.doFinal(mensajeCifrado);

    // Escupimos el resultado
    System.out.println("Usando RSA!!!!");
    System.out.println("Mensaje original: "+ mensaje);
   System.out.println("Mensaje cifrado (base64):   "+ Base64.getEncoder().encodeToString(mensajeCifrado));
    System.out.println("Mensaje descifrado     " + new String(mensajeDescifrado, StandardCharsets.UTF_8));



}//ejemploCifradoAsimetrico


    ////////////////
/// ejemploCifradoSimetrico 
/// ////////////
    private static void ejemploCifradoSimetrico(String mensaje) throws Exception {
    //1º Generamos una clave
    KeyGenerator keyGen=KeyGenerator.getInstance("AES");
    keyGen.init(256);// Clave de 256 bits
    SecretKey secretKey=keyGen.generateKey();

    //2º Ciframos 
    Cipher cipher=Cipher.getInstance("AES");
    cipher.init(Cipher.ENCRYPT_MODE, secretKey);
    byte[] mensajeCifrado=cipher.doFinal(mensaje.getBytes(StandardCharsets.UTF_8));
    
    //3º Desciframos
    cipher.init(cipher.DECRYPT_MODE, secretKey);
    byte[] mensajeDescifrado=cipher.doFinal(mensajeCifrado);

    //Imprimimos los resultados obtenidos
    System.out.println("Imprimiendo resultados:  ");
    System.out.println("Mensaje cifrado (base64):   "+ Base64.getEncoder().encodeToString(mensajeCifrado));
    System.out.println("Mensaje descifrado     " + new String(mensajeDescifrado, StandardCharsets.UTF_8));

    }//ejemploCifradoSimetrico


}//App
