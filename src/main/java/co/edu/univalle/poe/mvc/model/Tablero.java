package co.edu.univalle.poe.mvc.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase encargada de generar y organizar los bloques
 * del tablero según el nivel de dificultad seleccionado.
 *
 * @author Anderson Yesid Romero Rodríguez
 * @author Javier Mauricio Patiño Chapues
 * @version 1.0
 * Fecha: 14/12/2026
 */
public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final String[] SIMBOLOS = {
            "★", "◆", "●", "▲", "■", "♥",
            "♦", "♣", "♠", "☀", "☾", "⚡"
    };

    private final Nivel nivel;
    private final Bloque[][] bloques;

    // Constructor del tablero.
    public Tablero(Nivel nivel) {
        this.nivel = nivel;
        this.bloques = new Bloque[nivel.getFilas()][nivel.getColumnas()];

        generarTablero();
    }

    // Aqui se generan las parejas y distribuye los bloques aleatoriamente.
    private void generarTablero() {

        List<Bloque> listaBloques = new ArrayList<>();

        // Crea dos bloques por cada símbolo.
        for (int i = 0; i < nivel.getTotalParejas(); i++) {

            listaBloques.add(new Bloque(SIMBOLOS[i]));
            listaBloques.add(new Bloque(SIMBOLOS[i]));
        }

        // Mezcla los bloques.
        Collections.shuffle(listaBloques);

        int indice = 0;

        // Se organiza los bloques dentro de la matriz.
        for (int fila = 0; fila < nivel.getFilas(); fila++) {

            for (int columna = 0; columna < nivel.getColumnas(); columna++) {

                bloques[fila][columna] = listaBloques.get(indice);
                indice++;
            }
        }
    }

    // Devuelve el bloque ubicado en una posición del tablero.
    public Bloque getBloque(int fila, int columna) {
        return bloques[fila][columna];
    }

    // Comprueba que una posición exista dentro del tablero.
    public boolean posicionValida(int fila, int columna) {

        return fila >= 0 && fila < getFilas()
                && columna >= 0 && columna < getColumnas();
    }

    public Nivel getNivel() {
        return nivel;
    }

    public int getFilas() {
        return nivel.getFilas();
    }

    public int getColumnas() {
        return nivel.getColumnas();
    }

    public int getTotalParejas() {
        return nivel.getTotalParejas();
    }
}
