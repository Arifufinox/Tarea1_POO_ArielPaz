package Tarea1;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del producto: ");
        String nombreProducto = scanner.nextLine();

        System.out.print("Ingrese la cantidad en stock: ");
        int cantidad = scanner.nextInt();

        System.out.print("Ingrese el precio unitario: ");
        double precioUnitario = scanner.nextDouble();

        double valorTotal = cantidad * precioUnitario;
        System.out.println("\nProducto: " + nombreProducto);
        System.out.println("Cantidad en stock: " + cantidad);
        System.out.println("Precio unitario: $" + precioUnitario);
        System.out.println("Valor total del stock: $" + valorTotal);
        scanner.close();
    }
}


