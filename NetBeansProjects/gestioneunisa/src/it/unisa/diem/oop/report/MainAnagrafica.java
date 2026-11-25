/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.report;

import it.unisa.diem.oop.persone.Studente;
import java.io.IOException;

/**
 *
 * @author antagoni
 */
public class MainAnagrafica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        Studente s1 = new Studente("Stefano", "Gialli", "SGL001", "061270001", 28.5);
        Studente s2 = new Studente("Giulia", "Rossi", "RSS002", "061270002", 27.0);
        Studente s3 = new Studente("Marco", "Bianchi", "BNC003", "061270003", 25.5);
        Studente s4 = new Studente("Chiara", "Verdi", "VRD004", "061270004", 29.8);
        Studente s5 = new Studente("Luca", "Neri", "NRI005", "061270005", 24.3);
        Studente s6 = new Studente("Francesca", "Esposito", "ESP006", "061270006", 26.7);
        Studente s7 = new Studente("Davide", "Romano", "RMN007", "061270007", 28.0);
        Studente s8 = new Studente("Sara", "Colombo", "CLB008", "061270008", 30.0);
        Studente s9 = new Studente("Matteo", "Ricci", "RCC009", "061270009", 23.9);
        Studente s10 = new Studente("Elena", "Marino", "MRN010", "061270010", 27.4);
        
        AnagraficaStudenti a = new AnagraficaStudenti("IngInf");
        
        a.aggiungi(s1);
        a.aggiungi(s2);
        a.aggiungi(s3);
        a.aggiungi(s4);
        a.aggiungi(s5);
        a.aggiungi(s6);
        a.aggiungi(s7);
        a.aggiungi(s8);
        a.aggiungi(s9);
        a.aggiungi(s10);
        
        /*
        System.out.println(a);
        
        Studente s = a.cerca("061270008");
        Studente ss = a.cerca("11111");
        
        System.out.println("****");
        System.out.println(s);
        System.out.println("****");
        System.out.println(ss);
        */
        
        // a.salvaDOS("anagrafica.bin");
        
        // AnagraficaStudenti a1 = AnagraficaStudenti.leggiDIS("anagrafica.bin");
        
        // System.out.println(a1);
        
        // System.out.println("SERIALIZZAZIONE");
        // a.salvaOBJ("anagrafica.obj");
        
        // AnagraficaStudenti aa = AnagraficaStudenti.leggiOBJ("anagrafica.obj");
        // System.out.println(aa);
        
        System.out.println("*** Stream a caratteri***");
        a.salvaCSV();
        // System.out.println(a.leggiCSV("IngInf.csv"));
        
        System.out.println(a.leggiCSVScan("IngInf.csv"));
        
    }
    
}
