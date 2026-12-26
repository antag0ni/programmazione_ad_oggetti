package it.unisa.diem.oop.gestionetimbrature;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author leonardorundo
 */
public class Dipendente implements Comparable<Dipendente> {
    
    //Attributi
    private final String codiceFiscale;
    private final String cognome;
    private final String nome;

    
    //Costruttore
    public Dipendente(String codiceFiscale, String cognome, String nome){
       this.codiceFiscale = codiceFiscale;
       this.cognome = cognome;
       this.nome = nome;
    }
    
    //Getter
    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public String getCognome() {
        return cognome;
    }

    public String getNome() {
        return nome;
    }

    
    //Metodi
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Dipendente other = (Dipendente) obj;
        if (this.codiceFiscale != other.codiceFiscale) {
            return false;
        }
        return true;
        
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + this.codiceFiscale.hashCode();
        return hash;
    }

    
    @Override
    public int compareTo(Dipendente o){
        return this.codiceFiscale.compareTo(o.getCodiceFiscale());
    }
    
    
    
    @Override
    public String toString(){
        return "Dipendente" + "\nCodice fiscale=" + codiceFiscale
                + "\nCognome=" + cognome +
                "\nNome=" + nome + '\n';
    
    }
    
}
