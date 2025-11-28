package contact;
import java.util.ArrayList;
import java.util.Scanner;


public class ContactApp {
    public static void main(String[] args){
        ArrayList<Contact> contacts = new ArrayList<>();
        System.out.println("Contact Manager - Version Inicial");
        System.out.println("Copyright 2025 – Todos los derechos reservados");
        
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("1) Agregar contacto");
            System.out.println("2) Listar");
            System.out.println("0) Salir");
            String option = sc.nextLine();
            
            if(option.equals("1")){
                System.out.print("Nombre: ");
                String n = sc.nextLine();
                System.out.print("Teléfono: ");
                String p = sc.nextLine();
                System.out.print("Email: ");
                String e = sc.nextLine();
                
                contacts.add(new Contact(n, p, e));
                System.out.println("Contacto agregado.\n");
            }
            
             if(option.equals("2")){
                System.out.println("Listado de contactos:");
                for(Contact c : contacts){
                    System.out.println(c);
                }
             }
             
             if(option.equals("0")){
                 break;
             }
        }
    }
    
    
}
