package Tarea1;

import java.util.Scanner;

public class Ejercicio2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su cédula: ");
        String cedula = scanner.nextLine();
        System.out.print("Ingrese su nombre: ");
        String nombres = scanner.nextLine();
        System.out.print("Ingrese su numero de teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Ingrese su email: ");
        String email = scanner.nextLine();

        if (cedula.isEmpty() || nombres.isEmpty() || telefono.isEmpty() || email.isEmpty()) {
            System.out.println("Error: Todos los campos deben estar llenos.");
        } else {
            System.out.println("\nFicha del Cliente:");
            System.out.println("Cédula: " + cedula);
            System.out.println("Nombres: " + nombres);
            System.out.println("Teléfono: " + telefono);
            System.out.println("Email: " + email);
        }
        scanner.close();
    }
}