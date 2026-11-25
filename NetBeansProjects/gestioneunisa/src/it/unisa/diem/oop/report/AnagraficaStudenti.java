/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.report;

import it.unisa.diem.oop.persone.Studente;
import java.io.*;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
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
    
    // BYTESTREAM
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
    
    // SERIALIZZAZIONE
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
    
    // STREAM CARATTERI
    public void salvaCSV() {
        String nomefile = descrizione + ".csv";
        
        try ( PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomefile))) ) {
            
            pw.println("NOME;COGNOME;CODICEFISCALE;MATRICOLA;VOTOMEDIO");
            
            for (Studente s : anagrafica.values()) {
                pw.append(s.getNome());
                pw.append(";");
                
                pw.append(s.getCognome());
                pw.append(";");
                
                pw.append(s.getCodiceFiscale());
                pw.append(";");
                
                pw.append(s.getMatricola());
                pw.append(";");
                
                //pw.println(s.getVotoMedio());
                
                pw.format(Locale.ITALY, "%.2f%n", s.getVotoMedio());
            }
            
        } catch (IOException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public AnagraficaStudenti leggiCSV(String nomefile) {
        
        String descrizione = nomefile.split("\\.")[0]; // espressione regolare \\. -> .
        
        AnagraficaStudenti a = new AnagraficaStudenti(descrizione);
        
        try ( BufferedReader br = new BufferedReader(new FileReader(nomefile)) ) {
            
            if (br.readLine() == null) return null;
            
            String linea = null;
            
            while ( (linea = br.readLine()) != null ) {
                String campi[] = linea.split(";");
                
                Studente s = new Studente(campi[0], campi[1], campi[2], campi[3], Double.parseDouble(campi[4]));
                
                a.aggiungi(s);
            }
           
            
        } catch (IOException ex) {
            Logger.getLogger(AnagraficaStudenti.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return a;
    }
    
    public AnagraficaStudenti leggiCSVScan(String nomefile) {
        
        String descrizione = nomefile.split("\\.")[0];
        
        AnagraficaStudenti a = new AnagraficaStudenti(descrizione);
        
        try ( Scanner s = new Scanner(new BufferedReader(new FileReader(nomefile))) ) {
            
            // s.useDelimiter("[;\n]"); // ; or \n
            s.useDelimiter("[;\r\n]+");
            s.useLocale(Locale.ITALY);
            
            
            if (s.nextLine() == null) return null;
            
            while(s.hasNext()) {
                // SI DOVREBBE EFFETUARE UN CONTROLLO

                String nome = s.next();
                String cognome = s.next();
                String codiceFiscale = s.next();
                String matricola = s.next();
                double votoMedio = s.nextDouble();
                
                Studente st = new Studente(nome, cognome, codiceFiscale, matricola, votoMedio);
                a.aggiungi(st);
                
            }
            
        } catch (FileNotFoundException ex) {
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

