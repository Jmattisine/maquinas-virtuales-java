// Importamos Scanner para leer desde teclado
import java.util.Scanner; // importa la clase Scanner

// Declaramos la clase pública Main (nombre del archivo: Main.java)
public class Main { // inicio clase Main
    // Punto de entrada del programa
    public static void main(String[] args) { // método main
        // Creamos un lector de entrada estándar (teclado)
        Scanner sc = new Scanner(System.in); // instancia Scanner

        // Declaramos variables requeridas
        String marca;            // almacena la marca del vehículo
        String modelo;           // almacena el modelo del vehículo
        int cilindrada;          // almacena cilindrada (numérico)
        String combustible;      // almacena tipo de combustible
        int capacidadPasajeros;  // almacena capacidad en pasajeros

        // Solicitamos y leemos cada dato
        System.out.print("Ingrese la marca del vehículo: "); // pide marca
        marca = sc.nextLine(); // lee marca

        System.out.print("Ingrese el modelo del vehículo: "); // pide modelo
        modelo = sc.nextLine(); // lee modelo

        System.out.print("Ingrese la cilindrada (solo números): "); // pide cilindrada
        cilindrada = sc.nextInt(); // lee cilindrada como int
        sc.nextLine(); // limpia el buffer de salto de línea pendiente

        System.out.print("Ingrese el tipo de combustible: "); // pide combustible
        combustible = sc.nextLine(); // lee combustible

        System.out.print("Ingrese la capacidad en pasajeros: "); // pide capacidad
        capacidadPasajeros = sc.nextInt(); // lee capacidad

        // Mostramos salida exactamente en el formato solicitado
        System.out.println("\n--- RESULTADOS ---"); // separador visual
        System.out.println("La marca que ha ingresado es: " + marca); // salida marca
        System.out.println("El modelo que ha ingresado es: " + modelo); // salida modelo
        System.out.println("La cilindrada que ha ingresado es: " + cilindrada); // salida cilindrada
        System.out.println("El tipo de combustible es: " + combustible); // salida combustible
        System.out.println("Tiene una capacidad de " + capacidadPasajeros + " pasajeros."); // salida capacidad

        // Cerramos el Scanner
        sc.close(); // libera recursos del lector
    } // fin método main
} // fin clase Main
