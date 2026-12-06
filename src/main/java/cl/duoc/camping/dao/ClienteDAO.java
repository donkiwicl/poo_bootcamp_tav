package cl.duoc.camping.dao;

import cl.duoc.camping.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de clientes.
 *
 * DÍA 15: mismo patrón que SitioDAO.
 */
public class ClienteDAO {

    private static final String SQL_LISTAR = "SELECT * FROM cliente ORDER BY nombre";
    private static final String SQL_BUSCAR = "SELECT * FROM cliente WHERE rut = ?";
    private static final String SQL_INSERTAR = "INSERT INTO cliente (rut, nombre, email, telefono) VALUES (?, ?, ?, ?)";

    public List<Cliente> listar() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clientes.add(mapear(rs));
            }
        }
        return clientes;
    }

    public Cliente buscar(String rut) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_BUSCAR)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public void insertar(Cliente c) throws SQLException {
        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR)) {
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getTelefono());   // en Oracle "" se guarda como NULL
            ps.executeUpdate();
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        // setTelefono acepta null (Oracle devuelve NULL donde se guardó "")
        return new Cliente(rs.getString("rut"), rs.getString("nombre"),
                rs.getString("email"), rs.getString("telefono"));
    }
}
