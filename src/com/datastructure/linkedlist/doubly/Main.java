package com.datastructure.linkedlist.doubly;

import java.util.Scanner;

public class Main {
    static DoublyLinkedList<String> list = new DoublyLinkedList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("***********MEN*************");
            System.out.println("1. agregar");
            System.out.println("2. Mostrar");
            System.out.println("3. Buscar ");
            System.out.println("4. Modificar ");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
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
                    System.out.println(" inválida.");
                    break;
            }
        } while (opcion != 4);

        scanner.close();
    }
    public static void add() {
        System.out.print("agrega ");
        String valor = scanner.nextLine();
        list.add(valor);
        System.out.println(" agregado.");
    }
    public static void buscar() {
        System.out.print("Ingrese : ");
        String valor = scanner.nextLine();
        boolean encontrado = list.contains(valor);
        System.out.println(encontrado ? " encontrado." : " NO encontrado.");
    }

    public static void modificar() {
        System.out.print("  modificar: ");
        String viejo = scanner.nextLine();

        if (!list.contains(viejo)) {
            System.out.println(" no existe.");
            return;
        }

        System.out.print("Nuevo: ");
        String nuevo = scanner.nextLine();

        int tamaño = list.size();
        int modificados = 0;

        for (int i = 0; i < tamaño; i++) {
            if (list.get(i).equals(viejo)) {
                list.remove(viejo);
                list.add(nuevo);
                modificados++;
            }
        }

        System.out.println( modificados );
    }
}
