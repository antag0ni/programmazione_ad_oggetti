// Importare ulteriori package, ove necessario
import java.util.*;
import java.io.*;

public class GestoreFlottaNoleggio {

    // Attributi
    private final Map<Integer, VeicoloNoleggio> gestore;
    // Costruttore
    public GestoreFlottaNoleggio() {
        this.gestore = new LinkedHashMap<>();
    }
    // Metodi

    public void aggiungiVeicolo(VeicoloNoleggio v) {
        // Completare
        gestore.put(v.getCodiceVeicolo(), v);
    }

    public void rimuoviVeicolo(Integer code) {
        // Completare
        gestore.remove(code);
    }

    public VeicoloNoleggio cercaVeicolo(Integer code) {
        // Completare
        return gestore.get(code);
    }

    public void esportaFlotta(String nomefile) {
        // Completare
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomefile)))) {
            for (VeicoloNoleggio v : gestore.values()) {
                if (v instanceof BiciclettaElettrica) {
                    BiciclettaElettrica b = (BiciclettaElettrica) v;
                    pw.println(b.getClass().getSimpleName()+";"+b.getCodiceVeicolo()+";"+b.getModello()+";"+b.getCaricaMassima()+";"+b.getAnnoImmissione()+";"+b.getNumeroRapporti());
                } else if (v instanceof MonopattinoElettrico) {
                    MonopattinoElettrico m = (MonopattinoElettrico) v;
                    pw.println(m.getClass().getSimpleName()+";"+m.getCodiceVeicolo()+";"+m.getModello()+";"+m.getCaricaMassima()+";"+m.getAnnoImmissione()+";"+m.getPressionePneumatici());
                } else if (v instanceof VeicoloNoleggio) {
                    pw.println(v.getClass().getSimpleName()+";"+v.getCodiceVeicolo()+";"+v.getModello()+";"+v.getCaricaMassima()+";"+v.getAnnoImmissione()+";"+"-1");
                }
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public GestoreFlottaNoleggio importaFlotta(String nomefile) {
        // Completare
        GestoreFlottaNoleggio newGestore = new GestoreFlottaNoleggio();
        try (Scanner s = new Scanner(new BufferedReader(new FileReader(nomefile)))) {
            s.useLocale(Locale.US);
            s.useDelimiter(";|\\r?\\n");

            while (s.hasNext()) {
                String tipo = s.next();
                int codice = s.nextInt();
                String modello = s.next();
                int carica = s.nextInt();
                int anno = s.nextInt();
                
                if (tipo.equals(BiciclettaElettrica.class.getSimpleName())) {
                    int rapporto = s.nextInt();
                    newGestore.aggiungiVeicolo(new BiciclettaElettrica(codice, modello, carica, anno, rapporto));
                } else if (tipo.equals(MonopattinoElettrico.class.getSimpleName())) {
                    double pressione = s.nextDouble();
                    newGestore.aggiungiVeicolo(new MonopattinoElettrico(codice, modello, carica, anno, pressione));
                } else if (tipo.equals(VeicoloNoleggio.class.getSimpleName())) {
                    s.nextInt();
                    newGestore.aggiungiVeicolo(new VeicoloNoleggio(codice, modello, carica, anno));
                }
            }

        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        } catch (RuntimeException ex) {
           // System.out.println(ex.getMessage());
            ex.printStackTrace();
        }
        return newGestore;
    }

    // Override dei metodi
    @Override
    public String toString() {
        // Completare
        StringBuilder sb = new StringBuilder();
        for (VeicoloNoleggio v : gestore.values()) {
            sb.append(v);
        }
        return sb.toString();
    }
}
