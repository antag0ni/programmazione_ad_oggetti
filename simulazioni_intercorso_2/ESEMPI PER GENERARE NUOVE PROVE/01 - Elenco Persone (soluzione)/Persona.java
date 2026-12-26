/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.simulazioneprovafinale1;

import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author leonardorundo
 */
public class Persona {
    
    private final String nome;
    private final LocalDate dataNascita;
    private final String codiceFiscale;
    
    public Persona(String nome, LocalDate dataNascita, String codiceFiscale) {
        this.nome = nome;
        this.dataNascita = dataNascita;
        this.codiceFiscale = codiceFiscale;
    }
    
    /*Metodi Getter*/
    public String getNome(){
        return this.nome;
    }
    
    public String getCodiceFiscale(){
        return this.codiceFiscale;
    }
    
    public LocalDate getDataNascita(){
        return this.dataNascita;
    }
    
    @Override
    public int hashCode() {
        return 31*this.codiceFiscale.hashCode();
    }
    
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(this == obj) return true;
        if(!(obj instanceof Persona)) return false;
        
        Persona p = (Persona) obj;
        return this.codiceFiscale.equals(p.codiceFiscale);
    }
    
    @Override
    public String toString() {
        return "Persona -> Nome: "+this.nome+", Data di nascita: "+this.dataNascita+", Codice fiscale: "+this.codiceFiscale;
    }
    
}
