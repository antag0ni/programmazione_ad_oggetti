package it.unisa.diem.oop.simulazioneprovafinale2;


import java.time.LocalDate;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author leonardorundo
 */
class EsameSuperato implements Comparable<EsameSuperato> {
    
    private final String matricolaStudente;
    private final LocalDate dataSuperamento;
    private final String nomeInsegnamento;
    private final int voto;
    
    public EsameSuperato(String matricolaStudente, LocalDate dataSuperamento, String nomeInsegnamento, int voto) {
        this.matricolaStudente = matricolaStudente;
        this.dataSuperamento = dataSuperamento;
        this.nomeInsegnamento = nomeInsegnamento;
        this.voto = voto;
    }
    
    public String getMatricolaStudente(){
        return this.matricolaStudente;
    }
    
    public LocalDate getDataSuperamento(){
        return this.dataSuperamento;
    }
    
    public String getNomeInsegnamento(){
        return this.nomeInsegnamento;
    }
    
    public int getVoto(){
        return this.voto;
    }
    
    @Override
    public int hashCode() {
        return this.matricolaStudente.hashCode() + this.nomeInsegnamento.hashCode();
    }
    
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(this == obj) return true;
        if(!(obj instanceof EsameSuperato)) return false;
        
        EsameSuperato es = (EsameSuperato) obj;
        return this.matricolaStudente.equals(es.matricolaStudente) && this.nomeInsegnamento.equals(es.nomeInsegnamento);
    }
    
    @Override
    public String toString() {
        return "Esame Superato -> Matricola Studente: "+this.matricolaStudente+", Data Superamento: "+this.dataSuperamento+", Nome Insegnamento: "+this.nomeInsegnamento+", Voto: "+this.voto;
    }
    
    @Override
    public int compareTo(EsameSuperato es) {
        
        if(!this.matricolaStudente.equals(es.matricolaStudente))
            return this.matricolaStudente.compareTo(es.matricolaStudente);
        
        return this.nomeInsegnamento.compareTo(es.nomeInsegnamento);
    }
    
}
