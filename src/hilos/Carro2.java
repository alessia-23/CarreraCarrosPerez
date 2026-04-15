package hilos;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.util.Random;

public class Carro2 extends Thread {

    private ImageView carro;
    private Label lblGanador;
    private String nombre;
    private Random random = new Random();

    public Carro2(ImageView carro, Label lblGanador, String nombre) {
        this.carro = carro;
        this.lblGanador = lblGanador;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        while (carro.getLayoutX() < 500) {

            int avance = random.nextInt(9) + 2;
            int pausa = random.nextInt(100) + 50;

            Platform.runLater(() -> carro.setLayoutX(carro.getLayoutX() + avance));

            try {
                Thread.sleep(pausa);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Platform.runLater(() -> {
            if (lblGanador.getText().equals("Ganador: ")) {
                lblGanador.setText("Ganador: " + nombre);
            }
        });
    }
}