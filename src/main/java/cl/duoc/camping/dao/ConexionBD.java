package cl.duoc.camping.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Entrega conexiones a la base de datos configurada en db.properties.
 *
 * DÍA 14: JDBC. Cada DAO pide una conexión, la usa y la cierra
 * (try-with-resources). Cambiar de MySQL a Oracle es cambiar una línea del archivo.
 */
public class ConexionBD {

    private static Properties config;

    private ConexionBD() {
    }

    public static Connection getConexion() throws SQLException {
        Properties p = getConfig();
        String motor = getMotor();
        return DriverManager.getConnection(
                p.getProperty(motor + ".url"),
                p.getProperty(motor + ".usuario"),
                p.getProperty(motor + ".clave", ""));
    }

    /** "mysql" u "oracle". */
    public static String getMotor() {
        return getConfig().getProperty("motor", "mysql").trim().toLowerCase();
    }

    private static Properties getConfig() {
        if (config == null) {
            config = new Properties();
            try (InputStream in = ConexionBD.class.getResourceAsStream("/db.properties")) {
                if (in == null) {
                    throw new IllegalStateException("No se encontró db.properties en src/main/resources");
                }
                config.load(in);
            } catch (IOException e) {
                throw new IllegalStateException("No se pudo leer db.properties: " + e.getMessage(), e);
            }
        }
        return config;
    }
}
