package com.example.practica4;

/**
 * Clase ListaSimple
 * Gestiona una secuencia lineal de nodos para el tablero y el historial.
 */
public class ListaSimple<T> {
    private Nodo<T> inicio;

    // Inicializa la lista vacía
    public ListaSimple() {
        inicio = null;
    }

    // Agrega un elemento al principio de la lista
    public void insertarInicio(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        n.setSiguiente(inicio);
        inicio = n;
    }

    // Agrega un elemento al final de la lista
    public void insertarFinal(T dato) {
        Nodo<T> n = new Nodo<>(dato);

        if (inicio == null) {
            inicio = n;
        } else {
            Nodo<T> r = inicio;
            while (r.sig() != null) {
                r = r.sig();
            }
            r.setSiguiente(n);
        }
    }

    // Elimina el primer elemento
    public Nodo<T> eliminaInicio() {
        if (inicio == null) {
            System.out.println("Lista vacía");
            return null;
        }

        Nodo<T> eliminado = inicio;
        inicio = inicio.sig();
        eliminado.setSiguiente(null);

        return eliminado;
    }

    // Elimina el último elemento de la lista
    public Nodo<T> eliminaFin() {
        if (inicio == null) {
            System.out.println("Lista vacía");
            return null;
        }

        if (inicio.sig() == null) {
            Nodo<T> eliminado = inicio;
            inicio = null;
            return eliminado;
        }

        Nodo<T> r = inicio;
        Nodo<T> anterior = null;

        while (r.sig() != null) {
            anterior = r;
            r = r.sig();
        }

        anterior.setSiguiente(null);
        return r;
    }

    // Retorna una cadena con todos los elementos
    public String mostrarLista() {
        StringBuilder cadena = new StringBuilder();

        if (inicio == null) {
            return "Lista vacía";
        }

        Nodo<T> r = inicio;

        while (r != null) {
            cadena.append(r.getInfo()).append(" -> ");
            r = r.sig();
        }

        cadena.append("null");

        return cadena.toString();
    }

    // Verifica si la lista no tiene elementos
    public boolean estaVacia() {
        return inicio == null;
    }

    // Obtiene el nodo inicial de la lista
    public Nodo<T> getInicio() {
        return inicio;
    }
}