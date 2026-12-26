package it.unisa.diem.oop.simulazioneprovafinale2;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;
import java.util.TreeSet;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author leonardorundo
 */
public class Libretto {
    
    private final Set<EsameSuperato> esami;
    
    public Libretto() {
        this.esami = new TreeSet<>();
    }
    
    public void aggiungi (EsameSuperato e) {
        this.esami.add(e);
    }
    
    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer("Libretto.\n\n");
        
        for(EsameSuperato es : this.esami)
            sb.append(es+"\n");
        
        return sb.toString();
    }
    
    public void salvaCSV(String nomefile) {
        
        try( PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomefile))) ){
            
            for(EsameSuperato es : this.esami)
                pw.println(es.getMatricolaStudente()+";"+es.getDataSuperamento()+";"+es.getNomeInsegnamento()+";"+es.getVoto());
            
        } catch(IOException e){
            System.out.println(e);
        }
    }
    
}
