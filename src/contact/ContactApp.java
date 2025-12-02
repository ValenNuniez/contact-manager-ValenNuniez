package contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ContactApp {

    private static List<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option = 0;

        do {
            System.out.println("\n=== Contact Manager ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Guardar contactos en archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            option = Integer.parseInt(sc.nextLine());
            switch (option) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    listContacts();
                    break;
                case 3:
                    saveContacts();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion inválida.");
            }
        } while (option != 0);

        ArrayList<Contact> contacts = new ArrayList<>();
        System.out.println("Contact Manager - Version Inicial");
        System.out.println("Copyright 2025 – Todos los derechos reservados");

        while (true) {
            System.out.println("1) Agregar contacto");
            System.out.println("2) Listar");
            System.out.println("0) Salir");
            option = Integer.parseInt(sc.nextLine());

            if (option == 1) {
                System.out.print("Nombre: ");
                String n = sc.nextLine();
                System.out.print("Teléfono: ");
                String p = sc.nextLine();
                System.out.print("Email: ");
                String e = sc.nextLine();

                contacts.add(new Contact(n, p, e));
                System.out.println("Contacto agregado.\n");
            }

            if (option == 2) {
                System.out.println("Listado de contactos:");
                for (Contact c : contacts) {
                    System.out.println(c);
                }
            }

            if (option == 0) {
                break;
            }
        }
    }

    private static void addContact(Scanner sc) {
        System.out.println("Nombre: ");
        String name = sc.nextLine();

        System.out.println("Teelefono: ");
        String phone = sc.nextLine();

        System.out.println("Email: ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contacto agregado.");
    }

    private static void listContacts() {
        System.out.println("\n---Lista de contactos---");

        if (contacts.isEmpty()) {
            System.out.println("No hay contactos agregados.");
        } else {
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
    }

    private static void saveContacts() {
        ContactStorage.saveToFile(contacts);
    }

}
