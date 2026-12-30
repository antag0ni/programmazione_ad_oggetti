import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Utility {

    public static void leggiCSV(String nomeFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String riga;
            while ((riga = reader.readLine()) != null) {
                System.out.println(riga);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
