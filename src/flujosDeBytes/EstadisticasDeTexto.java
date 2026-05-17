package flujosDeBytes;

import utilidades.Utilidades;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Ejercicio 2: Estadísticas de Texto
 * Analiza archivos de texto y muestra estadísticas detalladas
 */
public class EstadisticasDeTexto
{
    Scanner scn = new Scanner(System.in);

    public void ejecutar()
    {
        System.out.println("Estadisticas de Texto");
        
        System.out.print("\nNombre del archivo a analizar: ");
        String nombreArchivo = scn.nextLine();
        
        File file = new File(nombreArchivo);
        if (!file.exists())
        {
            System.out.println("El archivo no existe: " + nombreArchivo);
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo, StandardCharsets.UTF_8)))
        {
            int lineas = 0;
            int palabras = 0;
            int caracteres = 0;
            int caracteresNoEspacios = 0;
            Map<String, Integer> frecuenciaPalabras = new HashMap<>();
            
            String linea;
            while ((linea = reader.readLine()) != null)
            {
                lineas++;
                caracteres += linea.length();
                caracteresNoEspacios += linea.replaceAll("\\s", "").length();
                
                String[] palabrasLinea = linea.split("\\s+");
                for (String palabra : palabrasLinea)
                {
                    if (!palabra.isEmpty())
                    {
                        palabras++;
                        String palabraLimpia = palabra.toLowerCase().replaceAll("[^a-záéíóúñ]", "");

                        if (!palabraLimpia.isEmpty())
                        {
                            frecuenciaPalabras.put(palabraLimpia, frecuenciaPalabras.getOrDefault(palabraLimpia, 0) + 1);
                        }
                    }
                }
            }
            
            mostrarResultados(nombreArchivo, file, lineas, palabras, caracteres, caracteresNoEspacios, frecuenciaPalabras);
        }
        catch (IOException e)
        {
            System.err.println("Error al analizar archivo: " + e.getMessage());
        }
    }
    
    public void mostrarResultados(String nombreArchivo, File file, int lineas,
                                   int palabras, int caracteres, int caracteresNoEspacios,
                                   Map<String, Integer> frecuenciaPalabras)
    {
        System.out.println("\n┌────────────────────────────────────────────┐");
        System.out.println("│         Resultado                          │");
        System.out.println("├────────────────────────────────────────────┤");
        System.out.printf("│ Archivo: %-34s │%n", nombreArchivo);
        System.out.println("├────────────────────────────────────────────┤");
        System.out.printf("│ Líneas:                    %,15d │%n", lineas);
        System.out.printf("│ Palabras:                  %,15d │%n", palabras);
        System.out.printf("│ Caracteres (con espacios): %,15d │%n", caracteres);
        System.out.printf("│ Caracteres (sin espacios): %,15d │%n", caracteresNoEspacios);
        System.out.printf("│ Palabras únicas:           %,15d │%n", frecuenciaPalabras.size());
        System.out.println("├────────────────────────────────────────────┤");
    }
}
