/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.report;

import it.unisa.diem.oop.persone.Studente;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author antagoni
 */
public class AnagraficaStudenti {
    private String descrizione;
    private Map<String,Studente> anagrafica;
    
    public AnagraficaStudenti(String descrizione) {
        this.descrizione = descrizione;
        this.anagrafica = new HashMap<>();
    }
    
    public void aggiungi(Studente s) {
        this.anagrafica.putIfAbsent(s.getMatricola(), s);
    }
    
    public void remove(Studente s) {
        this.anagrafica.remove(s.getMatricola());
    }
    
    public Studente cerca(String matricola) {
        return this.anagrafica.get(matricola);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Anagrafica: ");
        
        sb.append(this.descrizione + '\n');
        // sb.append(this.anagrafica);
        
        for ( Studente s : anagrafica.values() ) {
            sb.append(s);
        }
        
        return sb.toString();
    }
}

