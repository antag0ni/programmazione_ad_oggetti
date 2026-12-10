/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.librettoesamisuperati;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author leonardorundo
 */
public class LibrettoEsami implements Serializable {
    
// --- Attributi ---
// Mappa ordinata per chiave (nome insegnamento): ogni chiave associa un TreeSet ordinato
// secondo l'ordine naturale di EsameSuperato (basato su id univoco) ed evita duplicati per id.
private Map<String, TreeSet<EsameSuperato>> libretto;

// Contatore globale di classe per tracciare il numero di esami aggiunti;
// essendo static non viene serializzato con l'istanza in formato binario.
private static int cont = 0;

// --- Metodi ---
public LibrettoEsami() {
    // TreeMap mantiene le chiavi (nomi degli insegnamenti) automaticamente ordinate in ordine alfabetico.
    this.libretto = new TreeMap<>();
}

public void aggiungi(EsameSuperato s) {
    if (libretto.containsKey(s.getNomeInsegnamento())) {
        // Riutilizza il TreeSet esistente per l'insegnamento così gli esami restano ordinati per id.
        TreeSet<EsameSuperato> m = libretto.get(s.getNomeInsegnamento());
        m.add(s);
    } else {
        // Crea un nuovo TreeSet alla prima occorrenza dell'insegnamento per aggregare i relativi esami.
        TreeSet<EsameSuperato> f = new TreeSet<>();
        f.add(s);
        libretto.put(s.getNomeInsegnamento(), f);
    }

    // Incrementa il contatore complessivo degli inserimenti effettuati.
    cont++;
}

    public LibrettoEsami leggiDaFile(String filename) throws FileNotFoundException{
        FileReader fr = new FileReader(filename);
        LibrettoEsami libretto = new LibrettoEsami();
        EsameSuperato s;
        Scanner m = new Scanner(fr);
        m.useDelimiter(",|\\n");
        
        while(m.hasNext()){
            s = new EsameSuperato(m.next(),LocalDate.parse(m.next()), m.next(),Integer.parseInt(m.next()));
            libretto.aggiungi(s);
        }
        
        return libretto;
        
    }
    
    public void stampaPerInsegnamento(){
        String s = "Esami presenti nel libretto: " + cont + "\nElenco:\n";
        System.out.println(s);
        for(Map.Entry<String,TreeSet<EsameSuperato>> b : libretto.entrySet()){
            System.out.println(b.getValue());
        }
    }
    
    public void stampaInsegnamento(String insegnamento){
        for(Map.Entry<String,TreeSet<EsameSuperato>> b : libretto.entrySet()){
            if(b.getKey().equals(insegnamento))
                System.out.println(b.getValue());
                    
        }
    }
    
    public void stampaMatricola(String matricola){
        for(Map.Entry<String,TreeSet<EsameSuperato>> b : libretto.entrySet()){
            for(EsameSuperato m:b.getValue()){
                if(m.getMatricolaStudente().equals(matricola))
                    System.out.println(m);
            }
        }
    }
    
    public LibrettoEsami leggiBinSer(String filename) throws FileNotFoundException, IOException{
         LibrettoEsami a = null; 
        
        FileInputStream fis = new FileInputStream (filename);
        BufferedInputStream bis = new BufferedInputStream(fis);
        ObjectInputStream ois = new ObjectInputStream(bis);
        
        try {
           
            a = (LibrettoEsami) ois.readObject();
        }catch (Exception ex) {
            Logger.getLogger(LibrettoEsami.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            ois.close();
        }
        return a;

    }
    
    public void salvaBinSer(String filename) throws FileNotFoundException, IOException{
        
        FileOutputStream fos = new FileOutputStream(filename);
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        
        try{
            oos.writeObject(this);
        }finally{
        
        oos.close();
        }
    }
    
    
    public List<EsameSuperato> getLibrettoOrdinato(CriterioOrdinamento criterio) {
    // Creazione di una lista da ordinare in base a CriterioOrdinamento
    List<EsameSuperato> allExams = new ArrayList<>();

    for (TreeSet<EsameSuperato> elencoEsami : libretto.values()) {
        if (elencoEsami != null) {
            allExams.addAll(elencoEsami);
        }
    }

    Comparator<EsameSuperato> myComparator;

    if (criterio == CriterioOrdinamento.MATRICOLA) {
        myComparator = new Comparator<EsameSuperato>() {
            @Override
            public int compare(EsameSuperato e1, EsameSuperato e2) {
                int cmp = e1.getMatricolaStudente().compareTo(e2.getMatricolaStudente());
                if (cmp != 0) {
                    return cmp;
                }
                return e1.compareTo(e2);
            }
        };
    } else {
        myComparator = new Comparator<EsameSuperato>() {
            @Override
            public int compare(EsameSuperato e1, EsameSuperato e2) {
                int cmp = e1.getNomeInsegnamento().compareTo(e2.getNomeInsegnamento());
                if (cmp != 0) {
                    return cmp;
                }
                return e1.compareTo(e2);
            }
        };
    }

    Collections.sort(allExams, myComparator);
    return allExams;
}
    
    
}
