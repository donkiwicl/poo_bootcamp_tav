package cl.duoc.camping.modelo;

/**
 * Cabaña del camping.
 *
 * DÍA 4: subclase de Sitio.
 * (Sin ñ en el nombre de la clase: se evitan problemas de codificación.)
 * DÍA 5: implementa ConServicioElectrico (todas las cabañas tienen luz).
 */
public class Cabana extends Sitio implements ConServicioElectrico {

    public static final int RECARGO_POR_DORMITORIO_ADICIONAL = 8000;
    public static final int RECARGO_COCINA = 10000;
    public static final int RECARGO_ELECTRICO_POR_DORMITORIO = 2000;

    private int dormitorios;
    private boolean conCocina;

    public Cabana(String codigo, String nombre, int capacidad, int tarifaBaseNoche,
                  int dormitorios, boolean conCocina) {
        super(codigo, nombre, capacidad, tarifaBaseNoche);
        setDormitorios(dormitorios);
        this.conCocina = conCocina;
    }

    public int getDormitorios() {
        return dormitorios;
    }

    public void setDormitorios(int dormitorios) {
        if (dormitorios < 1 || dormitorios > 4) {
            throw new IllegalArgumentException("Una cabaña tiene entre 1 y 4 dormitorios");
        }
        this.dormitorios = dormitorios;
    }

    public boolean isConCocina() {
        return conCocina;
    }

    public void setConCocina(boolean conCocina) {
        this.conCocina = conCocina;
    }

    // ----- ConServicioElectrico -----

    @Override
    public boolean tieneElectricidad() {
        return true;
    }

    @Override
    public int recargoElectrico() {
        return dormitorios * RECARGO_ELECTRICO_POR_DORMITORIO;
    }

    // ----- Sitio -----

    @Override
    public int calcularTarifaNoche() {
        int tarifa = getTarifaBaseNoche() + (dormitorios - 1) * RECARGO_POR_DORMITORIO_ADICIONAL;
        if (conCocina) {
            tarifa += RECARGO_COCINA;
        }
        return tarifa;
    }

    @Override
    public String getTipo() {
        return "Cabaña";
    }

    @Override
    public String toString() {
        return super.toString() + " - " + dormitorios + " dormitorio(s)" + (conCocina ? ", con cocina" : "");
    }
}
