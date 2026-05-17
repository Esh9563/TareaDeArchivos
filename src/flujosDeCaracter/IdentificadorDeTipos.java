package flujosDeCaracter;

import utilidades.Utilidades;

import java.io.*;
import java.util.*;

/**
 * Ejercicio 6: Identificador de Tipos de Archivo
 * Identifica tipos de archivo mediante firma hexadecimal
 */
public class IdentificadorDeTipos
{
    private Map<String, FirmaDeArchivos> firmas;
    Scanner scn = new Scanner(System.in);
    
    public IdentificadorDeTipos()
    {
        inicializarFirmas();
    }
    
    private void inicializarFirmas()
    {
        firmas = new HashMap<>();
        
        firmas.put("PDF", new FirmaDeArchivos("PDF Document",
            new byte[]{0x25, 0x50, 0x44, 0x46, 0x2D}, 0, ".pdf"));
        
        firmas.put("JPEG_1", new FirmaDeArchivos("JPEG Image",
            new byte[]{(byte)0xFF, (byte)0xD8, (byte)0xFF, (byte)0xE0}, 0, ".jpg"));
        
        firmas.put("JPEG_2", new FirmaDeArchivos("JPEG Image (EXIF)",
            new byte[]{(byte)0xFF, (byte)0xD8, (byte)0xFF, (byte)0xE1}, 0, ".jpg"));
        
        firmas.put("PNG", new FirmaDeArchivos("PNG Image",
            new byte[]{(byte)0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A}, 0, ".png"));
        
        firmas.put("GIF_87a", new FirmaDeArchivos("GIF Image (87a)",
            new byte[]{0x47, 0x49, 0x46, 0x38, 0x37, 0x61}, 0, ".gif"));
        
        firmas.put("GIF_89a", new FirmaDeArchivos("GIF Image (89a)",
            new byte[]{0x47, 0x49, 0x46, 0x38, 0x39, 0x61}, 0, ".gif"));
        
        firmas.put("BMP", new FirmaDeArchivos("BMP Image",
            new byte[]{0x42, 0x4D}, 0, ".bmp"));
        
        firmas.put("ZIP", new FirmaDeArchivos("ZIP Archive",
            new byte[]{0x50, 0x4B, 0x03, 0x04}, 0, ".zip"));
        
        firmas.put("MP4", new FirmaDeArchivos("MP4 Video",
            new byte[]{0x66, 0x74, 0x79, 0x70}, 4, ".mp4"));
        
        firmas.put("CLASS", new FirmaDeArchivos("Java Class",
            new byte[]{(byte)0xCA, (byte)0xFE, (byte)0xBA, (byte)0xBE}, 0, ".class"));
        
        firmas.put("EXE", new FirmaDeArchivos("Windows Executable",
            new byte[]{0x4D, 0x5A}, 0, ".exe"));
        
        firmas.put("WAV", new FirmaDeArchivos("WAV Audio",
            new byte[]{0x52, 0x49, 0x46, 0x46}, 0, ".wav"));
    }
    
    public void ejecutar()
    {
        System.out.println("Indentificador de Tipos");
        
        System.out.print("\nNombre del archivo a analizar: ");
        String nombreArchivo = scn.nextLine();
        
        File file = new File(nombreArchivo);
        
        if (!file.exists())
        {
            System.out.println("El archivo no existe: " + nombreArchivo);
            return;
        }
        
        analizarArchivo(file);
    }
    
    public void analizarArchivo(File file)
    {
        try (FileInputStream fis = new FileInputStream(file))
        {
            byte[] buffer = new byte[64];
            int bytesLeidos = fis.read(buffer);
            
            if (bytesLeidos <= 0)
            {
                System.out.println("El archivo está vacío");
                return;
            }
            mostrarInformacionArchivo(file);
            mostrarVistaHex(buffer, bytesLeidos);
            
            FirmaDeArchivos tipoDetectado = identificarTipo(buffer, bytesLeidos);
            mostrarResultadoAnalisis(file, tipoDetectado);
            
        }
        catch (IOException e)
        {
            System.err.println("Error al leer archivo: " + e.getMessage());
        }
    }
    
