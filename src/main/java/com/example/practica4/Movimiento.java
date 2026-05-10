package com.example.practica4;
/**
 * Clase Movimiento
 * Almacena los datos de una jugada realizada para permitir el Undo.
 */
public class Movimiento {
    private Node n1, n2;
    private int valor1, valor2, puntosMatch;

    public Movimiento(Node n1, Node n2) {
        this.n1 = n1;
        this.n2 = n2;
        this.valor1 = n1.getNumber(); // Guarda el valor antes de borrarlo
        this.valor2 = n2.getNumber();
        this.puntosMatch = valor1 + valor2; // La puntuación es la suma de ambos
    }

    public Node getN1() { return n1; }
    public Node getN2() { return n2; }
    public int getValor1() { return valor1; }
    public int getValor2() { return valor2; }
    public int getPuntosMatch() { return puntosMatch; }
}