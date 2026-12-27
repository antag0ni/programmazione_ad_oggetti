/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestionetimbrature;

import java.time.LocalDateTime;

/**
 *
 * @author leonardorundo
 */
public class TimbraturaDipendente implements Comparable<TimbraturaDipendente> {
    
    //Attributi
    private final Dipendente dipendente;
    private final LocalDateTime dataIngresso;
    
    //Costruttore
    public TimbraturaDipendente(Dipendente dipendente, LocalDateTime dataIngresso){
        this.dipendente = dipendente;
        this.dataIngresso = dataIngresso;
        
    }
    
    //Getter
    public Dipendente getDipendente(){
        return dipendente;
    }
    
    public LocalDateTime getDataIngresso(){
        return dataIngresso;
    }
    
    //Metodi
    @Override
    public int compareTo(TimbraturaDipendente o){
        return this.dataIngresso.compareTo(o.getDataIngresso());
    }
    
    @Override
    public String toString(){
        return "Timbratura " + dipendente.toString()
                + "Data ingresso=" + dataIngresso + "\n\n"; 
    }
    
}
