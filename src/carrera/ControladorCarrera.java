package carrera;

import hilos.Carro1;
import hilos.Carro2;
import hilos.Carro3;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class ControladorCarrera {

    @FXML
    private ImageView imgPerson1;
    @FXML
    private ImageView imgPerson2;
    @FXML
    private ImageView imgPerson3;
    @FXML
    private Button btnIniciar;
    @FXML
    private Label lblGanador;
    @FXML
    public void iniciarCarrera() {
        imgPerson1.setLayoutX(33);
        imgPerson2.setLayoutX(33);
        imgPerson3.setLayoutX(28);

        lblGanador.setText("Ganador: ");

        Carro1 carro1 = new Carro1(imgPerson1, lblGanador, "Carro 1");
        Carro2 carro2 = new Carro2(imgPerson2, lblGanador, "Carro 2");
        Carro3 carro3 = new Carro3(imgPerson3, lblGanador, "Carro 3");

        carro1.start();
        carro2.start();
        carro3.start();
    }
}