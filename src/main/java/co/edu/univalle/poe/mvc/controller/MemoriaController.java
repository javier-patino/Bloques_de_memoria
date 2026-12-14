package co.edu.univalle.poe.mvc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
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

    private int filaPrimero = -1;
    private int colPrimero = -1;
    private int filaFallido1 = -1;
    private int colFallido1 = -1;
    private int filaFallido2 = -1;
    private int colFallido2 = -1;
    private boolean partidaActiva = false;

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
        filaPrimero = -1;
        colPrimero = -1;
        limpiarIndicesFallidos();
        partidaActiva = true;

        prepararTablero(filasActual, columnasActual, totalParejas);
        actualizarEncabezado(nivel);
        btnGuardarPartida.setDisable(false);
        lblMensaje.setText("Selecciona el primer bloque.");
    }

    @FXML
    public void guardarPartida() {
        if (!partidaActiva || filaPrimero != -1) {
            return;
        }
        lblMensaje.setText("Pendiente de conectar serialización.");
    }

    @FXML
    public void continuarPartida() {
        lblMensaje.setText("Pendiente de cargar archivo guardado.");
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

                final int fila = f;
                final int col = c;
                btn.setOnAction(event -> manejarClicBloque(fila, col));

                botonesTablero[f][c] = btn;
                gridTablero.add(btn, c, f);
            }
        }
    }

    private void manejarClicBloque(int fila, int col) {
        if (!partidaActiva || emparejados[fila][col]) {
            return;
        }

        // Si había una pareja fallida del turno anterior, ocultarla antes de seguir
        if (filaFallido1 != -1) {
            ocultarParFallidoAnterior();
        }

        if (fila == filaPrimero && col == colPrimero) {
            return;
        }

        Button btnActual = botonesTablero[fila][col];
        btnActual.setText(simbolosTablero[fila][col]);
        aplicarEstiloVolteado(btnActual);

        // Primer bloque del turno
        if (filaPrimero == -1) {
            filaPrimero = fila;
            colPrimero = col;
            btnGuardarPartida.setDisable(true);
            lblMensaje.setText("Selecciona el segundo bloque.");
            return;
        }

        // Segundo bloque del turno
        intentos++;
        String nivel = cmbNivel.getValue() != null ? cmbNivel.getValue() : "Fácil";

        if (simbolosTablero[filaPrimero][colPrimero].equals(simbolosTablero[fila][col])) {
            emparejados[filaPrimero][colPrimero] = true;
            emparejados[fila][col] = true;
            parejasEncontradas++;

            Button btnPrimero = botonesTablero[filaPrimero][colPrimero];
            btnPrimero.setText(simbolosTablero[filaPrimero][colPrimero] + " ✓");
            btnActual.setText(simbolosTablero[fila][col] + " ✓");
            aplicarEstiloEmparejado(btnPrimero);
            aplicarEstiloEmparejado(btnActual);

            filaPrimero = -1;
            colPrimero = -1;
            actualizarEncabezado(nivel);

            if (parejasEncontradas == totalParejas) {
                partidaActiva = false;
                btnGuardarPartida.setDisable(true);
                lblMensaje.setText("¡Felicidades! Completaste el nivel en " + intentos + " intentos.");
                mostrarAlerta(Alert.AlertType.INFORMATION, "¡Partida completada!",
                        "Encontraste todas las parejas en " + intentos + " intentos.");
            } else {
                btnGuardarPartida.setDisable(false);
                lblMensaje.setText("¡Pareja encontrada! Selecciona el siguiente bloque.");
            }
        } else {
            actualizarEncabezado(nivel);
            filaFallido1 = filaPrimero;
            colFallido1 = colPrimero;
            filaFallido2 = fila;
            colFallido2 = col;

            filaPrimero = -1;
            colPrimero = -1;
            btnGuardarPartida.setDisable(false);
            lblMensaje.setText("No coinciden. Selecciona otro bloque para continuar.");
        }
    }

    private void ocultarParFallidoAnterior() {
        botonesTablero[filaFallido1][colFallido1].setText("?");
        botonesTablero[filaFallido2][colFallido2].setText("?");
        aplicarEstiloOculto(botonesTablero[filaFallido1][colFallido1]);
        aplicarEstiloOculto(botonesTablero[filaFallido2][colFallido2]);
        limpiarIndicesFallidos();
    }

    private void limpiarIndicesFallidos() {
        filaFallido1 = -1;
        colFallido1 = -1;
        filaFallido2 = -1;
        colFallido2 = -1;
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

    private void aplicarEstiloVolteado(Button btn) {
        btn.setStyle("-fx-background-color: #fce8ee; -fx-border-color: #9e1b42; -fx-border-radius: 10; " +
                "-fx-background-radius: 10; -fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #9e1b42;");
    }

    private void aplicarEstiloEmparejado(Button btn) {
        btn.setStyle("-fx-background-color: #e6f4ea; -fx-border-color: #34a853; -fx-border-radius: 10; " +
                "-fx-background-radius: 10; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f2937;");
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String contenido) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}