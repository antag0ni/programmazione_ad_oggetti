/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

// Importare ulteriori package, ove necessario
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class GestoreTimbrature {
    
    //Attributi
    private final Map<String, TreeSet<TimbraturaDipendente>> gestore; 
    
    //Costruttore
    public GestoreTimbrature() {
        this.gestore = new TreeMap<>();
    }
    
    //Metodi
    public void aggiungiTimbratura(TimbraturaDipendente timb) {
        
        // Completare
        String code = timb.getDipendente().getCodiceFiscale();
        if (gestore.containsKey(code)) {
            gestore.get(code).add(timb);
        } else {
            TreeSet<TimbraturaDipendente> newElenco = new TreeSet<>();
            newElenco.add(timb);
            gestore.put(code, newElenco);
        }
        
    }
    
    public void stampaPerDipendente(String code) {
        
        // Completare
        if (gestore.containsKey(code)) {
            System.out.println("STAMPA PER DIPENDENTE:");
            for (TimbraturaDipendente t : gestore.get(code)) {
                System.out.println(t);
            }
        } else {
            System.out.println("Dipendente non trovato.");
        }
        
    }
    
    public void stampaTimbrature() {
        
        // Completare
        System.out.println("STAMPA TIMBRATURE:");
        for (TreeSet<TimbraturaDipendente> timbSet : gestore.values()) {
            for (TimbraturaDipendente t : timbSet) {
                System.out.print(t);
            }
        }
    }
    
    
    public void salvaTimbratureDipendente(String code) {
        TreeSet<TimbraturaDipendente> timbDip = new TreeSet<>();
        // Completare
        if (gestore.containsKey(code)) {
            timbDip = gestore.get(code);    
        } else {
            System.out.println("Dipendente non trovato.");
            return;
        }
         
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(code)))) {
            for (TimbraturaDipendente t : timbDip) {
                dos.writeUTF(t.getDipendente().getCodiceFiscale());
                dos.writeUTF(t.getDipendente().getNome());
                dos.writeUTF(t.getDipendente().getCognome());
                dos.writeUTF(t.getTimeTimbIngresso().toString());
            }
        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
            
    }
    
    public void leggiTimbratureDipendente(String code) {
        
        // Completare
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(code)))) {
            while (true) {
                System.out.println(String.format("%s %s %s %s", dis.readUTF(), dis.readUTF(), dis.readUTF(), dis.readUTF()));
            }
        } catch (EOFException ex) {

        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
    }
    
}
