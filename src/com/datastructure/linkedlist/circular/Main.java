package com.datastructure.linkedlist.circular;
import java.util.Scanner;

public class Main {
    static CircularLinkedList<String> list = new CircularLinkedList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int option;

        do {

            System.out.println("*********MENU************");
            System.out.println("1. agregar");
            System.out.println("2. Mostrar lista");
            System.out.println("3. Buscar elemento");
            System.out.println("4. Modificar elemento");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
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

        } while (option != 4);

        scanner.close();
    }
    // Agrega esta función al final, junto con las demás:
    public static void add() {
        System.out.print(" agregar: ");
        String valor = scanner.nextLine();
        list.add(valor);
        System.out.println(" agregado.");
    }




    public static void buscar() {
        System.out.print(" buscar: ");
        String valor = scanner.nextLine();
        if (list.contains(valor)) {
            System.out.println(" encontrado.");
        } else {
            System.out.println(" NO encontrado.");
        }
    }

    public static void modificar() {
        System.out.print("modificar: ");
        String antiguo = scanner.nextLine();

        if (!list.contains(antiguo)) {
            System.out.println(" no existe.");
            return;
        }

        System.out.print("Nuevo : ");
        String nuevo = scanner.nextLine();

        int size = list.size();
        int modificados = 0;

        for (int i = 0; i < size; i++) {
            String actual = list.get(i);
            if (actual.equals(antiguo)) {
                list.remove(antiguo);
                list.add(nuevo);
                modificados++;
            }
        }

        if (modificados > 0) {
            System.out.println(modificados );
        } else {
            System.out.println("No se encontró ");
        }
    }


}
