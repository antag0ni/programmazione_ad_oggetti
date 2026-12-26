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
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Dipendente dip1 = new Dipendente("RSSMRC88I89", "Rossi", "Marco");
        Dipendente dip2 = new Dipendente("VRDSMN98K77", "Verdi", "Simone");
        
        TimbraturaDipendente td1 = new TimbraturaDipendente(dip1, LocalDateTime.of(2025, 1, 2, 15, 11));
        TimbraturaDipendente td2 = new TimbraturaDipendente(dip1, LocalDateTime.of(2025, 1, 3, 17, 22));
        TimbraturaDipendente td3 = new TimbraturaDipendente(dip1, LocalDateTime.of(2024, 12, 1, 9, 0));
        
        TimbraturaDipendente td4 = new TimbraturaDipendente(dip2, LocalDateTime.of(2023, 9, 8, 19, 0));
        TimbraturaDipendente td5 = new TimbraturaDipendente(dip2, LocalDateTime.of(2025, 1, 4, 8, 34));
        
        GestoreTimbrature gestoreTimbrature = new GestoreTimbrature();
        
        gestoreTimbrature.aggiungiTimbratura(td1);
        gestoreTimbrature.aggiungiTimbratura(td2);
        gestoreTimbrature.aggiungiTimbratura(td3);
        
        gestoreTimbrature.aggiungiTimbratura(td4);
        gestoreTimbrature.aggiungiTimbratura(td5);
        
        gestoreTimbrature.stampaTimbrature();
        
        System.out.println("\nRicerca per codice fiscale:");
        gestoreTimbrature.stampaPerDipendente("RSSMRC88I89");
        
        //Operazioni I/O su file
        System.out.println("\n*** Scrittura/Lettura su file ***");
        gestoreTimbrature.salvaTimbratureDipendente("RSSMRC88I89");
        gestoreTimbrature.leggiTimbratureDipendente("RSSMRC88I89");
    }
    
    
}
