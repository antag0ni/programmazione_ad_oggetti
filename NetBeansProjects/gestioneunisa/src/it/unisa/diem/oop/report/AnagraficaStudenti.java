/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.report;

import it.unisa.diem.oop.persone.Studente;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author antagoni
 */
public class AnagraficaStudenti implements Serializable{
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
    
    public void salvaDOS(String nomefile) throws IOException {
        FileOutputStream fos = null;
        BufferedOutputStream bos = null;
        DataOutputStream dos = null;
        try {
            fos = new FileOutputStream(nomefile);
            bos = new BufferedOutputStream(fos);
            dos = new DataOutputStream(bos);

            dos.writeUTF(descrizione);
            
            for (Studente s : anagrafica.values()) {
                dos.writeUTF(s.getNome());
                dos.writeUTF(s.getCognome());
                dos.writeUTF(s.getCodiceFiscale());
                dos.writeUTF(s.getMatricola());
                dos.writeUTF(s.getRuolo());
                dos.writeDouble(s.getVotoMedio());
            } 
            
        } catch (IOException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            dos.close();
        }

    }
    
    public static AnagraficaStudenti leggiDIS(String nomefile) {
        AnagraficaStudenti a = null;

        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(nomefile)))) {
            String descrizione = dis.readUTF();
            a = new AnagraficaStudenti(descrizione);

            while (true) {
                String nome = dis.readUTF();
                String cognome = dis.readUTF();
                String codFiscale = dis.readUTF();
                String matricola = dis.readUTF();
                String ruolo = dis.readUTF();
                double votoMedio = dis.readDouble();
                
                Studente s = new Studente(nome, cognome, codFiscale, matricola, votoMedio);
                
                a.aggiungi(s);
            }
        } catch (EOFException e) {

        } catch (IOException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        }

        return a;
    }
    
    public void salvaOBJ(String nomefile) {
        try( ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(nomefile))) ) {
            oos.writeObject(this);
            
        } catch (IOException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static AnagraficaStudenti leggiOBJ(String nomefile) {
        AnagraficaStudenti a = null;
       
        try ( ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(nomefile))) ) {
            a = (AnagraficaStudenti) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return a;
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

