package cl.duoc.camping.modelo;

/**
 * Cliente del Camping Bosque Nativo.
 *
 * DÍA 2: encapsulamiento.
 *  - atributos private
 *  - getters para leer, setters con validación para modificar
 *  - el constructor usa los setters, así un Cliente nunca nace inválido
 */
public class Cliente {

    private String rut;
    private String nombre;
    private String email;
    private String telefono;

    public Cliente(String rut, String nombre, String email, String telefono) {
        setRut(rut);
        setNombre(nombre);
        setEmail(email);
        setTelefono(telefono);
    }

    // ---------- getters ----------

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    // ---------- setters con validación ----------

    public void setRut(String rut) {
        if (!esRutValido(rut)) {
            throw new IllegalArgumentException("RUT inválido: " + rut);
        }
        this.rut = rut.trim().toUpperCase();
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Email inválido: " + email);
        }
        this.email = email.trim().toLowerCase();
    }

    public void setTelefono(String telefono) {
        // El teléfono es opcional
        this.telefono = (telefono == null) ? "" : telefono.trim();
    }

    // ---------- validación de RUT chileno (módulo 11) ----------

    /**
     * Acepta formatos 12.345.678-5 o 12345678-5. Valida el dígito verificador.
     */
    public static boolean esRutValido(String rut) {
        if (rut == null) {
            return false;
        }
        String limpio = rut.replace(".", "").trim().toUpperCase();
        if (!limpio.matches("\\d{7,8}-[\\dK]")) {
            return false;
        }
        String cuerpo = limpio.substring(0, limpio.indexOf('-'));
        char dv = limpio.charAt(limpio.length() - 1);

        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        char esperado = (resto == 11) ? '0' : (resto == 10) ? 'K' : (char) ('0' + resto);
        return dv == esperado;
    }

    @Override
    public String toString() {
        return nombre + " (" + rut + ") - " + email
                + (telefono.isEmpty() ? "" : " - " + telefono);
    }
}
