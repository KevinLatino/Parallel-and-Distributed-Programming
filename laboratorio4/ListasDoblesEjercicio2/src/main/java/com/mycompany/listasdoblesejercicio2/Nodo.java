package com.mycompany.listasdoblesejercicio2;

/**
 * Clase Nodo para la lista doblemente enlazada
 * Cada nodo contiene un dato entero y referencias al nodo anterior y siguiente
 *
 * @author Usuario
 */
public class Nodo {
    private int dato;
    private Nodo anterior;
    private Nodo siguiente;

    /**
     * Constructor que inicializa un nodo con un dato
     * @param dato el valor entero a almacenar en el nodo
     */
    public Nodo(int dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    // Getters y Setters
    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public Nodo getAnterior() {
        return anterior;
    }

    public void setAnterior(Nodo anterior) {
        this.anterior = anterior;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
