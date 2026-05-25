import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ArchivoDatos {

    public static void guardarTexto(String nombreArchivo, String contenido) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo));
            writer.print(contenido);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}