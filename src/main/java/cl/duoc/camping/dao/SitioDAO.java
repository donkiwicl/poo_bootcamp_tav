package cl.duoc.camping.dao;

import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) de sitios.
 *
 * DÍA 14: TODO el SQL de la tabla sitio vive aquí. El resto de la aplicación
 * pide y entrega objetos Sitio; no sabe que existe una base de datos.
 *
 * La tabla usa la estrategia "una tabla para la jerarquía": la columna tipo
 * dice si la fila es una carpa o una cabaña.
 */
public class SitioDAO {

    private static final String SQL_LISTAR = "SELECT * FROM sitio ORDER BY codigo";
    private static final String SQL_BUSCAR = "SELECT * FROM sitio WHERE codigo = ?";
    private static final String SQL_INSERTAR =
            "INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, "
            + "tipo_suelo, con_sombra, con_enchufe, dormitorios, con_cocina) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_ACTUALIZAR =
            "UPDATE sitio SET nombre = ?, capacidad = ?, tarifa_base_noche = ?, "
            + "tipo_suelo = ?, con_sombra = ?, con_enchufe = ?, dormitorios = ?, con_cocina = ? "
            + "WHERE codigo = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM sitio WHERE codigo = ?";

    // ==================== READ ====================

    public List<Sitio> listar() throws SQLException {
        List<Sitio> sitios = new ArrayList<>();
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                sitios.add(mapear(rs));
            }
        }
        return sitios;
    }

    /** Devuelve null si no existe. */
    public Sitio buscar(String codigo) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_BUSCAR)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    // ==================== CREATE ====================

    public void insertar(Sitio s) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR)) {
            ps.setString(1, s.getCodigo());
            ps.setString(2, s instanceof Cabana ? "CABANA" : "CARPA");
            ps.setString(3, s.getNombre());
            ps.setInt(4, s.getCapacidad());
            ps.setInt(5, s.getTarifaBaseNoche());
            asignarColumnasDeSubclase(ps, 6, s);
            ps.executeUpdate();
        }
    }

    // ==================== UPDATE ====================

    public void actualizar(Sitio s) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, s.getNombre());
            ps.setInt(2, s.getCapacidad());
            ps.setInt(3, s.getTarifaBaseNoche());
            asignarColumnasDeSubclase(ps, 4, s);
            ps.setString(9, s.getCodigo());
            ps.executeUpdate();
        }
    }

    // ==================== DELETE ====================

    /** Si el sitio tiene reservas, la clave foránea lo impide y se lanza SQLException. */
    public void eliminar(String codigo) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_ELIMINAR)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    // ==================== apoyo ====================

    /**
     * Fila → objeto. La columna tipo decide qué subclase crear.
     * Se usa el CONSTRUCTOR: las validaciones del modelo se vuelven a aplicar.
     */
    private Sitio mapear(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        int capacidad = rs.getInt("capacidad");
        int tarifa = rs.getInt("tarifa_base_noche");
        if ("CABANA".equals(rs.getString("tipo"))) {
            return new Cabana(codigo, nombre, capacidad, tarifa,
                    rs.getInt("dormitorios"), rs.getBoolean("con_cocina"));
        }
        return new SitioCarpa(codigo, nombre, capacidad, tarifa,
                rs.getString("tipo_suelo"), rs.getBoolean("con_sombra"), rs.getBoolean("con_enchufe"));
    }

    /**
     * Escribe las 5 columnas propias de las subclases a partir de la posición indicada:
     * tipo_suelo, con_sombra, con_enchufe, dormitorios, con_cocina.
     * Las que no aplican quedan en NULL.
     * (Los booleanos se envían como 0/1: funciona con BOOLEAN de MySQL y NUMBER(1) de Oracle.)
     */
    private void asignarColumnasDeSubclase(PreparedStatement ps, int desde, Sitio s) throws SQLException {
        if (s instanceof SitioCarpa c) {
            ps.setString(desde, c.getTipoSuelo());
            ps.setInt(desde + 1, c.isConSombra() ? 1 : 0);
            ps.setInt(desde + 2, c.isConEnchufe() ? 1 : 0);
            ps.setNull(desde + 3, Types.INTEGER);
            ps.setNull(desde + 4, Types.INTEGER);
        } else if (s instanceof Cabana k) {
            ps.setNull(desde, Types.VARCHAR);
            ps.setNull(desde + 1, Types.INTEGER);
            ps.setNull(desde + 2, Types.INTEGER);
            ps.setInt(desde + 3, k.getDormitorios());
            ps.setInt(desde + 4, k.isConCocina() ? 1 : 0);
        }
    }
}
