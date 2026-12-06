package cl.duoc.camping.excepciones;

/**
 * Excepción propia del negocio.
 *
 * DÍA 5: extiende Exception, por lo tanto es "checked":
 * el compilador obliga a capturarla (try/catch) o declararla (throws).
 */
public class ReservaInvalidaException extends Exception {

    public ReservaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
