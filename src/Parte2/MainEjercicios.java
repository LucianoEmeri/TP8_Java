package Parte2;

import java.util.Scanner;

public class MainEjercicios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===============================================================");
        System.out.println("        EJERCICIOS DE EXCEPCIONES EN JAVA");
        System.out.println("===============================================================\n");
        
        System.out.println("Seleccione un ejercicio:");
        System.out.println("1. Division segura");
        System.out.println("2. Conversion de cadena a numero");
        System.out.println("3. Lectura de archivo");
        System.out.println("4. Validacion de edad (excepcion personalizada)");
        System.out.println("5. Try-with-resources");
        System.out.print("\nOpcion: ");
        
        try {
            int opcion = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    ejecutarEjercicio1(scanner);
                    break;
                case 2:
                    ejecutarEjercicio2(scanner);
                    break;
                case 3:
                    ejecutarEjercicio3();
                    break;
                case 4:
                    ejecutarEjercicio4(scanner);
                    break;
                case 5:
                    ejecutarEjercicio5();
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } catch (Exception e) {
            System.out.println("Error en la entrada");
        } finally {
            scanner.close();
        }
    }
    
    private static void ejecutarEjercicio1(Scanner scanner) {
        System.out.println("\n>>> EJERCICIO 1: DIVISION SEGURA <<<\n");
        try {
            System.out.print("Dividendo: ");
            int dividendo = scanner.nextInt();
            System.out.print("Divisor: ");
            int divisor = scanner.nextInt();
            
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero");
        }
    }
    
    private static void ejecutarEjercicio2(Scanner scanner) {
        System.out.println("\n>>> EJERCICIO 2: CONVERSION A NUMERO <<<\n");
        try {
            System.out.print("Ingrese numero: ");
            String texto = scanner.nextLine();
            int numero = Integer.parseInt(texto);
            System.out.println("Numero: " + numero);
            System.out.println("El doble es: " + (numero * 2));
        } catch (NumberFormatException e) {
            System.out.println("Error: Texto invalido para numero");
        }
    }
    
    private static void ejecutarEjercicio3() {
        System.out.println("\n>>> EJERCICIO 3: LECTURA DE ARCHIVO <<<\n");
        Ejercicio3_LecturaArchivo.main(null);
    }
    
    private static void ejecutarEjercicio4(Scanner scanner) {
        System.out.println("\n>>> EJERCICIO 4: VALIDACION DE EDAD <<<\n");
        try {
            System.out.print("Edad: ");
            int edad = scanner.nextInt();
            
            if (edad < 0 || edad > 120) {
                throw new EdadInvalidaException("Edad fuera de rango (0-120)");
            }
            System.out.println("Edad valida: " + edad);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void ejecutarEjercicio5() {
        System.out.println("\n>>> EJERCICIO 5: TRY-WITH-RESOURCES <<<\n");
        Ejercicio5_TryWithResources.main(null);
    }
}