import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class LectorDatos {

    public static ArrayList<String> leerLineas(String nombreArchivo) {
        ArrayList<String> lineas = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(nombreArchivo)
            );

            String linea;

            while ((linea = reader.readLine()) != null) {
                lineas.add(linea);
            }

            reader.close();

        } catch (IOException e) {
        }

        return lineas;
    }
}