package co.edu.univalle.poe.mvc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoriaController {

    @FXML private ComboBox<String> cmbNivel;
    @FXML private Button btnNuevaPartida;
    @FXML private Button btnGuardarPartida;
    @FXML private Button btnContinuarPartida;
    @FXML private Label lblNivelActual;
    @FXML private Label lblIntentos;
    @FXML private Label lblParejas;
    @FXML private Label lblMensaje;
    @FXML private GridPane gridTablero;

    private static final String[] SIMBOLOS = {
            "★", "◆", "●", "▲", "■", "♥",
            "♦", "♣", "♠", "☀", "☾", "⚡"
    };

    private Button[][] botonesTablero;
    private String[][] simbolosTablero;
    private boolean[][] emparejados;

    private int filasActual = 2;
    private int columnasActual = 4;
    private int totalParejas = 4;
    private int parejasEncontradas = 0;
    private int intentos = 0;

    @FXML
    public void initialize() {
        cmbNivel.getItems().setAll("Fácil", "Intermedio", "Avanzado");
        cmbNivel.setValue("Fácil");
        btnGuardarPartida.setDisable(true);
    }

    @FXML
    public void iniciarNuevaPartida() {
        String nivel = cmbNivel.getValue() != null ? cmbNivel.getValue() : "Fácil";

        switch (nivel) {
            case "Intermedio":
                filasActual = 4;
                columnasActual = 4;
                totalParejas = 8;
                break;
            case "Avanzado":
                filasActual = 4;
                columnasActual = 6;
                totalParejas = 12;
                break;
            default:
                filasActual = 2;
                columnasActual = 4;
                totalParejas = 4;
                break;
        }

        intentos = 0;
        parejasEncontradas = 0;

        prepararTablero(filasActual, columnasActual, totalParejas);
        actualizarEncabezado(nivel);
        btnGuardarPartida.setDisable(false);
        lblMensaje.setText("Tablero generado. Selecciona el primer bloque.");
    }

    @FXML
    public void guardarPartida() {
        lblMensaje.setText("Pendiente de conectar serialización.");
    }

    @FXML
    public void continuarPartida() {
        lblMensaje.setText("Pendiente archivo guardado.");
    }

    private void prepararTablero(int filas, int columnas, int parejas) {
        gridTablero.getChildren().clear();
        gridTablero.getColumnConstraints().clear();
        gridTablero.getRowConstraints().clear();

        botonesTablero = new Button[filas][columnas];
        simbolosTablero = new String[filas][columnas];
        emparejados = new boolean[filas][columnas];

        List<String> listaSimbolos = new ArrayList<>();
        for (int i = 0; i < parejas; i++) {
            listaSimbolos.add(SIMBOLOS[i]);
            listaSimbolos.add(SIMBOLOS[i]);
        }
        Collections.shuffle(listaSimbolos);

        double tamBoton = (columnas == 6) ? 72.0 : 88.0;
        int indice = 0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                simbolosTablero[f][c] = listaSimbolos.get(indice++);
                emparejados[f][c] = false;

                Button btn = new Button("?");
                btn.setPrefSize(tamBoton, tamBoton);
                aplicarEstiloOculto(btn);

                botonesTablero[f][c] = btn;
                gridTablero.add(btn, c, f);
            }
        }
    }

    private void actualizarEncabezado(String nivel) {
        lblNivelActual.setText("Nivel actual · " + nivel);
        lblIntentos.setText("Intentos · " + intentos);
        lblParejas.setText("Parejas · " + parejasEncontradas + " de " + totalParejas);
    }

    private void aplicarEstiloOculto(Button btn) {
        btn.setStyle("-fx-background-color: #f3f4f6; -fx-border-color: #d1d5db; -fx-border-radius: 10; " +
                "-fx-background-radius: 10; -fx-font-size: 20px; -fx-text-fill: #4b5563; -fx-cursor: hand;");
    }
}