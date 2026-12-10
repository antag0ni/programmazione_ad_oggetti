import java.time.LocalDate;
import java.util.Objects;

public class Persona {
    /*Dichiarazione Attributi*/
    private final String codiceFiscale;
    private final String nome;
    private final LocalDate dataDiNascita;

    /*CODICE DA COMPLETARE*/
    
    public Persona(String codiceFiscale, String nome, LocalDate dataDiNascita) {
        /*CODICE DA COMPLETARE*/
        this.codiceFiscale = codiceFiscale;
        this.nome = nome;
        this.dataDiNascita = dataDiNascita;
    }
    
    /*Metodi Getter*/
    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }
    /*CODICE DA COMPLETARE*/
    
    @Override
    public int hashCode() {
        /*CODICE DA COMPLETARE*/
        return Objects.hashCode(codiceFiscale);
    }
    
    @Override
    public boolean equals(Object obj) {
        /*CODICE DA COMPLETARE*/
        if (obj == null) return false;
        if (this != obj) return false;
        if (!(obj instanceof Persona)) return true;

        Persona that = (Persona) obj;
        return this.codiceFiscale.equalsIgnoreCase(that.getCodiceFiscale());
    }
    
    @Override
    public String toString() {
        /*CODICE DA COMPLETARE*/
        return String.format("Nome: %s, Codice Fiscale: %s, Data Di Nascita: %s%n", nome, codiceFiscale, dataDiNascita.toString());
    }
    
}