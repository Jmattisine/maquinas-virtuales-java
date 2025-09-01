// Importamos Scanner para leer entrada
import java.util.Scanner; // clase Scanner

// Clase que implementa el caso de estudio de la distribuidora
public class DeliveryApp { // inicio clase DeliveryApp
    public static void main(String[] args) { // método main
        Scanner sc = new Scanner(System.in); // lector de teclado

        // Entradas: total de compra y distancia (km)
        System.out.print("Ingrese el total de la compra en pesos: "); // pide total
        long totalCompra = sc.nextLong(); // lee total como número largo

        System.out.print("Ingrese la distancia de despacho en km: "); // pide distancia
        double distanciaKm = sc.nextDouble(); // lee distancia

        // Regla de negocio:
        // - Si total > 50000 y dentro de 20 km => despacho gratis
        // - Si 25000 <= total <= 49999 => $150 por km
        // - Si total < 25000 => $300 por km
        // Nota: “dentro de 20 km” se interpreta como distancia <= 20
        double costoDespacho; // variable para costo calculado

        if (totalCompra > 50000 && distanciaKm <= 20.0) { // evalúa gratuidad
            costoDespacho = 0.0; // gratis
        } else if (totalCompra >= 25000 && totalCompra <= 49999) { // tramo medio
            costoDespacho = 150.0 * distanciaKm; // $150 por km
        } else { // tramo menor a 25000
            costoDespacho = 300.0 * distanciaKm; // $300 por km
        }

        // Mostramos resultado
        System.out.println("\n--- CÁLCULO DE DESPACHO ---"); // separador
        System.out.println("Total compra: $" + totalCompra); // muestra total
        System.out.println("Distancia: " + distanciaKm + " km"); // muestra distancia
        System.out.println("Costo de despacho: $" + Math.round(costoDespacho)); // costo redondeado

        // Nota: el registro con cuenta Gmail no aplica a consola;
        // se documenta como alcance futuro (no funcional).

        sc.close(); // cierra scanner
    } // fin main
} // fin clase DeliveryApp
