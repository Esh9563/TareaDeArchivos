import flujosDeBytes.EditorDeNotas;
import flujosDeBytes.EstadisticasDeTexto;
import flujosDeBytes.VisualizadorCSV;
import flujosDeCaracter.ClonadorDeArchivos;
import flujosDeCaracter.EncriptadorXOR;
import flujosDeCaracter.IdentificadorDeTipos;
import vista.Menu;

import java.util.Scanner;


public class Main
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        Menu menu = new Menu();
        EditorDeNotas editorDeNotas = new EditorDeNotas();
        EstadisticasDeTexto estadisticasDeTexto = new EstadisticasDeTexto();
        VisualizadorCSV visualizadorCSV = new VisualizadorCSV();
        ClonadorDeArchivos clonadorDeArchivos = new ClonadorDeArchivos();
        EncriptadorXOR encriptadorXOR = new EncriptadorXOR();
        IdentificadorDeTipos identificadorDeTipos = new IdentificadorDeTipos();

        while (true)
        {
            menu.mostrarMenu();

            int opcion = Integer.parseInt(scn.nextLine());

            switch (opcion)
            {
                case 1:
                    editorDeNotas.ejecutar();
                    break;
                case 2:
                    estadisticasDeTexto.ejecutar();
                    break;
                case 3:
                    visualizadorCSV.ejecutar();
                    break;
                case 4:
                    clonadorDeArchivos.ejecutar();
                    break;
                case 5:
                    encriptadorXOR.ejecutar();
                    break;
                case 6:
                    identificadorDeTipos.ejecutar();
                    break;
                case 7:
                    menu.mostrarInformacion();
                    break;
                case 0:
                    System.out.println("Fin del programa");
                    return;
                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }
        }
    }
}
