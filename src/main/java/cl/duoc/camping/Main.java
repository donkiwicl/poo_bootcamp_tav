package cl.duoc.camping;

import cl.duoc.camping.modelo.Cliente;

/**
 * Camping Bosque Nativo - DSY1102 Bootcamp TAV
 *
 * DÍA 1: repaso de sintaxis Java usando el caso.
 *  - variables y tipos
 *  - condicionales (temporada alta / baja)
 *  - ciclos (detalle noche a noche)
 *  - primer objeto: Cliente
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Camping Bosque Nativo ===");

        // 1. Variables y tipos
        String nombreCamping = "Bosque Nativo";
        int capacidadSitio = 4;          // personas
        int tarifaBaseNoche = 18000;     // pesos chilenos
        int noches = 3;
        int personas = 3;
        boolean temporadaAlta = true;    // temporada de verano

        System.out.println("Camping: " + nombreCamping);

        // 2. Condicionales: validar capacidad
        if (personas > capacidadSitio) {
            System.out.println("Error: el sitio admite máximo " + capacidadSitio + " personas.");
            return;
        }

        // 3. Condicionales: recargo de temporada alta (+20%)
        int tarifaNoche = tarifaBaseNoche;
        if (temporadaAlta) {
            tarifaNoche = (int) (tarifaBaseNoche * 1.2);
        }

        // 4. Ciclos: detalle noche a noche
        int total = 0;
        for (int i = 1; i <= noches; i++) {
            total += tarifaNoche;
            System.out.println("Noche " + i + ": $" + tarifaNoche + " (acumulado $" + total + ")");
        }
        System.out.println("Total estadía: $" + total);

        // 5. Primer objeto del caso
        Cliente cliente = new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678");
        cliente.mostrarDatos();

        // 6. Problema para el día 2: nada impide esto...
        cliente.email = "sin-arroba";
        cliente.rut = "";
        System.out.println("\nDespués de modificar sin control:");
        cliente.mostrarDatos();
        System.out.println("¿Cómo evitamos datos inválidos? -> Día 2: encapsulamiento.");
    }
}
