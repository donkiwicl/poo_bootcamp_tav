package cl.duoc.camping.controlador;

import cl.duoc.camping.dao.ClienteDAO;
import cl.duoc.camping.dao.ReservaDAO;
import cl.duoc.camping.datos.DatosCamping;
import cl.duoc.camping.excepciones.ReservaInvalidaException;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

/**
 * Controlador de la vista de reservas.
 *
 * DÍA 10: segunda vista. Comparte sitios y clientes con el resto vía DatosCamping.
 * Reutiliza Reserva (día 3) y ReservaInvalidaException (día 5).
 * DÍA 15: reservas y clientes se escriben en la base de datos (ReservaDAO, ClienteDAO).
 */
public class ReservaController {

    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private ComboBox<Sitio> cbSitio;
    @FXML private DatePicker dpEntrada;
    @FXML private DatePicker dpSalida;
    @FXML private TextField txtPersonas;
    @FXML private Label lblEstimado;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtEmail;
    @FXML private TextField txtTelefono;

    @FXML private Label lblIngresos;
    @FXML private TableView<Reserva> tablaReservas;
    @FXML private TableColumn<Reserva, Integer> colId;
    @FXML private TableColumn<Reserva, String> colCliente;
    @FXML private TableColumn<Reserva, String> colSitio;
    @FXML private TableColumn<Reserva, LocalDate> colEntrada;
    @FXML private TableColumn<Reserva, LocalDate> colSalida;
    @FXML private TableColumn<Reserva, Integer> colPersonas;
    @FXML private TableColumn<Reserva, Integer> colTotal;

    private final DatosCamping datos = DatosCamping.getInstancia();
    private final ObservableList<Reserva> reservas = datos.getReservas();
    private final ReservaDAO reservaDAO = new ReservaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();

    @FXML
    public void initialize() {
        cbCliente.setItems(datos.getClientes());   // los combos también observan
        cbSitio.setItems(datos.getSitios());
        dpEntrada.setValue(LocalDate.now());
        dpSalida.setValue(LocalDate.now().plusDays(1));

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCliente.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getCliente().getNombre()));
        colSitio.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getSitio().getCodigo()));
        colEntrada.setCellValueFactory(new PropertyValueFactory<>("fechaEntrada"));
        colSalida.setCellValueFactory(new PropertyValueFactory<>("fechaSalida"));
        colPersonas.setCellValueFactory(new PropertyValueFactory<>("personas"));
        colTotal.setCellValueFactory(f -> new SimpleIntegerProperty(f.getValue().calcularTotal()).asObject());
        tablaReservas.setItems(reservas);

        reservas.addListener((ListChangeListener<Reserva>) c -> actualizarIngresos());
        actualizarIngresos();
    }

    // ==================== RESERVAS ====================

    @FXML
    public void onReservar() {
        try {
            int personas = Integer.parseInt(txtPersonas.getText().trim());
            Reserva r = crearReserva(cbCliente.getValue(), cbSitio.getValue(),
                    dpEntrada.getValue(), dpSalida.getValue(), personas);
            tablaReservas.getSelectionModel().select(r);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva creada", r.toString());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Personas debe ser un número entero.");
        } catch (ReservaInvalidaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo reservar", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    /** Reglas del negocio para reservar (antes en GestorCamping.crearReserva). */
    private Reserva crearReserva(Cliente cliente, Sitio sitio, LocalDate entrada, LocalDate salida, int personas)
            throws ReservaInvalidaException, SQLException {
        if (cliente == null || sitio == null) {
            throw new ReservaInvalidaException("Seleccione cliente y sitio");
        }
        if (entrada == null || salida == null) {
            throw new ReservaInvalidaException("Seleccione las fechas");
        }
        // La disponibilidad ahora la responde la base de datos (consulta del día 13)
        if (!reservaDAO.estaDisponible(sitio, entrada, salida)) {
            throw new ReservaInvalidaException("El sitio " + sitio.getCodigo() + " ya está reservado en esas fechas");
        }
        try {
            // 1. Validar con el modelo ANTES de tocar la base de datos
            new Reserva(-1, cliente, sitio, entrada, salida, personas);
        } catch (IllegalArgumentException e) {
            throw new ReservaInvalidaException(e.getMessage());
        }
        // 2. Insertar: la base de datos genera el id
        int id = reservaDAO.insertar(cliente, sitio, entrada, salida, personas);
        // 3. Reflejar en la interfaz con el id real
        Reserva nueva = new Reserva(id, cliente, sitio, entrada, salida, personas);
        reservas.add(nueva);
        return nueva;
    }

    @FXML
    public void onCancelarReserva() {
        Reserva r = tablaReservas.getSelectionModel().getSelectedItem();
        if (r == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Sin selección", "Seleccione una reserva de la tabla.");
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION, "¿Cancelar la reserva #" + r.getId() + "?");
        confirmar.setHeaderText(null);
        Optional<ButtonType> respuesta = confirmar.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                reservaDAO.eliminar(r.getId());
                reservas.remove(r);
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
            }
        }
    }

    /** Muestra el total estimado mientras se completa el formulario. */
    @FXML
    public void onRecalcular() {
        Sitio s = cbSitio.getValue();
        LocalDate entrada = dpEntrada.getValue();
        LocalDate salida = dpSalida.getValue();
        if (s == null || entrada == null || salida == null || !salida.isAfter(entrada)) {
            lblEstimado.setText("");
            return;
        }
        // Métodos static de Reserva: calculan sin crear una reserva
        lblEstimado.setText("Total estimado: $" + Reserva.calcularTotal(s, entrada, salida)
                + (Reserva.esTemporadaAlta(entrada) ? " (temporada alta)" : ""));
    }

    // ==================== CLIENTES ====================

    @FXML
    public void onRegistrarCliente() {
        try {
            Cliente nuevo = new Cliente(txtRut.getText(), txtNombreCliente.getText(),
                    txtEmail.getText(), txtTelefono.getText());
            for (Cliente c : datos.getClientes()) {
                if (c.getRut().equals(nuevo.getRut())) {
                    mostrarAlerta(Alert.AlertType.ERROR, "RUT repetido", "Ya existe un cliente con ese RUT.");
                    return;
                }
            }
            clienteDAO.insertar(nuevo);
            datos.getClientes().add(nuevo);
            cbCliente.setValue(nuevo);
            txtRut.clear();
            txtNombreCliente.clear();
            txtEmail.clear();
            txtTelefono.clear();
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Cliente inválido", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        }
    }

    // ---------- apoyo ----------

    private void actualizarIngresos() {
        int total = 0;
        for (Reserva r : reservas) {
            total += r.calcularTotal();
        }
        lblIngresos.setText(reservas.size() + " reserva(s) · ingresos $" + total);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
