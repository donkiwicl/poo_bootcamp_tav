package cl.duoc.camping.modelo;

/**
 * Sitio para instalar carpa.
 *
 * DÍA 4: subclase de Sitio. Hereda código, nombre, capacidad y tarifa base,
 * y agrega lo propio de un sitio de carpa.
 * DÍA 5: implementa ConServicioElectrico (solo si tiene enchufe).
 */
public class SitioCarpa extends Sitio implements ConServicioElectrico {

    public static final int RECARGO_SOMBRA = 3000;
    public static final int RECARGO_ENCHUFE = 4000;

    private String tipoSuelo;     // pasto, tierra o arena
    private boolean conSombra;
    private boolean conEnchufe;

    public SitioCarpa(String codigo, String nombre, int capacidad, int tarifaBaseNoche,
                      String tipoSuelo, boolean conSombra, boolean conEnchufe) {
        super(codigo, nombre, capacidad, tarifaBaseNoche);   // primero el "padre"
        setTipoSuelo(tipoSuelo);
        this.conSombra = conSombra;
        this.conEnchufe = conEnchufe;
    }

    public String getTipoSuelo() {
        return tipoSuelo;
    }

    public void setTipoSuelo(String tipoSuelo) {
        if (tipoSuelo == null) {
            throw new IllegalArgumentException("El tipo de suelo es obligatorio");
        }
        String t = tipoSuelo.trim().toLowerCase();
        if (!t.equals("pasto") && !t.equals("tierra") && !t.equals("arena")) {
            throw new IllegalArgumentException("Tipo de suelo inválido: use pasto, tierra o arena");
        }
        this.tipoSuelo = t;
    }

    public boolean isConSombra() {
        return conSombra;
    }

    public void setConSombra(boolean conSombra) {
        this.conSombra = conSombra;
    }

    public boolean isConEnchufe() {
        return conEnchufe;
    }

    public void setConEnchufe(boolean conEnchufe) {
        this.conEnchufe = conEnchufe;
    }

    // ----- ConServicioElectrico -----

    @Override
    public boolean tieneElectricidad() {
        return conEnchufe;
    }

    @Override
    public int recargoElectrico() {
        return conEnchufe ? RECARGO_ENCHUFE : 0;
    }

    // ----- Sitio -----

    @Override
    public int calcularTarifaNoche() {
        return getTarifaBaseNoche() + (conSombra ? RECARGO_SOMBRA : 0);
    }

    @Override
    public String getTipo() {
        return "Carpa";
    }

    @Override
    public String toString() {
        return super.toString() + " - suelo de " + tipoSuelo + (conSombra ? ", con sombra" : "")
                + (conEnchufe ? ", con enchufe" : "");
    }
}
