package cl.duoc.camping.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Punto de entrada de la versión gráfica.
 *
 * DÍA 7: Application → Stage (ventana) → Scene (contenido) → FXML (diseño).
 */
public class CampingApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                CampingApp.class.getResource("/cl/duoc/camping/vista/sitio-form-view.fxml"));
        Scene scene = new Scene(loader.load(), 520, 520);
        stage.setTitle("Camping Bosque Nativo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
