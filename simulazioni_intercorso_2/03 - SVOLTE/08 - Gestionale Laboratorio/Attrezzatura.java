import java.util.*;

public class Attrezzatura {

    private final String codiceInventario;
    private final String nome;
    private final int annoAcquisizione;

    public Attrezzatura(String codiceInventario, String nome, int annoAcquisizione) {
        this.codiceInventario = codiceInventario;
        this.nome = nome;
        this.annoAcquisizione = annoAcquisizione;
    }

    public String getCodiceInventario() {
        return codiceInventario;
    }

    public String getNome() {
        return nome;
    }

    public int getAnnoAcquisizione() {
        return annoAcquisizione;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codiceInventario.toLowerCase());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (!(obj instanceof Attrezzatura)) return false;
        Attrezzatura that = (Attrezzatura) obj;
        return this.codiceInventario.equalsIgnoreCase(that.getCodiceInventario());
    }

    @Override
    public String toString() {
        return "Codice inventario: " + codiceInventario
                + "\nNome: " + nome
                + "\nAnno acquisizione: " + annoAcquisizione;
    }
}
