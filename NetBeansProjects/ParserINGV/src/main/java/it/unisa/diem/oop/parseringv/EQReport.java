/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.parseringv;

/**
 *
 * @author leonardorundo
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class EQReport implements Iterable<EQEvent> {
    
    private String name;
    private List<EQEvent> report;

    public EQReport(String name) {
        this.name = name;
        report = new ArrayList<>();
    }
    
    public void addEvent(EQEvent e) {
    
        report.add(e);
    }
    
    public void sort(Comparator<EQEvent> c) {
        
        
        report.sort(c);
    
    
    }
    
    public void sort() {
    
    report.sort(null);
    
    }

    @Override
    public String toString() {
        return "EQReport{" + "name=" + name + " \n" + report + '}';
    }
    
    // soluzione con lettura linea per linea e scansione con singolo carattere di delimitazione
    public static EQReport readFromTextFile(String filename) {
    
        EQReport eqr = new EQReport("Report from textfile:" + filename);
        
        try(BufferedReader reader =new BufferedReader(new FileReader(filename))) {
      
            String line;
          
            while ( (line=reader.readLine()) != null ) {
            
                EQEvent e = new EQEvent();
                
                Scanner i =new Scanner(line);
                i.useLocale(Locale.US);
                i.useDelimiter("\\|"); // escape del carattere speciale pipe nelle espressioni regolari
                
         
                
                e.setEventID(i.next());
                e.setTime(LocalDateTime.ofInstant(Instant.parse(i.next()+"Z"), ZoneId.systemDefault()));
                e.setLatitude(i.nextDouble());
                e.setLongitude(i.nextDouble());
                e.setDepthkm(i.nextDouble());
                e.setAuthor(i.next());
                e.setCatalog(i.next());
                e.setContributor(i.next());
                e.setContributorID(i.next());
                e.setMagType(i.next());
                e.setMagnitude(i.nextDouble());
                e.setMagAuthor(i.next());
                e.setEventLocationName(i.next());
                
                eqr.addEvent(e);
            
            
            }
                   
        } catch (FileNotFoundException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    return eqr;
    }
    // soluzione tramite scansione con due caratteri di delimitazione alternativi
    public static EQReport readFromTextFileBis(String filename) {
    
        EQReport eqr = new EQReport("Report from textfile:" + filename);
        
        try(Scanner i = new Scanner(new BufferedReader(new FileReader(filename)))) {
 
                EQEvent e;

                i.useLocale(Locale.US);
                i.useDelimiter("\\||\\n"); // espressione regolare con OR logico dei caratteri pipe e fine linea
               
                
         while(i.hasNext()){
             
                e = new EQEvent();
                
                e.setEventID(i.next());
                e.setTime(LocalDateTime.parse(i.next()));
                e.setLatitude(i.nextDouble());
                e.setLongitude(i.nextDouble());
                e.setDepthkm(i.nextDouble());
                e.setAuthor(i.next());
                e.setCatalog(i.next());
                e.setContributor(i.next());
                e.setContributorID(i.next());
                e.setMagType(i.next());
                e.setMagnitude(i.nextDouble());
                e.setMagAuthor(i.next());
                e.setEventLocationName(i.next());
                
                eqr.addEvent(e);
            
         }
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    return eqr;
    }
    
    
    public static void printToTextFile(EQReport eqr, String filename) {
    
    
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            
            for(EQEvent e : eqr) {
            
               
                
                writer.write(   e.getEventID() + '|' + 
                                e.getTime()+ '|'+
                                e.getLatitude() + '|'+
                                e.getLongitude()+ '|' + 
                                e.getDepthkm()+ '|' +
                                e.getAuthor() + '|'+
                                e.getCatalog()+ '|'+
                                e.getContributor() +'|'+
                                e.getContributorID()+ '|'+
                                e.getMagType()+ '|'+
                                e.getMagnitude()+ '|'+
                                e.getMagAuthor() + '|' +
                                e.getEventLocationName()+ '\n');
            
            
            }
        
        } catch (IOException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    
    }

    @Override
    public Iterator<EQEvent> iterator() {
    
        return report.iterator();
        
       
    }

 
}
