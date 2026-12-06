package cl.duoc.camping.modelo;

/**
 * Un sitio arrendable del camping.
 *
 * DÍA 4: clase ABSTRACTA. No existe "un sitio" a secas:
 * existe un SitioCarpa o una Cabana. Cada subclase sabe calcular su tarifa.
 */
public abstract class Sitio {

    private String codigo;          // ej: "C-01"
    private String nombre;          // ej: "Sitio junto al estero"
    private int capacidad;          // personas
    private int tarifaBaseNoche;    // pesos chilenos

    public Sitio(String codigo, String nombre, int capacidad, int tarifaBaseNoche) {
        setCodigo(codigo);
        setNombre(nombre);
        setCapacidad(capacidad);
        setTarifaBaseNoche(tarifaBaseNoche);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getTarifaBaseNoche() {
        return tarifaBaseNoche;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del sitio es obligatorio");
        }
        this.nombre = nombre.trim();
    }

    public void setCapacidad(int capacidad) {
        if (capacidad < 1 || capacidad > 12) {
            throw new IllegalArgumentException("La capacidad debe estar entre 1 y 12 personas");
        }
        this.capacidad = capacidad;
    }

    public void setTarifaBaseNoche(int tarifaBaseNoche) {
        if (tarifaBaseNoche <= 0) {
            throw new IllegalArgumentException("La tarifa debe ser mayor que cero");
        }
        this.tarifaBaseNoche = tarifaBaseNoche;
    }

    /** Cada subclase define cómo se calcula su tarifa por noche. */
    public abstract int calcularTarifaNoche();

    /** "Carpa" o "Cabaña". */
    public abstract String getTipo();

    public boolean admite(int personas) {
        return personas >= 1 && personas <= capacidad;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + getTipo() + ": " + nombre + " - capacidad " + capacidad
                + " - $" + calcularTarifaNoche() + " por noche";
    }
}
