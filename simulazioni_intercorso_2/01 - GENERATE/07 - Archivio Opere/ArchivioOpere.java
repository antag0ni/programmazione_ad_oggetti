import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;

public class ArchivioOpere implements Serializable {

    private final Map<String, Opera> opere;

    public ArchivioOpere() {
        this.opere = new TreeMap<>();
    }

    public boolean aggiungiOpera(Opera opera) {
        // Completare
    }

    public boolean rimuoviOpera(String codiceInventario) {
        // Completare
    }

    public Opera cercaOpera(String codiceInventario) {
        // Completare
    }

    public void salvaArchivio(String nomeFile) throws IOException {
        // Completare
    }

    public static ArchivioOpere caricaArchivio(String nomeFile)
            throws IOException, ClassNotFoundException {
        // Completare
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Archivio opere:\n");
        for (Opera opera : opere.values()) {
            sb.append(opera).append("\n\n");
        }
        return sb.toString();
    }
}
