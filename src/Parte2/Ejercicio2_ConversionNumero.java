package Parte2;

import java.util.Scanner;

public class Ejercicio2_ConversionNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Ingrese un numero: ");
            String texto = scanner.nextLine();
            
            int numero = Integer.parseInt(texto);
            System.out.println("Numero convertido: " + numero);
            System.out.println("El doble es: " + (numero * 2));
            
        } catch (NumberFormatException e) {
            System.out.println("Error: El texto ingresado no es un numero valido");
        } finally {
            scanner.close();
        }
    }
}