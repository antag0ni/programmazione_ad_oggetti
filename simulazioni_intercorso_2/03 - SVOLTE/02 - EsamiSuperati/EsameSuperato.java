import java.time.LocalDate;
import java.util.Objects;

public class EsameSuperato implements Comparable<EsameSuperato> // completare
{
    // completare
    private final String matricolaStudente;
    private final LocalDate dataSuperamento;
    private final String nomeInsegnamento;
    private final int voto;

    public EsameSuperato(String matricolaStudente, LocalDate dataSuperamento, String nomeInsegnamento, int voto) {
        //completare
        this.matricolaStudente = matricolaStudente;
        this.dataSuperamento = dataSuperamento;
        this.nomeInsegnamento = nomeInsegnamento;
        this.voto = voto;
    }

    public String getMatricola() {
        return matricolaStudente;
    }
    
    public LocalDate getData() {
        return dataSuperamento;
    }

    public String getNome() {
        return nomeInsegnamento;
    }

    public int getVoto() {
        return voto;
    }

    @Override
    public int hashCode() {
        //completare
        return Objects.hash(matricolaStudente.toLowerCase(), nomeInsegnamento.toLowerCase());
    }
    
    @Override
    public boolean equals(Object obj) {
        // completare
        if (obj == null) return false;
        if (this == obj) return true;
        if (!(obj instanceof EsameSuperato)) return false;

        EsameSuperato that = (EsameSuperato) obj;
        return this.matricolaStudente.equalsIgnoreCase(that.getMatricola()) && this.nomeInsegnamento.equalsIgnoreCase(that.nomeInsegnamento);
    }

    @Override
    public String toString() {
    // completare
        return String.format("matricolaStudente:%s, dataSuperamento:%s, nomeInsegnamento:%s, voto:%d%n", matricolaStudente, dataSuperamento.toString(), nomeInsegnamento, voto);
    }

    @Override
    public int compareTo(EsameSuperato esame) {
    // completare
        int result = this.getMatricola().compareToIgnoreCase(esame.getMatricola());
        if (result == 0)
            return this.getNome().compareToIgnoreCase(esame.getNome());
        return result;
    }
}