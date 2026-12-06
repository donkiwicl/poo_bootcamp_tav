package cl.duoc.camping.gestor;

import cl.duoc.camping.excepciones.ReservaInvalidaException;
import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.ConServicioElectrico;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Clase gestora: administra las colecciones del camping.
 *
 * DÍA 3: CRUD con ArrayList.
 * DÍA 5: polimorfismo en listados y excepción propia al reservar.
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

    /** tipo: "Carpa" o "Cabaña". Usa getTipo(), que cada subclase responde a su manera. */
    public ArrayList<Sitio> listarSitiosPorTipo(String tipo) {
        ArrayList<Sitio> resultado = new ArrayList<>();
        for (Sitio s : sitios) {
            if (s.getTipo().equalsIgnoreCase(tipo)) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    /** Sitios que cumplen el contrato ConServicioElectrico y tienen luz. */
    public ArrayList<Sitio> listarSitiosConElectricidad() {
        ArrayList<Sitio> resultado = new ArrayList<>();
        for (Sitio s : sitios) {
            if (s instanceof ConServicioElectrico e && e.tieneElectricidad()) {
                resultado.add(s);
            }
        }
        return resultado;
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

    public Reserva crearReserva(String rut, String codigoSitio, LocalDate entrada, LocalDate salida, int personas)
            throws ReservaInvalidaException {
        Cliente c = buscarCliente(rut);
        if (c == null) {
            throw new ReservaInvalidaException("No existe un cliente con RUT " + rut);
        }
        Sitio s = buscarSitio(codigoSitio);
        if (s == null) {
            throw new ReservaInvalidaException("No existe el sitio " + codigoSitio);
        }
        if (!estaDisponible(s, entrada, salida)) {
            throw new ReservaInvalidaException("El sitio " + s.getCodigo() + " ya está reservado en esas fechas");
        }
        try {
            Reserva r = new Reserva(c, s, entrada, salida, personas);
            reservas.add(r);
            return r;
        } catch (IllegalArgumentException e) {
            // Traducimos el error de validación a una excepción del negocio
            throw new ReservaInvalidaException(e.getMessage());
        }
    }

    public boolean estaDisponible(Sitio sitio, LocalDate entrada, LocalDate salida) {
        for (Reserva r : reservas) {
            if (r.getSitio() == sitio && r.seCruzaCon(entrada, salida)) {
                return false;
            }
        }
        return true;
    }

    public int calcularIngresosTotales() {
        int total = 0;
        for (Reserva r : reservas) {
            total += r.calcularTotal();
        }
        return total;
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
        agregarSitio(new SitioCarpa("C-01", "Sitio junto al estero", 4, 18000, "pasto", false, false));
        agregarSitio(new SitioCarpa("C-02", "Sitio bajo los coigües", 6, 22000, "tierra", true, true));
        agregarSitio(new Cabana("K-01", "Los Arrayanes", 5, 45000, 2, true));
        agregarCliente(new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678"));
        agregarCliente(new Cliente("9.876.543-3", "Benjamín Soto", "bsoto@correo.cl", ""));
    }
}
