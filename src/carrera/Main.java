package carrera;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        Ventana ventana = new Ventana();
        ventana.mostrar(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}