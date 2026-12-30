import java.io.*;
import java.util.*;

public class GestoreAttrezzature {

    // Attributi
    private final Map<String, Attrezzatura> gestore;

    // Costruttore
    public GestoreAttrezzature() {
        gestore = new LinkedHashMap<>();
    }

    public void aggiungiAttrezzatura(Attrezzatura attrezzatura) {
        // Completare
        if (gestore.containsKey(attrezzatura.getCodiceInventario())) {
            return;
        }
        gestore.put(attrezzatura.getCodiceInventario(), attrezzatura);
    }

    public void rimuoviAttrezzatura(String codiceInventario) {
        // Completare
        gestore.remove(codiceInventario);
    }

    public Attrezzatura cercaAttrezzatura(String codiceInventario) {
        // Completare
        return gestore.get(codiceInventario);
    }

    public void esportaInventario(String nomeFile) {
        // Completare
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile)))) {
            for (Attrezzatura a : gestore.values()) {
                String tipologia = a.getClass().getSimpleName();
                if (tipologia.equals(Microscopio.class.getSimpleName())) {
                    Microscopio m = (Microscopio) a;
                    pw.println(tipologia+";"+m.getCodiceInventario()+";"+m.getNome()+";"+m.getAnnoAcquisizione()+";"+m.getIngrandimentoMassimo());
                } else if (tipologia.equals(Bilancia.class.getSimpleName())) {
                    Bilancia b = (Bilancia) a;
                    pw.println(tipologia+";"+b.getCodiceInventario()+";"+b.getNome()+";"+b.getAnnoAcquisizione()+";"+b.getPortataMassima());
                } else if (tipologia.equals(Attrezzatura.class.getSimpleName())) {
                    pw.println(tipologia+";"+a.getCodiceInventario()+";"+a.getNome()+";"+a.getAnnoAcquisizione()+";"+"-1");
                }
            }
        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
    }

    public void importaInventario(String nomeFile) {
        // Completare
        try (Scanner s = new Scanner(new BufferedReader(new FileReader(nomeFile)))) {
            s.useLocale(Locale.US);
            s.useDelimiter(";|\\R");


            while (s.hasNext()) {
                String tipologia = s.next();
                String codice = s.next();
                String nome = s.next();
                int anno = s.nextInt();
                int attributo = s.nextInt();
                if (tipologia.equals(Microscopio.class.getSimpleName())) {
                    Microscopio m = new Microscopio(codice, nome, anno, attributo);
                    gestore.put(codice, m);
                } else if (tipologia.equals(Bilancia.class.getSimpleName())) {
                    Bilancia b = new Bilancia(codice, nome, anno, attributo);
                    gestore.put(codice, b);
                } else {
                    Attrezzatura a = new Attrezzatura(codice, nome, anno);
                    gestore.put(codice, a);
                }
            }

        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
    }

    @Override
    public String toString() {
        // Completare
        StringBuilder sb = new StringBuilder();
        for (Attrezzatura a : gestore.values()) {
            sb.append(a).append("\n\n"); 
        }
        return sb.toString();
    }
}
