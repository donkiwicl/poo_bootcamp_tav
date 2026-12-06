package cl.duoc.camping.datos;

import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;
import cl.duoc.camping.persistencia.ArchivoJson;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;

/**
 * Datos compartidos entre las vistas.
 *
 * DÍA 10: con dos vistas (sitios y reservas) los datos ya no pueden vivir
 * dentro de un controlador: cada vez que se abre una vista se crea un
 * controlador NUEVO. Esta clase tiene una única instancia (patrón Singleton)
 * que todos los controladores comparten.
 * DÍA 12: al iniciar lee los archivos JSON de la carpeta data/; guardar() los escribe.
 */
public class DatosCamping {

    private static DatosCamping instancia;

    private final ObservableList<Sitio> sitios = FXCollections.observableArrayList();
    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final ObservableList<Reserva> reservas = FXCollections.observableArrayList();

    /** Constructor privado: nadie puede hacer new DatosCamping() desde afuera. */
    private final ArchivoJson archivo = new ArchivoJson("data");

    private DatosCamping() {
        try {
            if (archivo.existenDatos()) {
                sitios.addAll(archivo.cargarSitios());
                clientes.addAll(archivo.cargarClientes());
                reservas.addAll(archivo.cargarReservas(sitios, clientes));
            } else {
                cargarDatosDeEjemplo();
            }
        } catch (IOException | RuntimeException e) {
            // Archivo dañado o ilegible: partimos con datos de ejemplo
            System.err.println("No se pudieron leer los datos: " + e.getMessage());
            cargarDatosDeEjemplo();
        }
    }

    /** Escribe todo en data/*.json. */
    public void guardar() throws IOException {
        archivo.guardar(sitios, clientes, reservas);
    }

    public static DatosCamping getInstancia() {
        if (instancia == null) {
            instancia = new DatosCamping();
        }
        return instancia;
    }

    public ObservableList<Sitio> getSitios() {
        return sitios;
    }

    public ObservableList<Cliente> getClientes() {
        return clientes;
    }

    public ObservableList<Reserva> getReservas() {
        return reservas;
    }

    private void cargarDatosDeEjemplo() {
        sitios.add(new SitioCarpa("C-01", "Sitio junto al estero", 4, 18000, "pasto", false, false));
        sitios.add(new SitioCarpa("C-02", "Sitio bajo los coigües", 6, 22000, "tierra", true, true));
        sitios.add(new Cabana("K-01", "Los Arrayanes", 5, 45000, 2, true));
        clientes.add(new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678"));
        clientes.add(new Cliente("9.876.543-3", "Benjamín Soto", "bsoto@correo.cl", ""));
    }
}
