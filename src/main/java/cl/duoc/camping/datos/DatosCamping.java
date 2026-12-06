package cl.duoc.camping.datos;

import cl.duoc.camping.dao.ClienteDAO;
import cl.duoc.camping.dao.ReservaDAO;
import cl.duoc.camping.dao.SitioDAO;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.persistencia.ArchivoJson;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Datos compartidos entre las vistas.
 *
 * DÍA 10: Singleton con las listas que comparten los controladores.
 * DÍA 12: lectura y escritura en JSON.
 * DÍA 15: la fuente de verdad pasa a ser la BASE DE DATOS (vía DAO).
 *         Las ObservableList quedan como copia en memoria para la interfaz.
 *         El JSON queda como respaldo exportable.
 */
public class DatosCamping {

    private static DatosCamping instancia;

    private final ObservableList<Sitio> sitios = FXCollections.observableArrayList();
    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final ObservableList<Reserva> reservas = FXCollections.observableArrayList();

    private String errorDeCarga;   // null si todo salió bien

    private DatosCamping() {
        recargar();
    }

    public static DatosCamping getInstancia() {
        if (instancia == null) {
            instancia = new DatosCamping();
        }
        return instancia;
    }

    /** Lee todo desde la base de datos. Primero sitios y clientes: las reservas los referencian. */
    public final void recargar() {
        try {
            List<Sitio> listaSitios = new SitioDAO().listar();
            List<Cliente> listaClientes = new ClienteDAO().listar();
            List<Reserva> listaReservas = new ReservaDAO().listar(listaClientes, listaSitios);
            sitios.setAll(listaSitios);
            clientes.setAll(listaClientes);
            reservas.setAll(listaReservas);
            errorDeCarga = null;
        } catch (SQLException | RuntimeException e) {
            errorDeCarga = e.getMessage();
        }
    }

    public String getErrorDeCarga() {
        return errorDeCarga;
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

    /** Respaldo en data/*.json (lo construido el día 12). */
    public void exportarJson() throws IOException {
        new ArchivoJson("data").guardar(sitios, clientes, reservas);
    }
}
