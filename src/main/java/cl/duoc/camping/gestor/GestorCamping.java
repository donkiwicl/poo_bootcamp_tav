package cl.duoc.camping.gestor;

import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Clase gestora: administra las colecciones del camping.
 *
 * DÍA 3: CRUD con ArrayList.
 * El día 8 su trabajo pasa a los controladores de JavaFX.
 */
public class GestorCamping {

    private final ArrayList<Sitio> sitios = new ArrayList<>();
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    private final ArrayList<Reserva> reservas = new ArrayList<>();

    // ==================== SITIOS ====================

    /** Agrega un sitio si su código no existe. Devuelve true si lo agregó. */
    public boolean agregarSitio(Sitio sitio) {
        if (buscarSitio(sitio.getCodigo()) != null) {
            return false;
        }
        sitios.add(sitio);
        return true;
    }

    /** Búsqueda lineal por código. Devuelve null si no existe. */
    public Sitio buscarSitio(String codigo) {
        for (Sitio s : sitios) {
            if (s.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return s;
            }
        }
        return null;
    }

    public boolean eliminarSitio(String codigo) {
        Sitio s = buscarSitio(codigo);
        if (s == null || tieneReservas(s)) {
            return false;
        }
        return sitios.remove(s);
    }

    public ArrayList<Sitio> listarSitios() {
        return new ArrayList<>(sitios);   // copia: nadie modifica la lista interna desde afuera
    }

    // ==================== CLIENTES ====================

    public boolean agregarCliente(Cliente cliente) {
        if (buscarCliente(cliente.getRut()) != null) {
            return false;
        }
        clientes.add(cliente);
        return true;
    }

    public Cliente buscarCliente(String rut) {
        String rutNormalizado = rut.trim().toUpperCase();
        for (Cliente c : clientes) {
            if (c.getRut().equals(rutNormalizado)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Cliente> listarClientes() {
        return new ArrayList<>(clientes);
    }

    // ==================== RESERVAS ====================

    public Reserva crearReserva(String rut, String codigoSitio, LocalDate entrada, LocalDate salida, int personas) {
        Cliente c = buscarCliente(rut);
        if (c == null) {
            throw new IllegalArgumentException("No existe un cliente con RUT " + rut);
        }
        Sitio s = buscarSitio(codigoSitio);
        if (s == null) {
            throw new IllegalArgumentException("No existe el sitio " + codigoSitio);
        }
        Reserva r = new Reserva(c, s, entrada, salida, personas);
        reservas.add(r);
        return r;
    }

    public ArrayList<Reserva> listarReservas() {
        return new ArrayList<>(reservas);
    }

    private boolean tieneReservas(Sitio sitio) {
        for (Reserva r : reservas) {
            if (r.getSitio() == sitio) {
                return true;
            }
        }
        return false;
    }

    /** Datos de ejemplo para no partir de cero en cada ejecución. */
    public void cargarDatosDeEjemplo() {
        agregarSitio(new SitioCarpa("C-01", "Sitio junto al estero", 4, 18000, "pasto", false));
        agregarSitio(new SitioCarpa("C-02", "Sitio bajo los coigües", 6, 22000, "tierra", true));
        agregarSitio(new Cabana("K-01", "Los Arrayanes", 5, 45000, 2, true));
        agregarCliente(new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678"));
        agregarCliente(new Cliente("9.876.543-3", "Benjamín Soto", "bsoto@correo.cl", ""));
    }
}
