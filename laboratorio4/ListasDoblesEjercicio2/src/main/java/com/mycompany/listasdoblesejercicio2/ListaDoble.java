package com.mycompany.listasdoblesejercicio2;

/**
 * Clase ListaDoble que implementa una lista doblemente enlazada
 * Permite inserción al final, recorrido bidireccional y validación de estructura
 *
 * @author Usuario
 */
public class ListaDoble {
    private Nodo cabeza;  // Primer nodo de la lista
    private Nodo cola;    // Último nodo de la lista

    /**
     * Constructor que inicializa una lista vacía
     */
    public ListaDoble() {
        this.cabeza = null;
        this.cola = null;
    }

    /**
     * Verifica si la lista está vacía
     * @return true si la lista está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return cabeza == null;
    }

    /**
     * Inserta un nuevo nodo al final de la lista
     * Este método maneja tres casos:
     * 1. Lista vacía: el nuevo nodo es cabeza y cola
     * 2. Lista con elementos: se enlaza correctamente con el último nodo
     *
     * @param dato el valor a insertar al final de la lista
     */
    public void insertarAlFinal(int dato) {
        Nodo nuevoNodo = new Nodo(dato);

        // Caso 1: Lista vacía
        if (estaVacia()) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
            System.out.println("Nodo " + dato + " insertado como primer elemento de la lista.");
        } else {
            // Caso 2: Lista con elementos
            // Enlazar el último nodo actual con el nuevo nodo
            cola.setSiguiente(nuevoNodo);
            nuevoNodo.setAnterior(cola);
            cola = nuevoNodo;
            System.out.println("Nodo " + dato + " insertado al final de la lista.");
        }
    }

    /**
     * Recorre la lista desde el primer nodo hasta el último
     * Muestra cada elemento en orden de inserción
     */
    public void recorrerAdelante() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.println("\n=== Recorrido desde el INICIO hacia el FINAL ===");
        Nodo actual = cabeza;
        int posicion = 1;

        while (actual != null) {
            System.out.println("Posición " + posicion + ": " + actual.getDato());
            actual = actual.getSiguiente();
            posicion++;
        }
        System.out.println("==============================================");
    }

    /**
     * Recorre la lista desde el último nodo hasta el primero
     * Muestra cada elemento en orden inverso
     */
    public void recorrerAtras() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.println("\n=== Recorrido desde el FINAL hacia el INICIO ===");
        Nodo actual = cola;
        int posicion = 1;

        while (actual != null) {
            System.out.println("Posición " + posicion + ": " + actual.getDato());
            actual = actual.getAnterior();
            posicion++;
        }
        System.out.println("==============================================");
    }

    /**
     * Valida la estructura de la lista doblemente enlazada
     * Verifica que todos los enlaces (anterior y siguiente) estén correctamente asignados
     *
     * Comprueba:
     * 1. El primer nodo no tiene nodo anterior
     * 2. El último nodo no tiene nodo siguiente
     * 3. Cada enlace siguiente tiene su correspondiente enlace anterior
     * 4. La cola apunta al último nodo alcanzable desde la cabeza
     *
     * @return true si la estructura es válida, false en caso contrario
     */
    public boolean validarEstructura() {
        System.out.println("\n=== Validando estructura de la lista ===");

        // Lista vacía es válida
        if (estaVacia()) {
            System.out.println("Lista vacía - Estructura válida.");
            return true;
        }

        // Validación 1: La cabeza no debe tener nodo anterior
        if (cabeza.getAnterior() != null) {
            System.out.println("ERROR: La cabeza tiene un nodo anterior (debería ser null).");
            return false;
        }
        System.out.println("✓ La cabeza no tiene nodo anterior.");

        // Validación 2: Recorrer hacia adelante y verificar enlaces
        Nodo actual = cabeza;
        int contador = 0;

        while (actual != null) {
            contador++;

            // Si hay un nodo siguiente, verificar que su anterior apunte de vuelta
            if (actual.getSiguiente() != null) {
                if (actual.getSiguiente().getAnterior() != actual) {
                    System.out.println("ERROR: Enlace roto en el nodo " + actual.getDato());
                    System.out.println("El nodo siguiente no apunta correctamente hacia atrás.");
                    return false;
                }
            }

            // Si llegamos al final, verificar que sea la cola
            if (actual.getSiguiente() == null) {
                if (actual != cola) {
                    System.out.println("ERROR: El último nodo no coincide con la cola.");
                    return false;
                }
            }

            actual = actual.getSiguiente();
        }
        System.out.println("✓ Todos los enlaces SIGUIENTE -> ANTERIOR están correctos.");

        // Validación 3: La cola no debe tener nodo siguiente
        if (cola.getSiguiente() != null) {
            System.out.println("ERROR: La cola tiene un nodo siguiente (debería ser null).");
            return false;
        }
        System.out.println("✓ La cola no tiene nodo siguiente.");

        // Validación 4: Recorrer hacia atrás desde la cola
        actual = cola;
        int contadorAtras = 0;

        while (actual != null) {
            contadorAtras++;

            // Si hay un nodo anterior, verificar que su siguiente apunte de vuelta
            if (actual.getAnterior() != null) {
                if (actual.getAnterior().getSiguiente() != actual) {
                    System.out.println("ERROR: Enlace roto en el nodo " + actual.getDato());
                    System.out.println("El nodo anterior no apunta correctamente hacia adelante.");
                    return false;
                }
            }

            // Si llegamos al inicio, verificar que sea la cabeza
            if (actual.getAnterior() == null) {
                if (actual != cabeza) {
                    System.out.println("ERROR: El primer nodo no coincide con la cabeza.");
                    return false;
                }
            }

            actual = actual.getAnterior();
        }
        System.out.println("✓ Todos los enlaces ANTERIOR -> SIGUIENTE están correctos.");

        // Validación 5: Ambos recorridos deben contar la misma cantidad de nodos
        if (contador != contadorAtras) {
            System.out.println("ERROR: Inconsistencia en el conteo de nodos.");
            System.out.println("Hacia adelante: " + contador + " nodos");
            System.out.println("Hacia atrás: " + contadorAtras + " nodos");
            return false;
        }
        System.out.println("✓ Ambos recorridos cuentan " + contador + " nodo(s).");

        System.out.println("\n¡ESTRUCTURA VÁLIDA! La lista está correctamente enlazada.");
        System.out.println("==========================================");
        return true;
    }

    /**
     * Obtiene la cantidad de nodos en la lista
     * @return número de elementos en la lista
     */
    public int obtenerTamanio() {
        int tamanio = 0;
        Nodo actual = cabeza;

        while (actual != null) {
            tamanio++;
            actual = actual.getSiguiente();
        }

        return tamanio;
    }
}
