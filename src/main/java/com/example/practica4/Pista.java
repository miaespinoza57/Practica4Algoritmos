package com.example.practica4;

/**
 * Clase Pista
 * Almacena temporalmente una pareja de nodos que hacen match para marcarlos en la GUI.
 */
public class Pista {
    private Node origen, destino;

    public Pista(Node origen, Node destino) {
        this.origen = origen;
        this.destino = destino;
    }

    public Node getOrigen() { return origen; }
    public Node getDestino() { return destino; }
}
