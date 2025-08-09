package com.datastructure.linkedlist.singly;

import java.util.Scanner;

public class Main {
    static SinglyLinkedList<String> list = new SinglyLinkedList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("**************MENU******************");
            System.out.println("1. agregar ");
            System.out.println("2. Mostrar ");
            System.out.println("3. Buscar ");
            System.out.println("4. Modificar ");

            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    add();
                    break;
                case 2:
                    System.out.println(list);
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    modificar();
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (opcion != 4);

        scanner.close();
    }
    public static void add() {
        System.out.print("  agregar: ");
        String valor = scanner.nextLine();
        list.add(valor);  // agrega al final de la lista simplemente enlazada
        System.out.println(" agregado.");
    }


    public static void buscar() {
        System.out.print("Ingrese   ");
        String valor = scanner.nextLine();
        boolean encontrado = list.contains(valor);
        System.out.println(encontrado ? " encontrado." : " NO encontrado.");
    }

    public static void modificar() {
        System.out.print(" modificar: ");
        String viejo = scanner.nextLine();

        if (!list.contains(viejo)) {
            System.out.println(" no existe.");
            return;
        }

        System.out.print("Nuevo : ");
        String nuevo = scanner.nextLine();

        int size = list.size();
        int modificados = 0;
        SinglyLinkedList<String> tempList = new SinglyLinkedList<>();

        for (int i = 0; i < size; i++) {
            String actual = list.get(i);
            if (actual.equals(viejo)) {
                tempList.add(nuevo);
                modificados++;
            } else {
                tempList.add(actual);
            }
        }
        list = tempList;

        System.out.println( modificados );
    }
}
