package cl.duoc.camping.controlador;

import cl.duoc.camping.dao.SitioDAO;
import cl.duoc.camping.datos.DatosCamping;
import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.util.Optional;

/**
 * Controlador de la vista de sitios.
 *
 * DÍA 8: MVC. El controlador asume el trabajo de GestorCamping con los sitios.
 * DÍA 9: ObservableList + TableView. La tabla se actualiza sola al cambiar la lista.
 * DÍA 10: la lista ya no vive aquí: viene de DatosCamping, compartida con la vista de reservas.
 * DÍA 15: cada operación se escribe primero en la base de datos (SitioDAO)
 *         y, si funcionó, se refleja en la lista de la interfaz.
 */
public class SitioController {

    // ---------- Vista: formulario ----------
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCapacidad;
    @FXML private TextField txtTarifa;

    @FXML private VBox panelCarpa;
    @FXML private ComboBox<String> cbSuelo;
    @FXML private CheckBox chkSombra;
    @FXML private CheckBox chkEnchufe;

    @FXML private VBox panelCabana;
    @FXML private TextField txtDormitorios;
    @FXML private CheckBox chkCocina;

    @FXML private Button btnAgregar;
    @FXML private Button btnActualizar;
    @FXML private Button btnEliminar;

    // ---------- Vista: tabla ----------
    @FXML private Label lblTotal;
    @FXML private TableView<Sitio> tablaSitios;
    @FXML private TableColumn<Sitio, String> colCodigo;
    @FXML private TableColumn<Sitio, String> colTipo;
    @FXML private TableColumn<Sitio, String> colNombre;
    @FXML private TableColumn<Sitio, Integer> colCapacidad;
    @FXML private TableColumn<Sitio, Integer> colTarifa;

    // ---------- Datos (compartidos) ----------
    private final ObservableList<Sitio> sitios = DatosCamping.getInstancia().getSitios();
    private final SitioDAO sitioDAO = new SitioDAO();

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Carpa", "Cabaña");
        cbTipo.getSelectionModel().selectFirst();
        cbSuelo.getItems().addAll("pasto", "tierra", "arena");
        cbSuelo.getSelectionModel().selectFirst();
        onCambiarTipo();

