package com.example.practica4;

/**
 * Clase Casilla
 * Representa el valor numérico y las reglas de comparación del juego.
 */
public class Casilla implements Comparable<Casilla> {

    private int numero;

    // Constructor con el valor numérico
    public Casilla(int numero) {
        this.numero = numero;
    }

    // Obtiene el número almacenado
    public int getNumero() {
        return numero;
    }

    // Define un nuevo número
    public void setNumero(int numero) {
        this.numero = numero;
    }

    // Verifica si hay match (iguales o suman 10)
    public boolean esMatch(Casilla otra) {
        if (otra == null) return false;

        return this.numero == otra.numero ||
                (this.numero + otra.numero == 10);
    }

    // devuelve 0 si hay match
    @Override
    public int compareTo(Casilla otra) {
        return esMatch(otra) ? 0 : 1;
    }
    @Override
    public String toString() {
        return String.valueOf(numero);
    }
}