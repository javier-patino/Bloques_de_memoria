package co.edu.univalle.poe.mvc.model;

import java.io.Serializable;

/**
 * Clase encargada de controlar la lógica de una partida,
 * la selección de bloques, los intentos, las parejas
 * encontradas y las condiciones de finalización y guardado.
 *
 * @author Anderson Yesid Romero Rodríguez
 * @author Javier Mauricio Patiño Chapues
 * @version 1.0
 * Fecha: 14/12/2026
 */
public class Partida implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Tablero tablero;

    private int intentos;
    private int parejasEncontradas;

    private Bloque primerBloque;
    private Bloque segundoBloque;

    private boolean enPausa;
    private boolean partidaActiva;

    // Constructor de la partida.
    public Partida(Nivel nivel) {

        tablero = new Tablero(nivel);

        intentos = 0;
        parejasEncontradas = 0;

        primerBloque = null;
        segundoBloque = null;

        enPausa = false;
        partidaActiva = true;
    }

    // Procesa la selección de un bloque.
    public String seleccionarBloque(int fila, int columna) {

        if (!partidaActiva) {
            return "La partida ha finalizado.";
        }

        if (enPausa) {
            return "Espera a que se oculten los bloques.";
        }

        if (!tablero.posicionValida(fila, columna)) {
            return "Posición inválida.";
        }

        Bloque bloque = tablero.getBloque(fila, columna);

        // Evita seleccionar bloques volteados o emparejados.
        if (bloque.isVolteado() || bloque.isEmparejado()) {
            return "Este bloque ya está visible.";
        }

        bloque.voltear();

        // Selección del primer bloque.
        if (primerBloque == null) {

            primerBloque = bloque;

            return "Selecciona el segundo bloque.";
        }

        // Selección del segundo bloque.
        segundoBloque = bloque;

        intentos++;

        // Comprueba si los símbolos coinciden.
        if (primerBloque.coincideCon(segundoBloque)) {

            primerBloque.emparejar();
            segundoBloque.emparejar();

            parejasEncontradas++;

            primerBloque = null;
            segundoBloque = null;

            // Comprueba si se encontraron todas las parejas.
            if (parejasEncontradas == tablero.getTotalParejas()) {

                partidaActiva = false;

                return "¡Felicidades! Completaste el nivel en "
                        + intentos + " intentos.";
            }

            return "¡Pareja encontrada! Selecciona el siguiente bloque.";
        }

        // Bloquea las selecciones cuando los símbolos no coinciden.
        enPausa = true;

        return "No coinciden. Observa los símbolos...";
    }

    // Oculta los bloques que no coincidieron.
    public void ocultarBloquesIncorrectos() {

        if (!enPausa) {
            return;
        }

        if (primerBloque != null) {
            primerBloque.ocultar();
        }

        if (segundoBloque != null) {
            segundoBloque.ocultar();
        }

        primerBloque = null;
        segundoBloque = null;

        enPausa = false;
    }

    // Comprueba si la partida se puede guardar.
    public boolean puedeGuardar() {

        return partidaActiva
                && !enPausa
                && primerBloque == null
                && segundoBloque == null;
    }

    // Métodos para consultar el estado de la partida.

    public Tablero getTablero() {
        return tablero;
    }

    public int getIntentos() {
        return intentos;
    }

    public int getParejasEncontradas() {
        return parejasEncontradas;
    }

    public int getTotalParejas() {
        return tablero.getTotalParejas();
    }

    public Nivel getNivel() {
        return tablero.getNivel();
    }

    public boolean isEnPausa() {
        return enPausa;
    }

    public boolean isPartidaActiva() {
        return partidaActiva;
    }

    public boolean isFinalizada() {
        return !partidaActiva;
    }
}