        configurarTabla();
        modoNuevo();
    }

    private void configurarTabla() {
        // PropertyValueFactory("codigo") busca el método getCodigo()
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));          // getTipo()
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCapacidad.setCellValueFactory(new PropertyValueFactory<>("capacidad"));
        // calcularTarifaNoche() no es un getter: usamos una lambda
        colTarifa.setCellValueFactory(fila ->
                new SimpleIntegerProperty(fila.getValue().calcularTarifaNoche()).asObject());

        tablaSitios.setItems(sitios);   // la tabla OBSERVA la lista

        // Al seleccionar una fila, cargarla en el formulario
        tablaSitios.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        cargarEnFormulario(seleccionado);
                    }
                });

        // El total también se actualiza solo
        sitios.addListener((ListChangeListener<Sitio>) cambio -> actualizarTotal());
        actualizarTotal();
    }

    @FXML
    public void onCambiarTipo() {
        boolean esCarpa = "Carpa".equals(cbTipo.getValue());
        panelCarpa.setVisible(esCarpa);
        panelCarpa.setManaged(esCarpa);
        panelCabana.setVisible(!esCarpa);
        panelCabana.setManaged(!esCarpa);
    }

    // ==================== CREATE ====================

    @FXML
    public void onAgregar() {
        if (!camposBasicosCompletos()) {
            return;
        }
        try {
            Sitio nuevo = crearSitioDesdeFormulario();
            if (buscarSitio(nuevo.getCodigo()) != null) {
                mostrarAlerta(Alert.AlertType.ERROR, "Código repetido",
                        "Ya existe un sitio con código " + nuevo.getCodigo());
                return;
            }
            sitioDAO.insertar(nuevo);       // 1. base de datos
            sitios.add(nuevo);              // 2. interfaz
            tablaSitios.getSelectionModel().select(nuevo);
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Capacidad, tarifa y dormitorios deben ser números enteros.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo agregar", e.getMessage());
        }
    }

    // ==================== UPDATE ====================

    @FXML
    public void onActualizar() {
        Sitio s = tablaSitios.getSelectionModel().getSelectedItem();
        if (s == null || !camposBasicosCompletos()) {
            return;
        }
        try {
            // El código y el tipo no se editan: se modifican los demás atributos con sus setters
            s.setNombre(txtNombre.getText());
            s.setCapacidad(Integer.parseInt(txtCapacidad.getText().trim()));
            s.setTarifaBaseNoche(Integer.parseInt(txtTarifa.getText().trim()));
            if (s instanceof SitioCarpa carpa) {
                carpa.setTipoSuelo(cbSuelo.getValue());
                carpa.setConSombra(chkSombra.isSelected());
                carpa.setConEnchufe(chkEnchufe.isSelected());
            } else if (s instanceof Cabana cabana) {
                cabana.setDormitorios(Integer.parseInt(txtDormitorios.getText().trim()));
                cabana.setConCocina(chkCocina.isSelected());
            }
            sitioDAO.actualizar(s);
            // Cambió un objeto DENTRO de la lista (no la lista): pedimos redibujar
            tablaSitios.refresh();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Sitio actualizado", s.toString());
        } catch (SQLException e) {
            // El objeto en memoria ya cambió pero la BD no: recargamos para no mostrar datos falsos
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
            DatosCamping.getInstancia().recargar();
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Capacidad, tarifa y dormitorios deben ser números enteros.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo actualizar", e.getMessage());
        }
    }

    // ==================== DELETE ====================

    @FXML
    public void onEliminar() {
        Sitio s = tablaSitios.getSelectionModel().getSelectedItem();
        if (s == null) {
            return;
        }
        for (Reserva r : DatosCamping.getInstancia().getReservas()) {
            if (r.getSitio() == s) {
                mostrarAlerta(Alert.AlertType.WARNING, "No se puede eliminar",
                        "El sitio " + s.getCodigo() + " tiene reservas asociadas.");
                return;
            }
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar " + s.getCodigo() + " - " + s.getNombre() + "?");
        confirmar.setHeaderText(null);
        Optional<ButtonType> respuesta = confirmar.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                sitioDAO.eliminar(s.getCodigo());
                sitios.remove(s);
                onLimpiar();
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", e.getMessage());
            }
        }
    }

    @FXML
    public void onLimpiar() {
        tablaSitios.getSelectionModel().clearSelection();
        txtCodigo.clear();
        txtNombre.clear();
        txtCapacidad.clear();
        txtTarifa.clear();
        txtDormitorios.clear();
        chkSombra.setSelected(false);
        chkEnchufe.setSelected(false);
        chkCocina.setSelected(false);
        modoNuevo();
    }

    // ---------- apoyo ----------

    private void cargarEnFormulario(Sitio s) {
        cbTipo.setValue(s.getTipo());
        onCambiarTipo();
        txtCodigo.setText(s.getCodigo());
        txtNombre.setText(s.getNombre());
        txtCapacidad.setText(String.valueOf(s.getCapacidad()));
        txtTarifa.setText(String.valueOf(s.getTarifaBaseNoche()));
        if (s instanceof SitioCarpa carpa) {
            cbSuelo.setValue(carpa.getTipoSuelo());
            chkSombra.setSelected(carpa.isConSombra());
            chkEnchufe.setSelected(carpa.isConEnchufe());
        } else if (s instanceof Cabana cabana) {
            txtDormitorios.setText(String.valueOf(cabana.getDormitorios()));
            chkCocina.setSelected(cabana.isConCocina());
        }
        // Modo edición
        txtCodigo.setDisable(true);
        cbTipo.setDisable(true);
        btnAgregar.setDisable(true);
        btnActualizar.setDisable(false);
        btnEliminar.setDisable(false);
    }

    private void modoNuevo() {
        txtCodigo.setDisable(false);
        cbTipo.setDisable(false);
        btnAgregar.setDisable(false);
        btnActualizar.setDisable(true);
        btnEliminar.setDisable(true);
    }

    private boolean camposBasicosCompletos() {
        if (txtCodigo.getText().isBlank() || txtNombre.getText().isBlank()
                || txtCapacidad.getText().isBlank() || txtTarifa.getText().isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos obligatorios",
                    "Complete código, nombre, capacidad y tarifa.");
            return false;
        }
        return true;
    }

    private Sitio crearSitioDesdeFormulario() {
        int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
        int tarifa = Integer.parseInt(txtTarifa.getText().trim());
        if ("Carpa".equals(cbTipo.getValue())) {
            return new SitioCarpa(txtCodigo.getText(), txtNombre.getText(), capacidad, tarifa,
                    cbSuelo.getValue(), chkSombra.isSelected(), chkEnchufe.isSelected());
        }
        int dormitorios = Integer.parseInt(txtDormitorios.getText().trim());
        return new Cabana(txtCodigo.getText(), txtNombre.getText(), capacidad, tarifa,
                dormitorios, chkCocina.isSelected());
    }

    private Sitio buscarSitio(String codigo) {
        for (Sitio s : sitios) {
            if (s.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return s;
            }
        }
        return null;
    }

    private void actualizarTotal() {
        lblTotal.setText(sitios.size() + " sitio(s) registrados");
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
