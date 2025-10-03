package Tarea1;

import java.util.Scanner;

public class Ejercico3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        System.out.print("Ingrese su altura (en metros ): ");
        double altura = scanner.nextDouble();

        if (edad <= 0 || altura <= 0) {
            System.out.println("Error: Edad y altura deben ser positivas.");
        } else if (edad >= 18 && altura >= 1.60) {
            System.out.println("Cumple");
        } else {
            System.out.println("No cumple");
        }

        scanner.close();
    }
}




