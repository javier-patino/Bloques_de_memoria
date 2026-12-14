package co.edu.univalle.poe.mvc.controller;

import co.edu.univalle.poe.mvc.model.Bloque;
import co.edu.univalle.poe.mvc.model.Nivel;
import co.edu.univalle.poe.mvc.model.Tablero;
import co.edu.univalle.poe.mvc.model.Partida;
import co.edu.univalle.poe.mvc.model.GestorPartida;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.IOException;
import java.io.FileNotFoundException;

/**
 * Clase encargada de conectar la interfaz gráfica con
 * el modelo del juego Bloques de memoria, gestionar los
 * eventos y actualizar el estado visible de la partida.
 *
 * @author Anderson Yesid Romero Rodríguez
 * @author Javier Mauricio Patiño Chapues
 * @version 1.0
 * Fecha: 14/12/2026
 */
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

    private Button[][] botonesTablero;
    private Partida partida;
    private final GestorPartida gestorPartida = new GestorPartida();
    private PauseTransition pausa;

    // Configuración inicial de la interfaz.
    @FXML
    public void initialize() {
        cmbNivel.getItems().setAll(
                "Fácil", "Intermedio", "Avanzado"
        );

        cmbNivel.setValue("Fácil");

        btnGuardarPartida.setDisable(true);
    }

    // Inicia una nueva partida según el nivel seleccionado.
    @FXML
    public void iniciarNuevaPartida() {
        detenerPausa();

        Nivel nivel;

        String seleccion = cmbNivel.getValue();

        if ("Intermedio".equals(seleccion)) {
            nivel = Nivel.INTERMEDIO;

        } else if ("Avanzado".equals(seleccion)) {
            nivel = Nivel.AVANZADO;

        } else {
            nivel = Nivel.FACIL;
        }

        partida = new Partida(nivel);

        prepararTablero();
        actualizarVista();

        lblMensaje.setText("Selecciona el primer bloque.");
    }

    // Guarda la partida actual en el archivo binario.
    @FXML
    public void guardarPartida() {
        if (partida == null || !partida.puedeGuardar()) {
            lblMensaje.setText(
                    "La partida no se puede guardar en este momento."
            );

            return;
        }

        try {
            gestorPartida.guardarPartida(partida);

            lblMensaje.setText("Partida guardada correctamente.");

            mostrarAlerta(
                    Alert.AlertType.INFORMATION,
                    "Partida guardada",
                    "La partida se guardó correctamente."
            );

        } catch (IOException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error al guardar",
                    "No se pudo guardar la partida: " + e.getMessage()
            );
        }
    }

    // Recupera una partida desde el archivo binario.
    @FXML
    public void continuarPartida() {

        try {
            Partida partidaRecuperada = gestorPartida.cargarPartida();

            detenerPausa();

            partida = partidaRecuperada;

            cmbNivel.setValue(partida.getNivel().getNombre());

            prepararTablero();
            actualizarVista();

            lblMensaje.setText(
                    "Partida recuperada. Selecciona el primer bloque."
            );

        } catch (FileNotFoundException e) {

            mostrarAlerta(
                    Alert.AlertType.WARNING,
                    "Sin partida guardada",
                    "No hay una partida guardada."
            );

        } catch (IOException | ClassNotFoundException | RuntimeException e) {

            mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Error al recuperar",
                    "No se pudo recuperar la partida. "
                            + "El archivo puede ser inválido o estar dañado."
            );
        }
    }

    // Genera los botones que representan los bloques.
    private void prepararTablero() {

        gridTablero.getChildren().clear();
        gridTablero.getColumnConstraints().clear();
        gridTablero.getRowConstraints().clear();

        Tablero tablero = partida.getTablero();

        int filas = tablero.getFilas();
        int columnas = tablero.getColumnas();

        botonesTablero = new Button[filas][columnas];

        double tamBoton = (columnas == 6) ? 72.0 : 88.0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                Button btn = new Button("?");
                btn.setPrefSize(tamBoton, tamBoton);
                aplicarEstiloOculto(btn);

                final int fila = f;
                final int columna = c;

                btn.setOnAction(
                        event -> manejarClicBloque(fila, columna)
                );

                botonesTablero[f][c] = btn;
                gridTablero.add(btn, c, f);
            }
        }
    }

    // Procesa el evento al seleccionar un bloque.
    private void manejarClicBloque(int fila, int columna) {
        if (partida == null
                || !partida.isPartidaActiva()
                || partida.isEnPausa()) {
            return;
        }

        String mensaje = partida.seleccionarBloque(fila, columna);

        lblMensaje.setText(mensaje);

        actualizarVista();

        // Oculta los bloques incorrectos después de un segundo.
        if (partida.isEnPausa()) {
            pausa = new PauseTransition(Duration.seconds(1));
            pausa.setOnFinished(event -> {
                partida.ocultarBloquesIncorrectos();
                actualizarVista();

                lblMensaje.setText(
                        "Selecciona el primer bloque."
                );
            });
            pausa.play();
        }

        // Muestra el resultado al completar todas las parejas.
        if (partida.isFinalizada()) {
            mostrarAlerta(
                    Alert.AlertType.INFORMATION,
                    "¡Partida completada!",
                    "Encontraste todas las parejas en "
                            + partida.getIntentos() + " intentos."
            );
        }
    }

    // Actualiza los botones y la información de la partida.
    private void actualizarVista() {
        Tablero tablero = partida.getTablero();
        for (int f = 0; f < tablero.getFilas(); f++) {

            for (int c = 0; c < tablero.getColumnas(); c++) {
                Bloque bloque = tablero.getBloque(f, c);
                Button btn = botonesTablero[f][c];

                if (bloque.isEmparejado()) {
                    btn.setText(bloque.getSimbolo() + " ✓");
                    aplicarEstiloEmparejado(btn);
                } else if (bloque.isVolteado()) {
                    btn.setText(bloque.getSimbolo());
                    aplicarEstiloVolteado(btn);

                } else {
                    btn.setText("?");
                    aplicarEstiloOculto(btn);
                }
            }
        }

        lblNivelActual.setText(
                "Nivel actual · " + partida.getNivel().getNombre()
        );

        lblIntentos.setText(
                "Intentos · " + partida.getIntentos()
        );

        lblParejas.setText(
                "Parejas · " + partida.getParejasEncontradas()
                        + " de " + partida.getTotalParejas()
        );

        btnGuardarPartida.setDisable(!partida.puedeGuardar());
    }

    // Detiene una pausa pendiente antes de cambiar de partida.
    private void detenerPausa() {

        if (pausa != null) {
            pausa.stop();
            pausa = null;
        }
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