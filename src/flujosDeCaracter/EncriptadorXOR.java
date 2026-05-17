package flujosDeCaracter;

import utilidades.Utilidades;

import java.io.*;
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 5: Encriptador XOR
 * Encripta y desencripta archivos usando operación XOR
 */
public class EncriptadorXOR
{
    Scanner scn = new Scanner(System.in);

    public void ejecutar()
    {
        System.out.println("Encriptador XOR");
        System.out.println("\n[1] Encriptar archivo");
        System.out.println("[2] Desencriptar archivo");
        System.out.print("\nOpción: ");
        
        int opcion = Integer.parseInt(scn.nextLine());
        
        if (opcion != 1 && opcion != 2)
        {
            System.out.println("Opción inválida");
            return;
        }
        
        boolean esEncriptacion = (opcion == 1);
        String operacion = esEncriptacion ? "encriptar" : "desencriptar";
        
        System.out.print("\nNombre del archivo a " + operacion + ": ");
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
        
        int clave = solicitarClave();

        if (clave == -1)
        {
            return;
        }
        
        String sufijo = esEncriptacion ? "_encrypted" : "_decrypted";
        String archivoDestino = fileOrigen.getName() + sufijo;
        
        procesarArchivo(fileOrigen, archivoDestino, clave, tamanoBytes, operacion, esEncriptacion);
    }
    
    public int solicitarClave()
    {
        System.out.println("\nClave de encriptación (0-255) o [R] para aleatoria:");
        System.out.print("Clave: ");
        
        String claveInput = scn.nextLine();
        
        if (claveInput.equalsIgnoreCase("R"))
        {
            int clave = new Random().nextInt(256);
            System.out.println("Clave aleatoria generada: " + clave);
            return clave;
        }
        
        try
        {
            int clave = Integer.parseInt(claveInput);

            if (clave < 0 || clave > 255)
            {
                System.out.println("La clave debe estar entre 0 y 255");
                return -1;
            }
            return clave;
        }
        catch (NumberFormatException e)
        {
            System.out.println("Clave inválida");
            return -1;
        }
    }
    
    public void procesarArchivo(File fileOrigen, String archivoDestino, int clave,
                                 long tamanoBytes, String operacion, boolean esEncriptacion)
    {
        System.out.println("\nIniciando " + operacion + "\n");
        
        long tiempoInicio = System.currentTimeMillis();
        
        try (FileInputStream fis = new FileInputStream(fileOrigen); FileOutputStream fos = new FileOutputStream(archivoDestino))
        {
            byte[] buffer = new byte[Utilidades.BUFFER_SIZE];
            long bytesProcesados = 0;
            int bytesLeidos;
            int porcentajeAnterior = -1;
            
            while ((bytesLeidos = fis.read(buffer)) != -1)
            {
                for (int i = 0; i < bytesLeidos; i++)
                {
                    buffer[i] = (byte) (buffer[i] ^ clave);
                }
                
                fos.write(buffer, 0, bytesLeidos);
                bytesProcesados += bytesLeidos;
                
                int porcentaje = (int) ((bytesProcesados * 100) / tamanoBytes);
                
                if (porcentaje != porcentajeAnterior)
                {
                    Utilidades.mostrarBarraProgreso(porcentaje, bytesProcesados, tamanoBytes);
                    porcentajeAnterior = porcentaje;
                }
            }
            
            long tiempoTotal = System.currentTimeMillis() - tiempoInicio;
            
            mostrarResumen(fileOrigen.getName(), archivoDestino, clave, bytesProcesados, tiempoTotal, operacion, esEncriptacion);
            
        }
        catch (IOException e)
        {
            System.err.println("\nError al procesar archivo: " + e.getMessage());
        }
    }
    
    public void mostrarResumen(String origen, String destino, int clave, long bytes, long tiempo, String operacion, boolean esEncriptacion)
    {
        System.out.println("\n" + operacion.toUpperCase() + " completada exitosamente");
        System.out.println("\nResumen:");
        System.out.println("Archivo origen: " + origen);
        System.out.println("Archivo destino: " + destino);
        System.out.println("Clave XOR: " + clave);
        System.out.println("Bytes procesados: " + Utilidades.formatBytes(bytes));
        System.out.println("Tiempo: " + tiempo + " ms");
        
        if (esEncriptacion)
        {
            System.out.println("\nRecordatorio: Guarda la clave " + clave);
        }
    }
}
