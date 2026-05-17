package flujosDeBytes;

import utilidades.Utilidades;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Ejercicio 1: Editor de Notas
 * Implementa funcionalidad para crear, leer y escribir archivos de texto
 */

public class EditorDeNotas
{
    Scanner scn = new Scanner(System.in);
    private int opcion = 1;
    
    public void ejecutar()
    {
        System.out.println("Editor de Notas");
        
        while (opcion != 0)
        {
            System.out.println("[1] Crear nuevo archivo");
            System.out.println("[2] Leer archivo existente");
            System.out.println("[3] Escribir/Agregar a archivo");
            System.out.println("[0] Volver al menú principal");
            System.out.print("\nOpción: ");
            
            opcion = Integer.parseInt(scn.nextLine());
            
            switch (opcion)
            {
                case 1:
                    crearNuevoArchivo();
                    break;
                case 2:
                    leerArchivo();
                    break;
                case 3:
                    escribirArchivo();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opción inválida, escoger una opcion valida.");
            }
        }
    }
    
    public void crearNuevoArchivo()
    {
        System.out.print("\nNombre del archivo (ejemplo: nota.txt): ");
        String nombreArchivo = scn.nextLine();
        
        System.out.println("\nEscribe el contenido (escribe 'FIN' en una línea para terminar):");
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, StandardCharsets.UTF_8)))
        {

            String linea;
            int lineas = 0;
            
            while (!(linea = scn.nextLine()).equals("FIN"))
            {
                writer.write(linea);
                writer.newLine();
                lineas++;
            }
            
            System.out.println("\nArchivo creado exitosamente: " + nombreArchivo);
            System.out.println("Líneas escritas: " + lineas);
            
        }
        catch (IOException e)
        {
            System.err.println("Error al crear archivo: " + e.getMessage());
        }
    }
    
    public void leerArchivo()
    {
        System.out.print("\nNombre del archivo a leer: ");
        String nombreArchivo = scn.nextLine();
        
        File file = new File(nombreArchivo);
        if (!file.exists())
        {
            System.out.println("El archivo no existe: " + nombreArchivo);
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo, StandardCharsets.UTF_8)))
        {
            System.out.println("\nContenido de: " + nombreArchivo);
            System.out.println();
            
            String linea;
            int numeroLinea = 1;
            
            while ((linea = reader.readLine()) != null)
            {
                System.out.printf("%3d │ %s%n", numeroLinea++, linea);
            }

            System.out.println("\nTotal de líneas: " + (numeroLinea - 1));
            
        }
        catch (IOException e)
        {
            System.err.println("Error al leer archivo: " + e.getMessage());
        }
    }
    
    public void escribirArchivo()
    {
        System.out.print("\nNombre del archivo: ");
        String nombreArchivo = scn.nextLine();
        
        System.out.print("¿Agregar al final del archivo? (s/n): ");
        boolean append = scn.nextLine().toLowerCase().startsWith("s");
        
        System.out.println("\nEscribe el contenido (escribe 'FIN' para terminar):");
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, StandardCharsets.UTF_8, append)))
        {
            String linea;
            int lineas = 0;
            
            while (!(linea = scn.nextLine()).equals("FIN"))
            {
                writer.write(linea);
                writer.newLine();
                lineas++;
            }
            
            System.out.println("\nContenido guardado exitosamente");
            System.out.println("Líneas escritas: " + lineas);
            
        }
        catch (IOException e)
        {
            System.err.println("Error al escribir archivo: " + e.getMessage());
        }
    }
}
