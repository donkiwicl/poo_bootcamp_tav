package cl.duoc.camping.controlador;

import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * Controlador del formulario de sitio.
 *
 * DÍA 7: @FXML conecta cada atributo con el fx:id del mismo nombre en el FXML,
 * y cada método con el onAction="#metodo".
 */
public class SitioFormController {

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

    @FXML private Label lblResultado;

    /** JavaFX lo llama automáticamente después de cargar el FXML. */
    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Carpa", "Cabaña");
        cbTipo.getSelectionModel().selectFirst();
        cbSuelo.getItems().addAll("pasto", "tierra", "arena");
        cbSuelo.getSelectionModel().selectFirst();
        onCambiarTipo();
    }

    /** Muestra solo los campos del tipo elegido. */
    @FXML
    public void onCambiarTipo() {
        boolean esCarpa = "Carpa".equals(cbTipo.getValue());
        panelCarpa.setVisible(esCarpa);
        panelCarpa.setManaged(esCarpa);     // managed=false: no ocupa espacio
        panelCabana.setVisible(!esCarpa);
        panelCabana.setManaged(!esCarpa);
    }

    @FXML
    public void onCrear() {
        try {
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            int tarifa = Integer.parseInt(txtTarifa.getText().trim());

            Sitio sitio;
            if ("Carpa".equals(cbTipo.getValue())) {
                sitio = new SitioCarpa(codigo, nombre, capacidad, tarifa,
                        cbSuelo.getValue(), chkSombra.isSelected(), chkEnchufe.isSelected());
            } else {
                int dormitorios = Integer.parseInt(txtDormitorios.getText().trim());
                sitio = new Cabana(codigo, nombre, capacidad, tarifa, dormitorios, chkCocina.isSelected());
            }
            lblResultado.setStyle("-fx-text-fill: #1f5132;");
            lblResultado.setText("Creado: " + sitio);
        } catch (NumberFormatException e) {
            mostrarError("Capacidad, tarifa y dormitorios deben ser números enteros");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());   // las mismas validaciones del modelo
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
        lblResultado.setText("");
    }

    private void mostrarError(String mensaje) {
        lblResultado.setStyle("-fx-text-fill: #b00020;");
        lblResultado.setText("Error: " + mensaje);
    }
}
