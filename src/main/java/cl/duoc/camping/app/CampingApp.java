package cl.duoc.camping.app;

import cl.duoc.camping.datos.DatosCamping;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Punto de entrada de la versión gráfica.
 *
 * DÍA 7: Application → Stage (ventana) → Scene (contenido) → FXML (diseño).
 * DÍA 10: la ventana principal es el menú; las vistas se cargan en su centro.
 * DÍA 12: al cerrar la aplicación se guardan los datos en JSON.
 */
public class CampingApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                CampingApp.class.getResource("/cl/duoc/camping/vista/menu-view.fxml"));
        Scene scene = new Scene(loader.load(), 1000, 640);
        stage.setTitle("Camping Bosque Nativo");
        stage.setScene(scene);
        stage.show();
    }

    /** JavaFX lo llama al cerrar la ventana. */
    @Override
    public void stop() throws Exception {
        DatosCamping.getInstancia().guardar();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
