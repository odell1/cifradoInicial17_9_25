import java.util.Objects;

public class Persona {
   String nombre;
   int edad;

//Constructor!!!!    
   public Persona(String nombre, int edad) {
    this.nombre = nombre;
    this.edad = edad;
}



    public boolean mismoHash(Persona otra) {
        return this.hashCode() == otra.hashCode();
    }//mismoHash

   @Override
   public int hashCode() {
    return Objects.hash(this.nombre,this.edad);
   }//hashCode

   @Override
   public String toString() {
    return ("Persona: "+ this.nombre + " Edad: "+this.edad);
   }//toString 

   public String getNombre() {
    return nombre;
   }
   public void setNombre(String nombre) {
    this.nombre = nombre;
   }
   public int getEdad() {
    return edad;
   }
   public void setEdad(int edad) {
    this.edad = edad;
   } 
   
    


}//Persona
