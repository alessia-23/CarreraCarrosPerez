package carrera;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Ventana {

    public void mostrar(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Copa.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Carrera de Carros");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace(); // Muestra el error en consola si algo falla
        }
    }
}