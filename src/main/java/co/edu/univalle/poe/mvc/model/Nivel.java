package co.edu.univalle.poe.mvc.model;

/**
 * Enumeración encargada de definir los niveles de dificultad
 * del juego Bloques de memoria, las dimensiones del tablero
 * y la cantidad de parejas disponibles.
 *
 * @author Anderson Yesid Romero Rodríguez
 * @author Javier Mauricio Patiño Chapues
 * @version 1.0
 * Fecha: 14/12/2026
 */
public enum Nivel {

    FACIL("Fácil", 2, 4),
    INTERMEDIO("Intermedio", 4, 4),
    AVANZADO("Avanzado", 4, 6);

    private final String nombre;
    private final int filas;
    private final int columnas;

    // Constructor del nivel de dificultad.
    Nivel(String nombre, int filas, int columnas) {
        this.nombre = nombre;
        this.filas = filas;
        this.columnas = columnas;
    }

    public String getNombre() {
        return nombre;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public int getTotalBloques() {
        return filas * columnas;
    }

    public int getTotalParejas() {
        return getTotalBloques() / 2;
    }

    @Override
    public String toString() {
        return nombre;
    }
}