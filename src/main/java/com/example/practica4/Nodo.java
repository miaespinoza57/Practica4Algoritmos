package com.example.practica4;

/**
 * Clase Nodo Genérico
 * Funciona como el contenedor básico para la Lista Simple.
 */
public class Nodo <T>{
    private T info;
    private  Nodo <T> sig;

    public Nodo(){
        info = null;
    }

    public Nodo(T info) {
        this.info=info;
    }

    public Nodo(T info, Nodo <T> sig) {
        this.info=info;
        this.sig = sig;
    }

    // Define el siguiente nodo en la lista
    public void setSiguiente(Nodo <T> sig) {
        this.sig = sig;
    }

    // Define la información almacenada
    public void setInfo(T info) {
        this.info = info;
    }

    // Obtiene la información del nodo
    public T getInfo() {
        return info;
    }

    // Devuelve la referencia al siguiente nodo
    public Nodo <T> sig() {
        return sig;
    }

    @Override
    public String toString() {
        return info + " sig: " + sig;
    }
}