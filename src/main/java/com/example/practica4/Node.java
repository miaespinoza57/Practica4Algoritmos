package com.example.practica4;

import java.util.ArrayList;

/**
 * Clase Node
 * Modelo de nodo para una lista enlazada de 8 vías (Red Octogonal).
 */
public class Node {

    private Casilla casilla;

    // Punteros para las 8 direcciones posibles
    private Node up, down,
            left, right,
            downLeft, downRight,
            upLeft, upRight;

    // Constructor que inicializa los enlaces en nulo
    public Node(Casilla casilla) {
        this.casilla = casilla;

        up = null; down = null;
        left = null; right = null;
        downLeft = null; downRight = null;
        upLeft = null; upRight = null;
    }

    // Verifica si el valor del nodo actual hace match con otro
    public boolean isMatchValue(Node input) {
        if (input == null) return false;
        return casilla.compareTo(input.casilla) == 0;
    }

    // Getters y Setters para navegación (se omiten comentarios individuales por ser repetitivos)
    public Node getDown() { return down; }
    public void setDown(Node down) { this.down = down; }
    public Node getLeft() { return left; }
    public void setLeft(Node left) { this.left = left; }
    public Node getRight() { return right; }
    public void setRight(Node right) { this.right = right; }
    public Node getDownLeft() { return downLeft; }
    public void setDownLeft(Node downLeft) { this.downLeft = downLeft; }
    public Node getDownRight() { return downRight; }
    public void setDownRight(Node downRight) { this.downRight = downRight; }
    public Node getUpLeft() { return upLeft; }
    public void setUpLeft(Node upLeft) { this.upLeft = upLeft; }
    public Node getUpRight() { return upRight; }
    public void setUpRight(Node upRight) { this.upRight = upRight; }
    public Node getUp() { return up; }
    public void setUp(Node up) { this.up = up; }

    // Retorna el valor numérico de la casilla
    public int getNumber() { return casilla.getNumero(); }

    // Define el valor numérico directamente
    public void setNumber(int number) { casilla.setNumero(number); }

    // Texto de la casilla
    @Override
    public String toString() { return casilla.toString(); }


}