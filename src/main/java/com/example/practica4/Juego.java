package com.example.practica4;

/**
 * Clase Juego
 * Coordina la lógica, el historial (Undo) y el estado general de la partida.
 */
public class Juego {
    private Tablero tablero;
    private ListaSimple<Movimiento> historial; // movimientos para deshacer
    private int matchesEncontrados;
    private int sumaTotalPuntos;

    public Juego(int filas, int columnas) {
        tablero = new Tablero(filas, columnas);
        historial = new ListaSimple<>();
        matchesEncontrados = 0;
        sumaTotalPuntos = 0;
    }

    // Intenta realizar una jugada entre dos nodos seleccionados
    public boolean hacerMovimiento(Node a, Node b) {
        if (a == null || b == null || a == b) return false;
        if (a.getNumber() == 0 || b.getNumber() == 0) return false;
        if (!a.isMatchValue(b)) return false;

        // Valida si son vecinos lógicos  sin ver los 0
        if (!sonVecinosConSaltos(a, b)) return false;

        // Registra el movimiento en el historial antes de eliminar
        Movimiento mov = new Movimiento(a, b);
        historial.insertarInicio(mov);
        sumaTotalPuntos += mov.getPuntosMatch();
        tablero.eliminar(a, b);
        matchesEncontrados++;
        return true;
    }

    // Verifica en las 8 direcciones si el nodo B es el siguiente activo de A
    private boolean sonVecinosConSaltos(Node a, Node b) {
        String[] direcciones = {"UP", "DOWN", "LEFT", "RIGHT", "UL", "UR", "DL", "DR"};
        for (String dir : direcciones) {
            if (tablero.buscarSiguienteActivo(a, dir) == b) return true;
        }
        return false;
    }

    // Revierte el último movimiento registrado en la lista
    public void deshacer() {
        if (historial.estaVacia()) return;

        Nodo<Movimiento> nodo = historial.eliminaInicio();
        Movimiento mov = nodo.getInfo();
        sumaTotalPuntos -= mov.getPuntosMatch();

        // Restaura los valores originales en los nodos
        mov.getN1().setNumber(mov.getValor1());
        mov.getN2().setNumber(mov.getValor2());
        matchesEncontrados--;
    }

    public int getSumaTotalPuntos() { return sumaTotalPuntos; }
    public int getMatchesEncontrados() { return matchesEncontrados; }
    public int getMatchesRestantes() { return tablero.contarMatches(); }
    public Tablero getTablero() { return tablero; }
    public ListaSimple<Movimiento> getHistorial() { return historial; }

    // Escanea el tablero para sugerir un movimiento válido al usuario
    public Pista darPista() {
        for (int i = 0; i < tablero.getFilas(); i++) {
            for (int j = 0; j < tablero.getColumnas(); j++) {
                Node actual = tablero.getNode(i, j);
                if (actual.getNumber() == 0) continue;
                String[] dirs = {"UP", "DOWN", "LEFT", "RIGHT", "UL", "UR", "DL", "DR"};
                for (String d : dirs) {
                    Node sig = tablero.buscarSiguienteActivo(actual, d);
                    if (sig != null && actual.isMatchValue(sig)) return new Pista(actual, sig);
                }
            }
        }
        return null;
    }

    // Determina si ya no existen jugadas posibles
    public boolean juegoTerminado() { return darPista() == null; }
}