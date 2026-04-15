package hilos;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.util.Random;

public class Carro1 extends Thread {

    private ImageView carro;
    private Label lblGanador;
    private String nombre;
    private Random random = new Random(); //Para generar números aleatorios

    public Carro1(ImageView carro, Label lblGanador, String nombre) {
        this.carro = carro;
        this.lblGanador = lblGanador;
        this.nombre = nombre;
    }

    @Override
    public void run() {

        // mientras el carro no llegue a la meta tiene una posicion de 500
        while (carro.getLayoutX() < 500) {

            // el carro avance una cantidad random, para que avance poco o bastante
            int avance = random.nextInt(9) + 2; // valores entre 2 y 10

            // el carro espere un tiempo random para que no todos vayan igual de rápido
            int pausa = random.nextInt(100) + 50; // entre 50 y 149 ms
            Platform.runLater(() -> // esto es para mover el carro en la interfaz
                    carro.setLayoutX(carro.getLayoutX() + avance)
            );
            try {
                Thread.sleep(pausa);  // aquí el carro "descansa" un rato antes de volver a moverse
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Platform.runLater(() -> {  // cuando el carro llega primero, se muestra como ganador
            if (lblGanador.getText().equals("Ganador: ")) {
                lblGanador.setText("Ganador: " + nombre); // este if es para que solo el primero que llegue sea el ganador
            }
        });
    }
}