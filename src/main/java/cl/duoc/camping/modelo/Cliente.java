package cl.duoc.camping.modelo;

/**
 * Cliente del Camping Bosque Nativo.
 *
 * DÍA 1: primera versión, todavía SIN encapsular.
 * Los atributos son públicos a propósito: cualquiera puede dejarlos
 * en un estado inválido (rut vacío, email sin @...).
 * El día 2 lo arreglamos con encapsulamiento y validaciones.
 */
public class Cliente {

    public String rut;
    public String nombre;
    public String email;
    public String telefono;

    public Cliente(String rut, String nombre, String email, String telefono) {
        this.rut = rut;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre + " (" + rut + ")");
        System.out.println("  Email: " + email + " | Teléfono: " + telefono);
    }
}
