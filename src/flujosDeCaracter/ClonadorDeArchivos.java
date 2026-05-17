package flujosDeCaracter;

import utilidades.Utilidades;

import java.io.*;
import java.util.Scanner;

/**
 * Ejercicio 4: Clonador de Archivos
 * Copia archivos binarios usando byte streams con barra de progreso
 */

public class ClonadorDeArchivos
{
    Scanner scn = new Scanner(System.in);

    public void ejecutar()
    {
        System.out.println("Clonador de Archivos");
        
        System.out.print("\nNombre del archivo a clonar: ");
        String archivoOrigen = scn.nextLine();
        
        File fileOrigen = new File(archivoOrigen);
        
        if (!fileOrigen.exists())
        {
            System.out.println("El archivo no existe: " + archivoOrigen);
            return;
        }
        
        long tamanoBytes = fileOrigen.length();
        System.out.println("\nInformación del archivo:");
        System.out.println("Nombre: " + fileOrigen.getName());
        System.out.println("Tamaño: " + Utilidades.formatBytes(tamanoBytes));
        
        System.out.print("\nNombre del archivo de destino (Enter para 'copia_'): ");
        String archivoDestino = scn.nextLine();
        
        if (archivoDestino.trim().isEmpty())
        {
            archivoDestino = "copia_" + fileOrigen.getName();
        }
        
        clonarArchivo(fileOrigen, archivoDestino, tamanoBytes);
    }
    
    public void clonarArchivo(File fileOrigen, String archivoDestino, long tamanoBytes)
    {
        System.out.println("\nIniciando clonación\n");
        
        long tiempoInicio = System.currentTimeMillis();
        
        try (FileInputStream fileOr = new FileInputStream(fileOrigen); FileOutputStream fileCop = new FileOutputStream(archivoDestino))
        {
            byte[] buffer = new byte[Utilidades.BUFFER_SIZE];
            long bytesCopiados = 0;
            int bytesLeidos;
            int porcentajeAnterior = -1;
            
            while ((bytesLeidos = fileOr.read(buffer)) != -1)
            {
                fileCop.write(buffer, 0, bytesLeidos);
                bytesCopiados += bytesLeidos;
                
                int porcentaje = (int) ((bytesCopiados * 100) / tamanoBytes);
                
                if (porcentaje != porcentajeAnterior)
                {
                    Utilidades.mostrarBarraProgreso(porcentaje, bytesCopiados, tamanoBytes);
                    porcentajeAnterior = porcentaje;
                }
            }
            
            long tiempoTotal = System.currentTimeMillis() - tiempoInicio;
            
            mostrarResumen(fileOrigen.getName(), archivoDestino, bytesCopiados, tiempoTotal);
            
        }
        catch (IOException e)
        {
            System.err.println("\nError al clonar archivo: " + e.getMessage());
        }
    }
    
    public void mostrarResumen(String origen, String destino, long bytes, long tiempo)
    {
        System.out.println("\n");
        System.out.println("Clonación completada exitosamente");
        System.out.println("\nResumen:");
        System.out.println("Archivo origen: " + origen);
        System.out.println("Archivo destino: " + destino);
        System.out.println("Bytes copiados: " + Utilidades.formatBytes(bytes));
        System.out.println("Tiempo: " + tiempo + " ms");
        
        if (tiempo > 0)
        {
            double velocidad = (bytes / 1024.0 / 1024.0) / (tiempo / 1000.0);
            System.out.printf("Velocidad:       %.2f MB/s%n", velocidad);
        }
    }
}
