/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.simulazioneprovafinale1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author leonardorundo
 */
public class Elenco {
    
    private final Map<String, Persona> persone;
    
    public Elenco(){
        this.persone = new HashMap<>();
    }
    
    public void aggiungi(Persona p) {
        this.persone.put(p.getCodiceFiscale(), p);
    }
    
    public Persona cerca(String codFiscale) {
        return this.persone.get(codFiscale);
    }
    
    public void stampaSuFile(String nomeFile) {
        
        try ( PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile))) ) {
            
            for(Persona p : this.persone.values())
                pw.println(p.getNome()+";"+p.getCodiceFiscale()+";"+p.getDataNascita());
            
        } catch (IOException e){
            System.out.println(e);
        }
        
    }
    
    public void leggiCSV(String nomeFile) {
        
        try(BufferedReader bf = new BufferedReader(new FileReader(nomeFile))) {
            
            String l;
            
            while((l = bf.readLine()) != null) {
            
                System.out.println(l);
            
            
            }
            
        
        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
        
    }

    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer("Elenco:\n");
        
        for(Persona p : this.persone.values())
            sb.append(p+"\n");
            
        return sb.toString();
    }
    
}
