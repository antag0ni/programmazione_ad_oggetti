import java.io.Serializable;

public class Opera implements Serializable {

    private final String codiceInventario;
    private final String titolo;
    private final int annoAcquisizione;

    public Opera(String codiceInventario, String titolo, int annoAcquisizione) {
        this.codiceInventario = codiceInventario;
        this.titolo = titolo;
        this.annoAcquisizione = annoAcquisizione;
    }

    public String getCodiceInventario() {
        return codiceInventario;
    }

    public String getTitolo() {
        return titolo;
    }

    public int getAnnoAcquisizione() {
        return annoAcquisizione;
    }

    @Override
    public int hashCode() {
        // Completare
    }

    @Override
    public boolean equals(Object obj) {
        // Completare
    }

    @Override
    public String toString() {
        return "Codice inventario: " + codiceInventario
                + "\nTitolo: " + titolo
                + "\nAnno acquisizione: " + annoAcquisizione;
    }
}
