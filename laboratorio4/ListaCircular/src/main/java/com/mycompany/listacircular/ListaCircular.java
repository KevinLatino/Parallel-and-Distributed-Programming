/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listacircular;

import java.util.Scanner; 

/**
 *
 * @author alejandroquesadaruiz
 */

public class ListaCircular {

    // Clase nodo para representar un elemento
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node last;
    private int size;

    // Verifica si la lista esta vacia
    public boolean isEmpty() {
        return last == null;
    }

    // Inserta un elemento al inicio de la lista
    public void insertAtStart(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            last = newNode;
            last.next = last;
        } else {
            newNode.next = last.next;
            last.next = newNode;
        }

        size++;
    }

    // Muestra la lista una sola vuelta
    public void showOnce() {
        if (isEmpty()) {
            System.out.println("Lista vacia");
            return;
        }

        Node first = last.next;
        Node current = first;

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != first);

        System.out.println();
    }

    // Metodo principal para pruebas con ingreso de usuario
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaCircular list = new ListaCircular();

        System.out.print("Cuantos elementos desea ingresar: ");
        int amount = scanner.nextInt();

        for (int i = 0; i < amount; i++) {
            System.out.print("Digite un numero: ");
            int value = scanner.nextInt();
            list.insertAtStart(value);
        }

        System.out.println("\nLista circular recorrida una sola vez:");
        list.showOnce();

        scanner.close();
    }
}