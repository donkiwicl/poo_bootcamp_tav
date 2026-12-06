package cl.duoc.camping;

import cl.duoc.camping.excepciones.ReservaInvalidaException;
import cl.duoc.camping.gestor.GestorCamping;
import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.ConServicioElectrico;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Camping Bosque Nativo - DSY1102 Bootcamp TAV
 *
 * DÍA 4: el menú crea SitioCarpa o Cabana según lo que elija el usuario.
 * DÍA 5: listados polimórficos y manejo de ReservaInvalidaException.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final GestorCamping gestor = new GestorCamping();

    public static void main(String[] args) {
        gestor.cargarDatosDeEjemplo();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            try {
                switch (opcion) {
                    case 1 -> listarSitios();
                    case 2 -> agregarSitio();
                    case 3 -> buscarSitio();
                    case 4 -> eliminarSitio();
                    case 5 -> registrarCliente();
                    case 6 -> listarClientes();
                    case 7 -> crearReserva();
                    case 8 -> listarReservas();
                    case 9 -> listarPorTipo();
                    case 10 -> listarConElectricidad();
                    case 0 -> System.out.println("¡Hasta pronto!");
                    default -> System.out.println("Opción no válida");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Camping Bosque Nativo ===");
        System.out.println("1. Listar sitios");
        System.out.println("2. Agregar sitio");
        System.out.println("3. Buscar sitio");
        System.out.println("4. Eliminar sitio");
        System.out.println("5. Registrar cliente");
        System.out.println("6. Listar clientes");
        System.out.println("7. Crear reserva");
        System.out.println("8. Listar reservas");
        System.out.println("9. Listar sitios por tipo");
        System.out.println("10. Sitios con electricidad");
        System.out.println("0. Salir");
    }

    // ---------- opciones ----------

    private static void listarSitios() {
        for (Sitio s : gestor.listarSitios()) {
            System.out.println(s);
        }
    }

    private static void agregarSitio() {
        int tipo = leerEntero("Tipo (1 = carpa, 2 = cabaña): ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo no válido");
            return;
        }
        String codigo = leerTexto("Código: ");
        String nombre = leerTexto("Nombre: ");
        int capacidad = leerEntero("Capacidad: ");
        int tarifa = leerEntero("Tarifa base por noche: ");

        Sitio nuevo;   // variable del tipo PADRE...
        if (tipo == 1) {
            String suelo = leerTexto("Tipo de suelo (pasto/tierra/arena): ");
            boolean sombra = leerTexto("¿Tiene sombra? (s/n): ").trim().equalsIgnoreCase("s");
            boolean enchufe = leerTexto("¿Tiene enchufe? (s/n): ").trim().equalsIgnoreCase("s");
            nuevo = new SitioCarpa(codigo, nombre, capacidad, tarifa, suelo, sombra, enchufe);   // ...objeto de la subclase
        } else {
            int dormitorios = leerEntero("Dormitorios: ");
            boolean cocina = leerTexto("¿Tiene cocina? (s/n): ").trim().equalsIgnoreCase("s");
            nuevo = new Cabana(codigo, nombre, capacidad, tarifa, dormitorios, cocina);
        }
        System.out.println(gestor.agregarSitio(nuevo) ? "Sitio agregado" : "Ya existe un sitio con ese código");
    }

    private static void buscarSitio() {
        Sitio s = gestor.buscarSitio(leerTexto("Código: "));
        System.out.println(s != null ? s : "No encontrado");
    }

    private static void eliminarSitio() {
        boolean ok = gestor.eliminarSitio(leerTexto("Código: "));
        System.out.println(ok ? "Sitio eliminado" : "No existe o tiene reservas");
    }

    private static void registrarCliente() {
        Cliente c = new Cliente(leerTexto("RUT: "), leerTexto("Nombre: "),
                leerTexto("Email: "), leerTexto("Teléfono (opcional): "));
        System.out.println(gestor.agregarCliente(c) ? "Cliente registrado" : "Ya existe ese RUT");
    }

    private static void listarClientes() {
        for (Cliente c : gestor.listarClientes()) {
            System.out.println(c);
        }
    }

    private static void crearReserva() {
        String rut = leerTexto("RUT del cliente: ");
        String codigo = leerTexto("Código del sitio: ");
        LocalDate entrada = leerFecha("Fecha de entrada (AAAA-MM-DD): ");
        LocalDate salida = leerFecha("Fecha de salida (AAAA-MM-DD): ");
        int personas = leerEntero("Personas: ");
        try {
            Reserva r = gestor.crearReserva(rut, codigo, entrada, salida, personas);
            System.out.println("Creada: " + r);
        } catch (ReservaInvalidaException e) {
            System.out.println("No se pudo reservar: " + e.getMessage());
        }
    }

    private static void listarReservas() {
        if (gestor.listarReservas().isEmpty()) {
            System.out.println("No hay reservas");
        }
        for (Reserva r : gestor.listarReservas()) {
            System.out.println(r);
        }
        System.out.println("Ingresos totales: $" + gestor.calcularIngresosTotales());
    }

    private static void listarPorTipo() {
        String tipo = leerEntero("Tipo (1 = carpa, 2 = cabaña): ") == 1 ? "Carpa" : "Cabaña";
        for (Sitio s : gestor.listarSitiosPorTipo(tipo)) {
            System.out.println(s);
        }
    }

    private static void listarConElectricidad() {
        for (Sitio s : gestor.listarSitiosConElectricidad()) {
            // Sabemos que cumple la interfaz: hacemos el cast seguro
            ConServicioElectrico e = (ConServicioElectrico) s;
            System.out.println(s.getCodigo() + " " + s.getNombre() + " - recargo eléctrico $" + e.recargoElectrico());
        }
    }

    // ---------- lectura segura ----------

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje).trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero");
            }
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                return LocalDate.parse(leerTexto(mensaje).trim());
            } catch (DateTimeParseException e) {
                System.out.println("Formato esperado: AAAA-MM-DD");
            }
        }
    }
}
