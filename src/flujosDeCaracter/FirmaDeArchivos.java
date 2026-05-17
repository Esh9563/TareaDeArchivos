package flujosDeCaracter;

public class FirmaDeArchivos
{
    String nombre;
    byte[] firma;
    int offset;
    String extension;

    public FirmaDeArchivos(String nombre, byte[] firma, int offset, String extension)
    {
        this.nombre = nombre;
        this.firma = firma;
        this.offset = offset;
        this.extension = extension;
    }
}
