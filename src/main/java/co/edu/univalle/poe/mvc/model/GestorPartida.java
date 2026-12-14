package co.edu.univalle.poe.mvc.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase encargada de guardar y recuperar las partidas
 * mediante la serialización y deserialización de objetos
 * en un archivo binario.
 *
 * @author Anderson Yesid Romero Rodríguez
 * @author Javier Mauricio Patiño Chapues
 * @version 1.0
 * Fecha: 14/12/2026
 */
public class GestorPartida {

    private final String ruta = "partida.dat";

    // Guarda la partida en un archivo binario.
    public void guardarPartida(Partida partida) throws IOException {

        if (partida == null || !partida.puedeGuardar()) {
            throw new IOException(
                    "La partida no se puede guardar en este momento."
            );
        }

        try (ObjectOutputStream salida = new ObjectOutputStream(
                new FileOutputStream(ruta))) {

            salida.writeObject(partida);
        }
    }

    // Recupera una partida guardada.
    public Partida cargarPartida()
            throws IOException, ClassNotFoundException {

        if (!existePartidaGuardada()) {
            throw new FileNotFoundException(
                    "No hay una partida guardada."
            );
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                new FileInputStream(ruta))) {

            Object objeto = entrada.readObject();

            // Comprueba el tipo del objeto recuperado.
            if (!(objeto instanceof Partida)) {
                throw new IOException("El archivo contiene datos inválidos.");
            }

            Partida partida = (Partida) objeto;

            validarPartida(partida);

            return partida;
        }
    }

    // Comprueba si existe una partida guardada.
    public boolean existePartidaGuardada() {

        File archivo = new File(ruta);

        return archivo.exists();
    }

    // Valida el estado de la partida recuperada.
    private void validarPartida(Partida partida) throws IOException {

        Tablero tablero = partida.getTablero();

        if (tablero == null || tablero.getNivel() == null) {
            throw new IOException("El tablero guardado no es válido.");
        }

        if (!partida.puedeGuardar()
                || partida.getIntentos() < 0
                || partida.getParejasEncontradas() < 0
                || partida.getParejasEncontradas() >= tablero.getTotalParejas()
                || partida.getIntentos() < partida.getParejasEncontradas()) {

            throw new IOException("El estado de la partida no es válido.");
        }

        Map<String, Integer> simbolos = new HashMap<>();
        Map<String, Integer> emparejados = new HashMap<>();

        int bloquesEmparejados = 0;

        for (int fila = 0; fila < tablero.getFilas(); fila++) {

            for (int columna = 0; columna < tablero.getColumnas(); columna++) {

                Bloque bloque = tablero.getBloque(fila, columna);

                if (bloque == null || bloque.getSimbolo() == null
                        || bloque.getSimbolo().isEmpty()) {

                    throw new IOException("Existe un bloque inválido.");
                }

                String simbolo = bloque.getSimbolo();

                simbolos.put(simbolo,
                        simbolos.getOrDefault(simbolo, 0) + 1);

                if (bloque.isVolteado() != bloque.isEmparejado()) {

                    throw new IOException(
                            "El tablero tiene bloques en un estado inválido."
                    );
                }

                if (bloque.isEmparejado()) {

                    bloquesEmparejados++;

                    emparejados.put(simbolo,
                            emparejados.getOrDefault(simbolo, 0) + 1);
                }
            }
        }

        // Comprueba que cada símbolo aparezca dos veces.
        for (int cantidad : simbolos.values()) {

            if (cantidad != 2) {
                throw new IOException("La distribución de símbolos es inválida.");
            }
        }

        // Comprueba que las parejas encontradas estén completas.
        for (int cantidad : emparejados.values()) {

            if (cantidad != 2) {
                throw new IOException("Existe una pareja incompleta.");
            }
        }

        if (bloquesEmparejados != partida.getParejasEncontradas() * 2) {

            throw new IOException(
                    "La cantidad de parejas guardadas no coincide."
            );
        }
    }
}