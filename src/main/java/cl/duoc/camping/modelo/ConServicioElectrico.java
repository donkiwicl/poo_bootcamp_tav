package cl.duoc.camping.modelo;

/**
 * Capacidad que tienen algunos sitios: ofrecer electricidad.
 *
 * DÍA 5: una interfaz es un CONTRATO. Quien la implementa promete
 * tener estos métodos. No importa si es carpa o cabaña.
 */
public interface ConServicioElectrico {

    /** ¿El sitio tiene electricidad disponible? */
    boolean tieneElectricidad();

    /** Recargo por noche por el uso de electricidad. */
    int recargoElectrico();
}
