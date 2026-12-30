// Importare ulteriori package, ove necessario
import java.util.*;

public class VeicoloNoleggio {

    // Attributi
    private final int codiceVeicolo;
    private final String modello;
    private final int caricaMassima;
    private final int annoImmissione;

    // Costruttore
    public VeicoloNoleggio(int codiceVeicolo, String modello, int caricaMassima, int annoImmissione) {
        this.codiceVeicolo = codiceVeicolo;
        this.modello = modello;
        this.caricaMassima = caricaMassima;
        this.annoImmissione = annoImmissione;
    }

    // Getter
    public int getCodiceVeicolo() {
        return codiceVeicolo;
    }

    public String getModello() {
        return modello;
    }

    public int getCaricaMassima() {
        return caricaMassima;
    }

    public int getAnnoImmissione() {
        return annoImmissione;
    }

    // Comportamenti

    public void effettuaControllo() {
        // Completare
        System.out.println(String.format("Veicolo %d: controllo generale", codiceVeicolo));
    }

    // Override dei metodi
    @Override
    public int hashCode() {
        return Objects.hashCode(codiceVeicolo);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (!(obj instanceof VeicoloNoleggio)) return false;

        VeicoloNoleggio that = (VeicoloNoleggio) obj;
        return ((Integer)this.codiceVeicolo).equals((Integer)that.getCodiceVeicolo());
    }

    @Override
    public String toString() {
        return String.format("Codice: %d%nModello: %s%nCarica Massima (km): %d%nAnno Immissione: %d%n", codiceVeicolo, modello, caricaMassima, annoImmissione);
    }
}
