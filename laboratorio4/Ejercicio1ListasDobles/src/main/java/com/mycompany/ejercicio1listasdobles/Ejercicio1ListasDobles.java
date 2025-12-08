package com.mycompany.ejercicio1listasdobles;

import java.util.Scanner;

public class Ejercicio1ListasDobles {

    private static class Nodo {
        int dato;
        Nodo siguiente;
        Nodo anterior;

        public Nodo(int dato) {
            this.dato = dato;
        }
    }

    private static class ListaDoble {

        private Nodo inicio;
        private Nodo fin;

        public void insertarInicio(int dato) {
            Nodo nuevo = new Nodo(dato);

            if (inicio == null) {
                inicio = nuevo;
                fin = nuevo;
                return;
            }

            nuevo.siguiente = inicio;
            inicio.anterior = nuevo;
            inicio = nuevo;
        }

        public void mostrarAdelante() {
            if (inicio == null) {
                System.out.println("Lista vacía");
                return;
            }

            Nodo actual = inicio;
            System.out.println("Contenido de la lista (inicio → fin):");

            while (actual != null) {
                System.out.print(actual.dato + " ");
                actual = actual.siguiente;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ListaDoble lista = new ListaDoble();

        System.out.print("¿Cuántos elementos desea insertar al inicio? ");
        int cantidad = sc.nextInt();

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Digite un número: ");
            int dato = sc.nextInt();
            lista.insertarInicio(dato);
        }

        System.out.println("\nMostrando lista:");
        lista.mostrarAdelante();
    }
}
