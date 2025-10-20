package Parte2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio5_TryWithResources {
    public static void main(String[] args) {
        String nombreArchivo = "datos.txt";
        
        try (BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo))) {
            
            String linea;
            System.out.println("Leyendo archivo con try-with-resources:");
            System.out.println("----------------------------------------");
            
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            
            System.out.println("----------------------------------------");
            System.out.println("Archivo leido correctamente");
            
        } catch (IOException e) {
            System.out.println("Error: No se pudo leer el archivo '" + nombreArchivo + "'");
            System.out.println("Detalle: " + e.getMessage());
        }
        
        System.out.println("El recurso se cerro automaticamente");
    }
}