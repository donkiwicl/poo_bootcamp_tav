package cl.duoc.camping.controlador;

import cl.duoc.camping.datos.DatosCamping;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controlador de la ventana principal.
 *
 * DÍA 10: navegación. Cada botón carga un FXML distinto en el centro del BorderPane.
 * DÍA 12: botón Guardar (persistencia JSON).
 * DÍA 15: los datos vienen de la base de datos. Guardar pasa a "Exportar JSON" (respaldo)
 *         y se agrega "Recargar BD".
 */
public class MenuController {

    @FXML private BorderPane contenedor;
    @FXML private VBox panelInicio;
    @FXML private Label lblResumen;

    @FXML
    public void initialize() {
        actualizarResumen();
        mostrarErrorDeCargaSiHay();
    }

    @FXML
    public void onIrInicio() {
        actualizarResumen();
        contenedor.setCenter(panelInicio);
    }

    @FXML
    public void onIrSitios() {
        cargarVista("sitios-view.fxml");
    }

    @FXML
    public void onIrReservas() {
        cargarVista("reservas-view.fxml");
    }

    @FXML
    public void onRecargar() {
        DatosCamping.getInstancia().recargar();
        actualizarResumen();
        contenedor.setCenter(panelInicio);
        mostrarErrorDeCargaSiHay();
    }

    @FXML
    public void onExportarJson() {
        try {
            DatosCamping.getInstancia().exportarJson();
            new Alert(Alert.AlertType.INFORMATION, "Respaldo exportado en la carpeta data/").showAndWait();
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudo exportar: " + e.getMessage()).showAndWait();
        }
    }

    private void mostrarErrorDeCargaSiHay() {
        String error = DatosCamping.getInstancia().getErrorDeCarga();
        if (error != null) {
            new Alert(Alert.AlertType.ERROR,
                    "No se pudo conectar a la base de datos.\n" + error
                    + "\n\nRevisa db.properties y que el motor esté encendido.").showAndWait();
        }
    }

    @FXML
    public void onSalir() {
        Platform.exit();
    }

    /** Carga un FXML (y crea su controlador) y lo pone en el centro. */
    private void cargarVista(String archivo) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MenuController.class.getResource("/cl/duoc/camping/vista/" + archivo));
            Parent vista = loader.load();
            contenedor.setCenter(vista);
        } catch (IOException e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "No se pudo abrir " + archivo + ": " + e.getMessage());
            alerta.showAndWait();
        }
    }

    private void actualizarResumen() {
        DatosCamping datos = DatosCamping.getInstancia();
        lblResumen.setText(datos.getSitios().size() + " sitios · "
                + datos.getClientes().size() + " clientes · "
                + datos.getReservas().size() + " reservas");
    }
}
