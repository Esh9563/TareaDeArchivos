package utilidades;

/**
 * Clase de utilidades compartidas para todos los ejercicios
 * Se declaran aqui los metodos para no tener que estarlos creando
 * en cada clase, ademas se declaran static para poder llamarlos sin
 * crear objetos
 */

public class Utilidades
{
    public static final int BUFFER_SIZE = 8192; // 8KB
    
    /**
     * Formatea bytes a KB, MB o GB
     */
    public static String formatBytes(long bytes)
    {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.2f KB", bytes / 1024.0);
        if (bytes < 1024 * 1024 * 1024) return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        return String.format("%.2f GB", bytes / (1024.0 * 1024.0 * 1024.0));
    }
    
    /**
     * Muestra una barra de progreso en consola
     */
    public static void mostrarBarraProgreso(int porcentaje, long actual, long total)
    {
        int anchoBarra = 50;
        int bloques = (porcentaje * anchoBarra) / 100;
        
        System.out.print("\r[");

        for (int i = 0; i < anchoBarra; i++)
        {
            if (i < bloques)
            {
                System.out.print("█");
            }
            else
            {
                System.out.print("░");
            }
        }
        System.out.printf("] %3d%% | %s / %s", porcentaje, formatBytes(actual), formatBytes(total));
    }
    
    /**
     * Trunca un texto si es muy largo
     */
    public static String truncar(String texto, int maxLongitud)
    {
        if (texto.length() <= maxLongitud)
        {
            return texto;
        }
        return texto.substring(0, maxLongitud - 3) + "...";
    }
    
    /**
     * Obtiene la extensión de un archivo
     */
    public static String obtenerExtension(String nombreArchivo)
    {
        int puntoIndex = nombreArchivo.lastIndexOf('.');

        if (puntoIndex > 0 && puntoIndex < nombreArchivo.length() - 1)
        {
            return nombreArchivo.substring(puntoIndex);
        }
        return null;
    }
}
