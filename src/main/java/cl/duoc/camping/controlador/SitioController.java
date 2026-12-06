package cl.duoc.camping.controlador;

import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Optional;

/**
 * Controlador de la vista de sitios.
 *
 * DÍA 8: MVC.
 *  - Modelo: Sitio, SitioCarpa, Cabana (sin cambios)
 *  - Vista: sitios-view.fxml
 *  - Controlador: esta clase. Asume el trabajo que hacía GestorCamping
 *    con los sitios: guardar la lista, evitar duplicados, eliminar.
 */
public class SitioController {

    // ---------- Vista ----------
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

    @FXML private TextField txtCodigoEliminar;
    @FXML private Label lblTotal;
    @FXML private TextArea txtListado;

    // ---------- Datos (antes en GestorCamping) ----------
    private final ArrayList<Sitio> sitios = new ArrayList<>();

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Carpa", "Cabaña");
        cbTipo.getSelectionModel().selectFirst();
        cbSuelo.getItems().addAll("pasto", "tierra", "arena");
        cbSuelo.getSelectionModel().selectFirst();
        onCambiarTipo();

        sitios.add(new SitioCarpa("C-01", "Sitio junto al estero", 4, 18000, "pasto", false, false));
        sitios.add(new SitioCarpa("C-02", "Sitio bajo los coigües", 6, 22000, "tierra", true, true));
        sitios.add(new Cabana("K-01", "Los Arrayanes", 5, 45000, 2, true));
        refrescarListado();
    }

    @FXML
    public void onCambiarTipo() {
        boolean esCarpa = "Carpa".equals(cbTipo.getValue());
        panelCarpa.setVisible(esCarpa);
        panelCarpa.setManaged(esCarpa);
        panelCabana.setVisible(!esCarpa);
        panelCabana.setManaged(!esCarpa);
    }

    @FXML
    public void onAgregar() {
        // 1. Validaciones de la VISTA: campos vacíos y números
        if (txtCodigo.getText().isBlank() || txtNombre.getText().isBlank()
                || txtCapacidad.getText().isBlank() || txtTarifa.getText().isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campos obligatorios",
                    "Complete código, nombre, capacidad y tarifa.");
            return;
        }
        int capacidad;
        int tarifa;
        try {
            capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            tarifa = Integer.parseInt(txtTarifa.getText().trim());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Capacidad y tarifa deben ser números enteros.");
            return;
        }

        // 2. Validaciones del MODELO: las de siempre, vía IllegalArgumentException
        try {
            Sitio nuevo = crearSitioDesdeFormulario(capacidad, tarifa);

            // 3. Reglas de la colección (antes en el gestor)
            if (buscarSitio(nuevo.getCodigo()) != null) {
                mostrarAlerta(Alert.AlertType.ERROR, "Código repetido",
                        "Ya existe un sitio con código " + nuevo.getCodigo());
                return;
            }
            sitios.add(nuevo);
            refrescarListado();
            onLimpiar();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Sitio agregado", nuevo.toString());
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato inválido", "Dormitorios debe ser un número entero.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudo agregar", e.getMessage());
        }
    }

    @FXML
    public void onEliminar() {
        Sitio s = buscarSitio(txtCodigoEliminar.getText());
        if (s == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "No encontrado", "No existe ese código.");
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar " + s.getCodigo() + " - " + s.getNombre() + "?");
        confirmar.setHeaderText(null);
        Optional<ButtonType> respuesta = confirmar.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            sitios.remove(s);
            txtCodigoEliminar.clear();
            refrescarListado();
        }
    }

    @FXML
    public void onLimpiar() {
        txtCodigo.clear();
        txtNombre.clear();
        txtCapacidad.clear();
        txtTarifa.clear();
        txtDormitorios.clear();
        chkSombra.setSelected(false);
        chkEnchufe.setSelected(false);
        chkCocina.setSelected(false);
        txtCodigo.requestFocus();
    }

    // ---------- apoyo ----------

    private Sitio crearSitioDesdeFormulario(int capacidad, int tarifa) {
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

    /** La vista no se actualiza sola: hay que volver a dibujar el listado. (Mañana: ObservableList.) */
    private void refrescarListado() {
        StringBuilder sb = new StringBuilder();
        for (Sitio s : sitios) {
            sb.append(s).append("\n");
        }
        txtListado.setText(sb.toString());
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
