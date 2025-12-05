package com.mycompany.listasdoblesejercicio2;

import java.util.Scanner;

/**
 * Ejercicio 2 - Listas Doblemente Enlazadas
 *
 * Implementación que incluye:
 * - Inserción al final de la lista
 * - Recorrido desde el inicio hacia el final
 * - Recorrido desde el final hacia el inicio
 * - Validación de la estructura de la lista (enlaces dobles correctos)
 *
 * @author Usuario
 */
public class ListasDoblesEjercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDoble lista = new ListaDoble();
        int opcion;

        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");

            // Validación de entrada
            while (!scanner.hasNextInt()) {
                System.out.println("Error: Debe ingresar un número.");
                System.out.print("Seleccione una opción: ");
                scanner.next();
            }

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    insertarElemento(scanner, lista);
                    break;

                case 2:
                    lista.recorrerAdelante();
                    break;

                case 3:
                    lista.recorrerAtras();
                    break;

                case 4:
                    lista.validarEstructura();
                    break;

                case 5:
                    mostrarInformacion(lista);
                    break;

                case 6:
                    System.out.println("\n==============================================");
                    System.out.println("Gracias por usar el programa.");
                    System.out.println("==============================================");
                    break;

                default:
                    System.out.println("\nOpción no válida. Intente nuevamente.");
            }

            if (opcion != 6) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine(); // Consumir el salto de línea
                scanner.nextLine(); // Esperar a que el usuario presione Enter
            }

        } while (opcion != 6);

        scanner.close();
    }

    /**
     * Muestra el menú principal de opciones
     */
    private static void mostrarMenu() {
        System.out.println("\n==============================================");
        System.out.println("     LISTA DOBLEMENTE ENLAZADA - EJERCICIO 2");
        System.out.println("==============================================");
        System.out.println("1. Insertar elemento al final");
        System.out.println("2. Recorrer lista (Inicio → Final)");
        System.out.println("3. Recorrer lista (Final → Inicio)");
        System.out.println("4. Validar estructura de la lista");
        System.out.println("5. Mostrar información de la lista");
        System.out.println("6. Salir");
        System.out.println("==============================================");
    }

    /**
     * Solicita un número al usuario e inserta un elemento al final de la lista
     *
     * @param scanner objeto Scanner para leer entrada del usuario
     * @param lista la lista donde se insertará el elemento
     */
    private static void insertarElemento(Scanner scanner, ListaDoble lista) {
        System.out.print("\nIngrese el valor a insertar: ");

        // Validación de entrada
        while (!scanner.hasNextInt()) {
            System.out.println("Error: Debe ingresar un número entero.");
            System.out.print("Ingrese el valor a insertar: ");
            scanner.next();
        }

        int valor = scanner.nextInt();
        lista.insertarAlFinal(valor);
    }

    /**
     * Muestra información general sobre la lista
     *
     * @param lista la lista de la cual mostrar información
     */
    private static void mostrarInformacion(ListaDoble lista) {
        System.out.println("\n=== Información de la Lista ===");

        if (lista.estaVacia()) {
            System.out.println("Estado: VACÍA");
            System.out.println("Cantidad de elementos: 0");
        } else {
            System.out.println("Estado: CONTIENE ELEMENTOS");
            System.out.println("Cantidad de elementos: " + lista.obtenerTamanio());
        }

        System.out.println("===============================");
    }
}
