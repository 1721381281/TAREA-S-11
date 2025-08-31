
//Importacion de libreria 

import java.util.*;
 
public class ActividadCorregida {
   public static void main(String[] args) {
       // LISTA de nombres
       List<String> nombres = new ArrayList<>();
       nombres.add("Ana");
       nombres.add("Luis");
       nombres.add("Ana");
 
       /*Corrección: accedemos al índice 2 para obtener el tercer elemento
       el error encontrado en el codigo anterior, es que nos pide el indice numero 3 
       y este se encuentra fuera de rango de los indice*/
       
       System.out.println("Elemento en la tercera posición: " + nombres.get(2));
 
       // Corrección: usamos equals() para comparar el contenido de manera mas exacta que con condicional ==
       String buscado = new String("Luis");
       if (buscado.equals("Luis")) {
           System.out.println ("encontrado ");
       }
 
       // MAPA de teléfonos
       Map<String, String> telefonos = new HashMap<>();
       telefonos.put("Ana", "0991111111");
       telefonos.put("Luis", "0992222222");
       telefonos.put("Ana", "0993333333");
 
       // Corrección: verificamos si la clave existe para evitar un NullPointerException.
       String numeroBea = telefonos.get("Ana");
       if (numeroBea != null) {
           System.out.println("Bea: " + numeroBea);
       } else {
           System.out.println("Bea no se encuentra en el mapa.");
       }
 
       // Error de SET de inscritos (ahora sí maneja duplicados lógicos)
       Set<Alumno> inscritos = new HashSet<>();
       inscritos.add(new Alumno(1, "Ana"));
       inscritos.add(new Alumno(2, "Luis"));
       inscritos.add(new Alumno(1, "Ana")); // Este duplicado ya no se agregará
 
       System.out.println("Tamaño del Set: " + inscritos.size());
       System.out.println("Elementos del Set: " + inscritos);
   }
}
 
class Alumno {
   int id;
   String nombre;
 
   Alumno(int id, String nombre) {
       this.id = id;
       this.nombre = nombre;
   }
 
   @Override
   public String toString() {
       return "Alumno{id=" + id + ", nombre='" + nombre + "'}";
   }
 
   // Sobrescribimos equals() y hashCode() para la igualdad lógica
   @Override
   public boolean equals(Object o) {
       if (this == o) return true;
       if (o == null || getClass() != o.getClass()) return false;
       Alumno alumno = (Alumno) o;
       return id == alumno.id && Objects.equals(nombre, alumno.nombre);
   }
 
   @Override
   public int hashCode() {
       return Objects.hash(id, nombre);
   }
}
 
 