/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestionetimbrature;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author leonardorundo
 */
public class GestoreTimbrature {
    
    //Attributi
    private final Map<String,TreeSet<TimbraturaDipendente>> timbrature;
    
    //Costruttore
    public GestoreTimbrature(){
        this.timbrature = new TreeMap<>();
    }
    
    //Metodi
    public void aggiungiTimbratura(TimbraturaDipendente td){
        if(timbrature.containsKey(td.getDipendente().getCodiceFiscale())){
            TreeSet timbratureDipendente = timbrature.get(td.getDipendente().getCodiceFiscale());
            timbratureDipendente.add(td);
        }
        else{
            TreeSet<TimbraturaDipendente> newTimbratureDipendente = new TreeSet<>();
            newTimbratureDipendente.add(td);
            timbrature.put(td.getDipendente().getCodiceFiscale(), newTimbratureDipendente);
        }
        
    }
    
    public void stampaTimbrature(){
        String s = "Elenco Timbrature:\n";
        System.out.println(s);
        for(Map.Entry<String,TreeSet<TimbraturaDipendente>> es : timbrature.entrySet()){
            System.out.println(es.getValue());
        }
    }
    
    public void stampaPerDipendente(String codiceFiscale){
        for(Map.Entry<String,TreeSet<TimbraturaDipendente>> es : timbrature.entrySet()){
            if(es.getKey().equals(codiceFiscale))
                System.out.println(es.getValue());
                    
        }
    }
    
    public void salvaTimbratureDipendente(String codiceFiscale) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(codiceFiscale + ".bin")))) {
            for(Map.Entry<String,TreeSet<TimbraturaDipendente>> es : timbrature.entrySet()){
            if(es.getKey().equals(codiceFiscale)){
                TreeSet<TimbraturaDipendente> tdTS = es.getValue();
                dataOutputStream.writeInt(tdTS.size());
                for(TimbraturaDipendente td: tdTS){
                    dataOutputStream.writeUTF(td.getDipendente().getCodiceFiscale());
                    dataOutputStream.writeUTF(td.getDipendente().getNome());
                    dataOutputStream.writeUTF(td.getDipendente().getCognome());
                    dataOutputStream.writeUTF(td.getDataIngresso().toString());
                }
                
            }
                    
        }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
            
            
    }
    
    public void leggiTimbratureDipendente(String codiceFiscale) {
        try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(codiceFiscale + ".bin")))) {
            int size = dataInputStream.readInt();
            for(int i=0; i < size; i++) {
                String codiceFiscaleDip = dataInputStream.readUTF();
                String nomeDip = dataInputStream.readUTF();
                String cognomeDip = dataInputStream.readUTF();
                String dataIngressoDip = dataInputStream.readUTF();
                
                System.out.println(codiceFiscaleDip + " " + nomeDip + " " + cognomeDip + " " + dataIngressoDip);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
            
    }
    
}
