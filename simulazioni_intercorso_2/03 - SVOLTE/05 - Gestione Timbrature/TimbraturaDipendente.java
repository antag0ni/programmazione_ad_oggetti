/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

// Importare ulteriori package, ove necessario

import java.time.LocalDateTime;

public class TimbraturaDipendente implements Comparable<TimbraturaDipendente> {
    
    //Attributi
    private final Dipendente dipendente;
    private final LocalDateTime timeTimbIngresso;
    
    //Costruttore
    public TimbraturaDipendente(Dipendente dipendente, LocalDateTime timeTimbIngresso) {
        this.dipendente = dipendente;
        this.timeTimbIngresso = timeTimbIngresso;
    }
    
    //Getter
    public Dipendente getDipendente() {
        return dipendente;
    }

    public LocalDateTime getTimeTimbIngresso() {
        return timeTimbIngresso;
    }
    
    //Metodi
    @Override
    public int compareTo(TimbraturaDipendente timb) {
        return timeTimbIngresso.compareTo(timb.getTimeTimbIngresso());
    }

    @Override
    public String toString() {
        return String.format("Timbratura Dipendente%nCodice fiscale=%s%nCognome=%s%nNome=%s%nData ingresso=%s%n",
                             dipendente.getCodiceFiscale(),
                             dipendente.getCognome(),
                             dipendente.getNome(),
                             timeTimbIngresso.toString()
                            );
    }
    
}
