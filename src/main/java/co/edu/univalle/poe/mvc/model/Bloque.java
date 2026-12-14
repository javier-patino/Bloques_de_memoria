package co.edu.univalle.poe.mvc.model;

import java.io.Serializable;

/**
 * Clase encargada de representar cada bloque del tablero,
 * almacenar su símbolo y controlar su estado durante la partida.
 *
 * @author Anderson Yesid Romero Rodríguez
 * @author Javier Mauricio Patiño Chapues
 * @version 1.0
 * Fecha: 14/12/2026
 */
public class Bloque implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String simbolo;
    private boolean volteado;
    private boolean emparejado;

    // Constructor del bloque.
    public Bloque(String simbolo) {
        this.simbolo = simbolo;
        this.volteado = false;
        this.emparejado = false;
    }

    // Nos permite voltear un bloque oculto.
    public void voltear() {
        if (!emparejado) {
            volteado = true;
        }
    }

    // Oculta el bloque si no está emparejado.
    public void ocultar() {
        if (!emparejado) {
            volteado = false;
        }
    }

    // Marca el bloque como parte de una pareja encontrada.
    public void emparejar() {
        emparejado = true;
        volteado = true;
    }

    // Compara el símbolo con el de otro bloque.
    public boolean coincideCon(Bloque otroBloque) {
        return simbolo.equals(otroBloque.getSimbolo());
    }

    public String getSimbolo() {
        return simbolo;
    }

    public boolean isVolteado() {
        return volteado;
    }

    public boolean isEmparejado() {
        return emparejado;
    }
}
