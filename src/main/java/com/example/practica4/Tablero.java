package com.example.practica4;

import java.util.Random;

/**
 * Clase Tablero
 * Gestiona la estructura de red de los nodos y las reglas de vecindad lógica.
 */
public class Tablero {

    private ListaSimple<Node> nodos;
    private int filas;
    private int columnas;

    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        nodos = new ListaSimple<>();
        crearTablero();
        conectarNodos();
    }

    // Traduce coordenadas (fila, col) a un índice en la lista simple
    public Node getNode(int fila, int col) {//Sirve para conector los nodos
        int indice = fila * columnas + col;
        Nodo<Node> actual = nodos.getInicio();
        for (int k = 0; k < indice; k++) {
            if (actual == null) return null;
            actual = actual.sig();
        }
        return actual != null ? actual.getInfo() : null;
    }

    // Llena la lista simple con nodos que contienen números aleatorios
    private void crearTablero() {
        Random rand = new Random();
        for (int i = 0; i < filas * columnas; i++) {
            nodos.insertarFinal(new Node(new Casilla(rand.nextInt(9) + 1)));//la mamushka
        }
    }

    // Establece los punteros entre los nodos (8 direcciones)
    private void conectarNodos() {
        // limpiar conexiones previas para evitar errores al agregar filas
        Nodo<Node> cursor = nodos.getInicio();
        while (cursor != null) {
            Node n = cursor.getInfo();
            n.setUp(null); n.setDown(null); n.setLeft(null); n.setRight(null);
            n.setUpLeft(null); n.setUpRight(null); n.setDownLeft(null); n.setDownRight(null);
            cursor = cursor.sig();
        }

        // Conecta cada nodo con sus vecinos en la cuadrícula,recorrer el tablero
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Node actual = getNode(i, j);//tienen vecinos?
                if (i > 0)               actual.setUp(getNode(i - 1, j));//Sube una fila, misma columna.
                if (i < filas - 1)       actual.setDown(getNode(i + 1, j));//Baja una fila, misma columna.
                if (j > 0)               actual.setLeft(getNode(i, j - 1));//Misma fila, una columna a la izquierda.
                if (j < columnas - 1)    actual.setRight(getNode(i, j + 1));//Misma fila, una columna a la derecha.
                if (i > 0 && j > 0)               actual.setUpLeft(getNode(i-1, j-1));//diagonal Arriba-Izquierda
                if (i > 0 && j < columnas - 1)    actual.setUpRight(getNode(i-1, j+1));//diagonal Abajo-Derecha
                if (i < filas-1 && j > 0)         actual.setDownLeft(getNode(i+1, j-1));
                if (i < filas-1 && j < columnas-1)actual.setDownRight(getNode(i+1, j+1));
            }
        }

        // conecta el final de una fila con el inicio de la siguiente
        for (int i = 0; i < filas - 1; i++) {
            Node finFila = getNode(i, columnas - 1); // El último de la fila actual
            Node inicioSig = getNode(i + 1, 0);      // El primero de la fila de abajo
            finFila.setRight(inicioSig);            // Derecha del último apunta al primero de abajo
            inicioSig.setLeft(finFila);             // Izquierda del primero apunta al último de arriba
        }
    }

    // Agrega una nueva fila de números al final del tablero
    public void agregarFila() {
        Random rand = new Random();
        for (int j = 0; j < columnas; j++) {
            nodos.insertarFinal(new Node(new Casilla(rand.nextInt(9) + 1)));
        }
        filas++;
        conectarNodos(); // Reconecta la red para incluir los nuevos nodos
    }

    // Valida si dos nodos cumplen la regla de match (no pueden ser ceros)
    public boolean esMatch(Node a, Node b) {
        if (a == null || b == null) return false;
        if (a.getNumber() == 0 || b.getNumber() == 0) return false;
        return a.isMatchValue(b);
    }

    // "Elimina" los nodos poniendo su valor numérico en cero
    public void eliminar(Node a, Node b) {
        if (a != null) a.setNumber(0);
        if (b != null) b.setNumber(0);
    }

    // Cuenta cuántas combinaciones posibles quedan en el tablero actual
    public int contarMatches() {
        int contador = 0;
        String[] dirs = {"UP","DOWN","LEFT","RIGHT","UL","UR","DL","DR"};
        Nodo<Node> cursor = nodos.getInicio();
        while (cursor != null) {
            Node actual = cursor.getInfo();
            if (actual.getNumber() != 0) {
                for (String dir : dirs) {
                    Node sig = buscarSiguienteActivo(actual, dir);
                    if (sig != null && esMatch(actual, sig)) contador++;
                }
            }
            cursor = cursor.sig();
        }
        return contador / 2; // Se divide entre 2 porque cada match se cuenta dos veces
    }

    // Busca el primer nodo con valor diferente a cero en una dirección dada
    public Node buscarSiguienteActivo(Node inicio, String direccion) {
        Node actual = obtenerVecinoDirecto(inicio, direccion);
        while (actual != null && actual.getNumber() == 0) {
            actual = obtenerVecinoDirecto(actual, direccion); // Salta los ceros
        }
        return actual;
    }

    // Retorna el vecino físico inmediato según la dirección
    private Node obtenerVecinoDirecto(Node n, String dir) {
        switch (dir) {
            case "UP":    return n.getUp();
            case "DOWN":  return n.getDown();
            case "LEFT":  return n.getLeft();
            case "RIGHT": return n.getRight();
            case "UL":    return n.getUpLeft();
            case "UR":    return n.getUpRight();
            case "DL":    return n.getDownLeft();
            case "DR":    return n.getDownRight();
            default:      return null;
        }
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
}