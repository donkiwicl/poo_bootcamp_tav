package cl.duoc.camping.modelo;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;

/**
 * Reserva de un sitio por un cliente.
 *
 * DÍA 3: composición. Una Reserva TIENE un Cliente y TIENE un Sitio.
 * DÍA 5: el total suma el recargo eléctrico si el sitio implementa ConServicioElectrico.
 * DÍA 10: cálculos también como métodos static, para estimar antes de reservar.
 */
public class Reserva {

    public static final double RECARGO_TEMPORADA_ALTA = 0.20;

    private static int siguienteId = 1;

    private final int id;
    private Cliente cliente;
    private Sitio sitio;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int personas;

    public Reserva(Cliente cliente, Sitio sitio, LocalDate fechaEntrada, LocalDate fechaSalida, int personas) {
        this(siguienteId, cliente, sitio, fechaEntrada, fechaSalida, personas);
    }

    /** Constructor con id conocido (se usa al leer desde archivo o base de datos). */
    public Reserva(int id, Cliente cliente, Sitio sitio, LocalDate fechaEntrada, LocalDate fechaSalida, int personas) {
        if (cliente == null || sitio == null) {
            throw new IllegalArgumentException("La reserva necesita cliente y sitio");
        }
        if (fechaEntrada == null || fechaSalida == null || !fechaSalida.isAfter(fechaEntrada)) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la de entrada");
        }
        if (!sitio.admite(personas)) {
            throw new IllegalArgumentException("El sitio " + sitio.getCodigo()
                    + " admite máximo " + sitio.getCapacidad() + " personas");
        }
        this.id = id;
        this.cliente = cliente;
        this.sitio = sitio;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.personas = personas;
        if (id >= siguienteId) {
            siguienteId = id + 1;
        }
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Sitio getSitio() {
        return sitio;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public int getPersonas() {
        return personas;
    }

    public long calcularNoches() {
        return ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
    }

    /** Diciembre, enero y febrero son temporada alta. */
    public boolean esTemporadaAlta() {
        return esTemporadaAlta(fechaEntrada);
    }

    /** Tarifa de una noche incluyendo electricidad, si corresponde. */
    public int calcularTarifaNocheConServicios() {
        return calcularTarifaNocheConServicios(sitio);
    }

    /** true si esta reserva ocupa el sitio en alguna noche del rango [entrada, salida). */
    public boolean seCruzaCon(LocalDate entrada, LocalDate salida) {
        return entrada.isBefore(fechaSalida) && salida.isAfter(fechaEntrada);
    }

    public int calcularTotal() {
        return calcularTotal(sitio, fechaEntrada, fechaSalida);
    }

    // ---------- cálculos estáticos: sirven para estimar sin crear la reserva (día 10) ----------

    public static boolean esTemporadaAlta(LocalDate fecha) {
        Month mes = fecha.getMonth();
        return mes == Month.DECEMBER || mes == Month.JANUARY || mes == Month.FEBRUARY;
    }

    public static int calcularTarifaNocheConServicios(Sitio sitio) {
        int tarifa = sitio.calcularTarifaNoche();               // polimorfismo: carpa o cabaña
        if (sitio instanceof ConServicioElectrico electrico) {  // ¿cumple el contrato?
            tarifa += electrico.recargoElectrico();
        }
        return tarifa;
    }

    public static int calcularTotal(Sitio sitio, LocalDate entrada, LocalDate salida) {
        long noches = ChronoUnit.DAYS.between(entrada, salida);
        double total = calcularTarifaNocheConServicios(sitio) * noches;
        if (esTemporadaAlta(entrada)) {
            total = total * (1 + RECARGO_TEMPORADA_ALTA);
        }
        return (int) Math.round(total);
    }

    @Override
    public String toString() {
        return "Reserva #" + id + ": " + cliente.getNombre() + " en " + sitio.getCodigo()
                + " del " + fechaEntrada + " al " + fechaSalida
                + " (" + calcularNoches() + " noches, " + personas + " personas) - total $" + calcularTotal();
    }
}
