package flujosDeBytes;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Ejercicio 3: Visualizador CSV
 * Lee y muestra archivos CSV en formato de tabla
 */
public class VisualizadorCSV
{
    Scanner scn = new Scanner(System.in);

    public void ejecutar()
    {
        System.out.println("Visualizador CSV");
        
        System.out.print("\nNombre del archivo CSV: ");
        String nombreArchivo = scn.nextLine();
        
        File file = new File(nombreArchivo);

        if (!file.exists())
        {
            System.out.println("El archivo no existe: " + nombreArchivo);
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo, StandardCharsets.UTF_8)))
        {
            String lineaEncabezados = reader.readLine();

            if (lineaEncabezados == null)
            {
                System.out.println("El archivo está vacío");
                return;
            }
            
            String[] encabezados = lineaEncabezados.split(",");
            List<String[]> datos = new ArrayList<>();
            
            String linea;

            while ((linea = reader.readLine()) != null)
            {
                String[] valores = linea.split(",");
                datos.add(valores);
            }

            mostrarTabla(encabezados, datos);
        }
        catch (IOException e)
        {
            System.err.println("Error al leer CSV: " + e.getMessage());
        }
    }
    
    public void mostrarTabla(String[] encabezados, List<String[]> datos)
    {
        int[] anchos = new int[encabezados.length];

        for (int i = 0; i < encabezados.length; i++)
        {
            anchos[i] = encabezados[i].trim().length();
        }
        
        for (String[] fila : datos)
        {
            for (int i = 0; i < Math.min(fila.length, anchos.length); i++)
            {
                anchos[i] = Math.max(anchos[i], fila[i].trim().length());
            }
        }

        System.out.println();
        imprimirLineaSeparadora(anchos, true, true);
        imprimirFila(encabezados, anchos);
        imprimirLineaSeparadora(anchos, false, false);
        
        for (String[] fila : datos)
        {
            imprimirFila(fila, anchos);
        }
        
        imprimirLineaSeparadora(anchos, true, false);
        System.out.println("\nTotal de registros: " + datos.size());
        System.out.println("Total de columnas: " + encabezados.length);
    }
    
    public void imprimirLineaSeparadora(int[] anchos, boolean esExtremo, boolean esInicio)
    {
        if (esExtremo && esInicio)
        {
            System.out.print("┌");
            for (int i = 0; i < anchos.length; i++)
            {
                System.out.print("─".repeat(anchos[i] + 2));

                if (i < anchos.length - 1)
                {
                    System.out.print("┬");
                }
            }
            System.out.println("┐");
        }
        else if (esExtremo && !esInicio)
        {
            System.out.print("└");

            for (int i = 0; i < anchos.length; i++)
            {
                System.out.print("─".repeat(anchos[i] + 2));

                if (i < anchos.length - 1)
                {
                    System.out.print("┴");
                }
            }
            System.out.println("┘");
        }
        else
        {
            System.out.print("├");

            for (int i = 0; i < anchos.length; i++)
            {
                System.out.print("─".repeat(anchos[i] + 2));
                if (i < anchos.length - 1)
                {
                    System.out.print("┼");
                }
            }
            System.out.println("┤");
        }
    }
    
    public void imprimirFila(String[] valores, int[] anchos)
    {
        System.out.print("│");

        for (int i = 0; i < anchos.length; i++)
        {
            String valor = i < valores.length ? valores[i].trim() : "";
            System.out.printf(" %-" + anchos[i] + "s │", valor);
        }
        System.out.println();
    }
}
