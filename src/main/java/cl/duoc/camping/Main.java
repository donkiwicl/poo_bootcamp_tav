package cl.duoc.camping;

import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Sitio;

/**
 * Camping Bosque Nativo - DSY1102 Bootcamp TAV
 *
 * DÍA 2: clases encapsuladas.
 * Ahora los objetos se protegen solos: un dato inválido lanza una excepción
 * y el objeto no queda corrupto. (try/catch se ve en detalle el día 5.)
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Camping Bosque Nativo ===\n");

        Cliente ana = new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678");
        Sitio sitio = new Sitio("c-01", "Sitio junto al estero", 4, 18000);

        System.out.println("Cliente: " + ana);
        System.out.println("Sitio:   " + sitio);

        // Lectura con getters
        System.out.println("\nEl email de " + ana.getNombre() + " es " + ana.getEmail());
        System.out.println("¿El sitio admite 5 personas? " + sitio.admite(5));

        // Intento de dejar datos inválidos: ahora el objeto se defiende
        System.out.println("\n--- Intentos inválidos ---");
        try {
            ana.setEmail("sin-arroba");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        try {
            ana.setRut("12.345.678-9");
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }
        try {
            sitio.setCapacidad(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rechazado: " + e.getMessage());
        }

        System.out.println("\nEl cliente sigue intacto: " + ana);
        System.out.println("El sitio sigue intacto:   " + sitio);
    }
}
