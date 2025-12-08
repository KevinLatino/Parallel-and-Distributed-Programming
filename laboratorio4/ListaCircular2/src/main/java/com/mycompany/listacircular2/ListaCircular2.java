/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.listacircular2;

import java.util.Scanner;

/**
 *
 * @author alejandroquesadaruiz
 */

public class ListaCircular2 {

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

    // Inserta un elemento al final de la lista
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            last = newNode;
            last.next = last;
        } else {
            newNode.next = last.next;
            last.next = newNode;
            last = newNode;
        }

        size++;
    }

    // Muestra la lista una sola vez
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

    // Verifica que no existan enlaces rotos
    public boolean checkCircularIntegrity() {
        if (isEmpty()) {
            return false;
        }

        Node first = last.next;
        Node current = first;

        do {
            if (current.next == null) {
                return false;
            }
            current = current.next;
        } while (current != first);

        return true;
    }

    // Metodo principal para prueba con ingreso del usuario
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaCircular2 list = new ListaCircular2();

        System.out.print("Cuantos elementos desea ingresar: "); // español
        int amount = sc.nextInt();

        for (int i = 0; i < amount; i++) {
            System.out.print("Digite un numero: "); // español
            int value = sc.nextInt();
            list.insertAtEnd(value);
        }

        System.out.println("\nLista circular recorrida una sola vez:"); // español
        list.showOnce();

        sc.close();
    }
}