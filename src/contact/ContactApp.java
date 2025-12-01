package contact;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ContactApp {
    private static List<Contact> contacts = new ArrayList<>();

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int option = 0;
        
        do{
            System.out.println("\n=== Contact Manager ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Guardar contactos en archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            option = Integer.parseInt(sc.nextLine()); 
            switch(option){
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
        }while(option != 0); 
        
    }
    
    private static void addContact(Scanner sc){
        System.out.println("Nombre: ");
        String name = sc.nextLine(); 
        
        System.out.println("Teelefono: ");
        String phone = sc.nextLine(); 
        
        System.out.println("Email: ");
        String email = sc.nextLine(); 
        
        contacts.add(new Contact(name, phone, email)); 
        System.out.println("Contacto agregado.");
    }
    
    private static void listContacts(){
        System.out.println("\n---Lista de contactos---");
        
        if(contacts.isEmpty()){
            System.out.println("No hay contactos agregados.");
        }else{
            for(Contact c : contacts){
                System.out.println(c);
            }
        }
    }
    
    private static void saveContacts(){
        ContactStorage.saveToFile(contacts);  
    }
    
}
