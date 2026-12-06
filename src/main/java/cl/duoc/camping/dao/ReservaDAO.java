package cl.duoc.camping.dao;

import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de reservas.
 *
 * DÍA 15:
 *  - La tabla guarda rut_cliente y codigo_sitio (claves foráneas). Al leer,
 *    se reconstruyen las referencias con los clientes y sitios ya cargados.
 *  - El id lo genera la base de datos: se recupera con getGeneratedKeys().
 *  - LocalDate ↔ java.sql.Date.
 */
public class ReservaDAO {

    private static final String SQL_LISTAR =
            "SELECT id, rut_cliente, codigo_sitio, fecha_entrada, fecha_salida, personas "
            + "FROM reserva ORDER BY fecha_entrada";
    private static final String SQL_INSERTAR =
            "INSERT INTO reserva (rut_cliente, codigo_sitio, fecha_entrada, fecha_salida, personas) "
            + "VALUES (?, ?, ?, ?, ?)";
    private static final String SQL_ELIMINAR = "DELETE FROM reserva WHERE id = ?";
    /** Misma lógica que Reserva.seCruzaCon (día 5) y que la consulta del día 13. */
    private static final String SQL_CONTAR_CRUCES =
            "SELECT COUNT(*) FROM reserva WHERE codigo_sitio = ? AND ? < fecha_salida AND ? > fecha_entrada";

    public List<Reserva> listar(List<Cliente> clientes, List<Sitio> sitios) throws SQLException {
        List<Reserva> reservas = new ArrayList<>();
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente c = buscarCliente(clientes, rs.getString("rut_cliente"));
                Sitio s = buscarSitio(sitios, rs.getString("codigo_sitio"));
                reservas.add(new Reserva(rs.getInt("id"), c, s,
                        rs.getDate("fecha_entrada").toLocalDate(),
                        rs.getDate("fecha_salida").toLocalDate(),
                        rs.getInt("personas")));
            }
        }
        return reservas;
    }

    /** Inserta y devuelve el id generado por la base de datos. */
    public int insertar(Cliente cliente, Sitio sitio, LocalDate entrada, LocalDate salida, int personas)
            throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             // new String[]{"id"}: pedir de vuelta la columna id (funciona en MySQL y Oracle)
             PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR, new String[]{"id"})) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, sitio.getCodigo());
            ps.setDate(3, Date.valueOf(entrada));
            ps.setDate(4, Date.valueOf(salida));
            ps.setInt(5, personas);
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    return claves.getInt(1);
                }
            }
        }
        throw new SQLException("La base de datos no devolvió el id de la reserva");
    }

    public void eliminar(int id) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public boolean estaDisponible(Sitio sitio, LocalDate entrada, LocalDate salida) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_CONTAR_CRUCES)) {
            ps.setString(1, sitio.getCodigo());
            ps.setDate(2, Date.valueOf(entrada));
            ps.setDate(3, Date.valueOf(salida));
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) == 0;
            }
        }
    }

    private Cliente buscarCliente(List<Cliente> clientes, String rut) throws SQLException {
        for (Cliente c : clientes) {
            if (c.getRut().equals(rut)) {
                return c;
            }
        }
        throw new SQLException("Reserva con cliente inexistente: " + rut);
    }

    private Sitio buscarSitio(List<Sitio> sitios, String codigo) throws SQLException {
        for (Sitio s : sitios) {
            if (s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        throw new SQLException("Reserva con sitio inexistente: " + codigo);
    }
}
