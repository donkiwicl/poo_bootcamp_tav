package cl.duoc.camping.app;

import cl.duoc.camping.dao.ConexionBD;
import cl.duoc.camping.dao.SitioDAO;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;

import java.sql.SQLException;

/**
 * DÍA 14: prueba por consola del SitioDAO, antes de conectarlo a JavaFX.
 * Requiere haber ejecutado sql/<motor>/01_crear.sql y 02_datos.sql.
 * Ejecutar desde el IDE (botón Run sobre esta clase).
 */
public class PruebaSitioDAO {

    public static void main(String[] args) {
        SitioDAO dao = new SitioDAO();
        System.out.println("Motor configurado: " + ConexionBD.getMotor());
        try {
            System.out.println("\n--- listar() ---");
            for (Sitio s : dao.listar()) {
                System.out.println(s);
            }

            System.out.println("\n--- insertar() ---");
            Sitio nuevo = new SitioCarpa("C-99", "Sitio de prueba", 2, 15000, "arena", false, true);
            dao.insertar(nuevo);
            System.out.println("Insertado: " + dao.buscar("C-99"));

            System.out.println("\n--- actualizar() ---");
            nuevo.setTarifaBaseNoche(17000);
            dao.actualizar(nuevo);
            System.out.println("Actualizado: " + dao.buscar("C-99"));

            System.out.println("\n--- eliminar() ---");
            dao.eliminar("C-99");
            System.out.println("Después de eliminar, buscar(\"C-99\") = " + dao.buscar("C-99"));
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
            System.out.println("Revisa que el motor esté encendido y los datos de db.properties.");
        }
    }
}
