package vista;

public class Menu
{
    public void mostrarMenu()
    {
        System.out.println("Flujos de Caracter");
        System.out.println("[1] Editor de Notas");
        System.out.println("[2] Estadísticas de Texto");
        System.out.println("[3] Visualizador CSV");

        System.out.println("Flujos de Bytes");
        System.out.println("[4] Clonador de Archivos");
        System.out.println("[5] Encriptador XOR");
        System.out.println("[6] Identificador de Tipos");

        System.out.println("[7] Información sobre los ejercicios");
        System.out.println("[0] Salir");
        System.out.print("\nSelecciona una opción: ");
    }

    public void mostrarInformacion()
    {
        System.out.println("Informacion de los Ejercicios");

        System.out.println("\nFlujos de Caracter:");

        System.out.println("\nEditor de Notas");
        System.out.println("Crear archivos de texto desde consola");
        System.out.println("Leer archivos con números de línea");
        System.out.println("Escribir/agregar contenido a archivos");
        System.out.println("Usa: FileReader, FileWriter, BufferedWriter");

        System.out.println("\nEstadísticas de Texto");
        System.out.println("Análisis completo de archivos de texto");
        System.out.println("Conteo de líneas, palabras y caracteres");
        System.out.println("Frecuencia de palabras y top 10");
        System.out.println("Usa: BufferedReader, HashMap, String.split()");

        System.out.println("\nVisualizador CSV");
        System.out.println("Parseo de archivos CSV");
        System.out.println("Display en tabla ASCII formateada");
        System.out.println("Ajuste automático de columnas");
        System.out.println("Usa: BufferedReader, String.split(), formateo");

        System.out.println("\n\nFlujos de Bytes");

        System.out.println("\nClonador de Archivos");
        System.out.println("Copia de archivos binarios");
        System.out.println("Barra de progreso en tiempo real");
        System.out.println("Cálculo de velocidad de transferencia");
        System.out.println("Usa: FileInputStream, FileOutputStream, buffer");

        System.out.println("\nEncriptador XOR");
        System.out.println("Cifrado simétrico byte a byte");
        System.out.println("Generador de claves aleatorias");
        System.out.println("Misma operación encripta y desencripta");
        System.out.println("Realiza: Operación XOR, procesamiento de bytes");

        System.out.println("\nIdentificador de Tipos");
        System.out.println("Detección de tipo por firma hexadecimal");
        System.out.println("Vista hex de los primeros 64 bytes");
        System.out.println("Verificación de extensión vs tipo real \n");
    }
}
