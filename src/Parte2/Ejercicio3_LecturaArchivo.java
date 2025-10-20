package Parte2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio3_LecturaArchivo {
    public static void main(String[] args) {
        String nombreArchivo = "archivo.txt";
        
        try {
            FileReader archivo = new FileReader(nombreArchivo);
            BufferedReader lector = new BufferedReader(archivo);
            
            String linea;
            System.out.println("Contenido del archivo:");
            System.out.println("------------------------");
            
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            
            lector.close();
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: El archivo '" + nombreArchivo + "' no existe");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo");
        }
    }
}