package Parte2;

import java.util.Scanner;

public class Ejercicio4_ValidacionEdad {
    
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad invalida: " + edad + " (debe estar entre 0 y 120)");
        }
        System.out.println("Edad valida: " + edad);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Ingrese su edad: ");
            int edad = scanner.nextInt();
            
            validarEdad(edad);
            System.out.println("Registro exitoso");
            
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Entrada invalida");
        } finally {
            scanner.close();
        }
    }
}