
import java.io.*;
import java.util.Map;
import java.util.TreeMap;

public class ArchivioOpere implements Serializable {

    private final Map<String, Opera> opere;

    public ArchivioOpere() {
        this.opere = new TreeMap<>();
    }

    public boolean aggiungiOpera(Opera opera) {
        // Completare
        if (opere.containsKey(opera.getCodiceInventario())) {
            return false;
        } else {
            opere.put(opera.getCodiceInventario(), opera);
            return true;
        }
    }

    public boolean rimuoviOpera(String codiceInventario) {
        // Completare
        if (opere.containsKey(codiceInventario)) {
            opere.remove(codiceInventario);
            return true;
        } else {
            return false;
        }
    }

    public Opera cercaOpera(String codiceInventario) {
        // Completare
        return opere.get(codiceInventario);
    }

    public void salvaArchivio(String nomeFile) throws IOException {
        // Completare
        ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(nomeFile)));
        oos.writeObject(this);
        oos.close();
    }

    public static ArchivioOpere caricaArchivio(String nomeFile) throws IOException, ClassNotFoundException{
        // Completare
        ArchivioOpere archivio = new ArchivioOpere(); 
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(nomeFile)));
        archivio = (ArchivioOpere) ois.readObject();
        ois.close();
        return archivio;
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
