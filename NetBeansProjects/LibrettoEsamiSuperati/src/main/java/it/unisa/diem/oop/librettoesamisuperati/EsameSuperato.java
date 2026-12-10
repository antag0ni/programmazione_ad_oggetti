/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.librettoesamisuperati;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author leonardorundo
 */
public class EsameSuperato implements Comparable<EsameSuperato>, Serializable {
    
    //Attributi
    private final String matricolaStudente;
    private final LocalDate giornoSuperamento;
    private final String nomeInsegnamento;
    private final int voto;
    private static int cont = 0;
    private final int id;
    
    //Metodi
    public EsameSuperato(String matricolaStudente, LocalDate giornoSuperamento, String nomeInsegnamento, int voto){
       this.giornoSuperamento = giornoSuperamento;
       this.matricolaStudente = matricolaStudente;
       this.nomeInsegnamento = nomeInsegnamento;
       this.voto = voto;
       this.id = cont++;
    }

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
        final EsameSuperato other = (EsameSuperato) obj;
        if (this.id != other.id) {
            return false;
        }
        return true;
        
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + this.id;
        return hash;
    }

    public String getMatricolaStudente() {
        return matricolaStudente;
    }


    public LocalDate getGiornoSuperamento() {
        return giornoSuperamento;
    }

    public String getNomeInsegnamento() {
        return nomeInsegnamento;
    }

    public int getVoto() {
        return voto;
    }

    public int getId() {
        return id;
    }

    
    @Override
    public int compareTo(EsameSuperato o){
        if(this.id < o.id)
            return 1;
        else if(this.id == o.id)
            return 0;
        else
            return -1;
    }
    
    
    
    @Override
    public String toString(){
        return "*EsameSuperato" + "\nmatricola=" + matricolaStudente
                + "\ndataSuperamento=" + giornoSuperamento +
                "\nnomeEsame=" + nomeInsegnamento + 
                "\nvoto=" + voto + '\n';
    
    }
    
}