    public void mostrarInformacionArchivo(File file)
    {
        System.out.println("Informacion del Archivo");
        System.out.printf("Nombre: %-35s %n", Utilidades.truncar(file.getName(), 35));
        System.out.printf("Tamaño: %-35s %n", Utilidades.formatBytes(file.length()));
    }
    
    public void mostrarVistaHex(byte[] buffer, int longitud)
    {
        System.out.println("\nVista Hexadecimal (primeros " + longitud + " bytes):");
        System.out.println("┌──────────────────────────────────────────────────┐");
        
        for (int i = 0; i < longitud; i += 16)
        {
            System.out.printf("│ %04X │ ", i);
            
            for (int j = 0; j < 16; j++)
            {
                if (i + j < longitud)
                {
                    System.out.printf("%02X ", buffer[i + j] & 0xFF);
                }
                else
                {
                    System.out.print("   ");
                }

                if (j == 7)
                {
                    System.out.print(" ");
                }
            }
            
            System.out.print("│ ");
            
            for (int j = 0; j < 16 && (i + j) < longitud; j++)
            {
                byte b = buffer[i + j];

                if (b >= 32 && b <= 126)
                {
                    System.out.print((char) b);
                }
                else
                {
                    System.out.print(".");
                }
            }
            
            System.out.println(" │");
        }
        
        System.out.println("└──────────────────────────────────────────────────┘");
    }
    
    public FirmaDeArchivos identificarTipo(byte[] datos, int longitud)
    {
        for (FirmaDeArchivos firma : firmas.values())
        {
            if (coincideFirma(datos, longitud, firma))
            {
                return firma;
            }
        }
        return null;
    }
    
    public boolean coincideFirma(byte[] datos, int longitud, FirmaDeArchivos firma)
    {
        if (firma.offset + firma.firma.length > longitud)
        {
            return false;
        }
        
        for (int i = 0; i < firma.firma.length; i++)
        {
            if (datos[firma.offset + i] != firma.firma[i])
            {
                return false;
            }
        }

        return true;
    }
    
    public void mostrarResultadoAnalisis(File file, FirmaDeArchivos tipoDetectado)
    {
        System.out.println("\n┌────────────────────────────────────────────┐");
        System.out.println("│         RESULTADO DEL ANÁLISIS             │");
        System.out.println("├────────────────────────────────────────────┤");
        
        if (tipoDetectado != null)
        {
            System.out.println("│ Tipo detectado exitosamente             │");
            System.out.println("├────────────────────────────────────────────┤");
            System.out.printf("│ Tipo:       %-31s │%n", Utilidades.truncar(tipoDetectado.nombre, 31));
            System.out.printf("│ Extensión:  %-31s │%n", tipoDetectado.extension);
            System.out.println("├────────────────────────────────────────────┤");
            System.out.println("│ Firma hexadecimal encontrada:              │");
            System.out.print("│ ");

            for (byte b : tipoDetectado.firma)
            {
                System.out.printf("%02X ", b & 0xFF);
            }

            System.out.println(" ".repeat(Math.max(0, 40 - (tipoDetectado.firma.length * 3))) + "│");
            verificarExtension(file, tipoDetectado);
        }
        else
        {
            System.out.println("│ Tipo desconocido                        │");
            System.out.println("│ No se encontró una firma conocida          │");
        }
        
        System.out.println("└────────────────────────────────────────────┘");
    }
    
    public void verificarExtension(File file, FirmaDeArchivos tipoDetectado)
    {
        String extensionActual = Utilidades.obtenerExtension(file.getName());

        if (extensionActual != null && !extensionActual.isEmpty())
        {
            System.out.println("├────────────────────────────────────────────┤");

            if (!extensionActual.equalsIgnoreCase(tipoDetectado.extension))
            {
                System.out.println("│ ADVERTENCIA: Extensión no coincide     │");
                System.out.printf("│   Esperada: %-28s │%n", tipoDetectado.extension);
                System.out.printf("│   Actual:   %-28s │%n", extensionActual);
            }
            else
            {
                System.out.println("│ La extensión coincide                   │");
            }
        }
    }
}
