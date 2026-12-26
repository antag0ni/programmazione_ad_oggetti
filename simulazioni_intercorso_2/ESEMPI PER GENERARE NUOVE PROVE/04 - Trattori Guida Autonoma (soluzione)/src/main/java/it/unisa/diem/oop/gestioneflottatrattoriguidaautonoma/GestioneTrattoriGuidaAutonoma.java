/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestioneflottatrattoriguidaautonoma;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author leonardorundo
 */
public class GestioneTrattoriGuidaAutonoma {
    
    private Map<Integer,Trattore> flottaTrattori;
    
    public GestioneTrattoriGuidaAutonoma(){
        flottaTrattori = new LinkedHashMap<>();
    }
    
    public void aggiungiTrattore(Trattore d){
        flottaTrattori.put(d.getIdTelaio(), d);
    }
    
    public void rimuoviTrattore(int idTelaio){
        flottaTrattori.remove(idTelaio);
    }
    
    public Trattore ricercaTrattore(int tId){
        return flottaTrattori.get(tId);
    }
    
    public void esportaInventarioTrattori(String nomeFile) {

        try(PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile)))) {
            
            for(Integer tId : flottaTrattori.keySet()){
                Trattore currTruck = flottaTrattori.get(tId);
                if(currTruck instanceof Irrigatore) {
                    Irrigatore currIrr = (Irrigatore) currTruck;
                    pw.println(currIrr.getClass().getSimpleName() + ";" + currIrr.getIdTelaio()
                            + ";" + currIrr.getModello() + ";" + currIrr.getPeso() +
                            ";" + currIrr.getAnnoImmatricolazione() + ";" + currIrr.getNumeroTestine());
                }
                else if(currTruck instanceof Imballatrice) {
                    Imballatrice currImb = (Imballatrice) currTruck;
                    pw.println(currImb.getClass().getSimpleName()  + ";" + currImb.getIdTelaio()
                            + ";" + currImb.getModello() + ";" + currImb.getPeso() +
                            ";" + currImb.getAnnoImmatricolazione() + ";" + currImb.getNumeroRulli());
                }
                else if(currTruck instanceof Trattore) {
                    pw.println(currTruck.getClass().getSimpleName()  + ";" + currTruck.getIdTelaio()
                            + ";" + currTruck.getModello() + ";" + currTruck.getPeso() +
                            ";" + currTruck.getAnnoImmatricolazione() + ";" + -1);
                }
            }
            
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    
    public GestioneTrattoriGuidaAutonoma importaInventarioTrattori(String nomeFile) {
        GestioneTrattoriGuidaAutonoma gestoreTrattori = new GestioneTrattoriGuidaAutonoma();
        
        try(Scanner scan = new Scanner(new BufferedReader(new FileReader(nomeFile)))){
            scan.useLocale(Locale.US);
            scan.useDelimiter(";|\\n");
            String tipoTrattore;
            int idTelaio;
            String modello;
            int peso;
            int annoImmatricolazione;
            
            while(scan.hasNext()){
                tipoTrattore = scan.next();
                idTelaio = scan.nextInt();
                modello = scan.next();
                peso = scan.nextInt();
                annoImmatricolazione = scan.nextInt();
                if (tipoTrattore.equals(Irrigatore.class.getSimpleName())) {
                    int numTestine = scan.nextInt();
                    Irrigatore newIrr = new Irrigatore(idTelaio, modello, peso, annoImmatricolazione, numTestine);
                    gestoreTrattori.aggiungiTrattore(newIrr);
                }
                else if (tipoTrattore.equals(Imballatrice.class.getSimpleName())) {
                    int numRulli = scan.nextInt();
                    Imballatrice newImb = new Imballatrice(idTelaio, modello, peso, annoImmatricolazione, numRulli);
                    gestoreTrattori.aggiungiTrattore(newImb);
                }
                else if (tipoTrattore.equals(Trattore.class.getSimpleName())) {
                    int numFoo = scan.nextInt();
                    Trattore newTr = new Trattore(idTelaio, modello, peso, annoImmatricolazione);
                    gestoreTrattori.aggiungiTrattore(newTr);
                }
            }
        }catch(FileNotFoundException e){
            System.out.println(e);
            return null;
        }catch(RuntimeException e){//Raggiunta la fine del file
        }
        
        return gestoreTrattori;
    }

    
    @Override
    public String toString(){
        StringBuffer sb = new StringBuffer();
        
        for(Integer tId : flottaTrattori.keySet()){
            sb.append(flottaTrattori.get(tId).toString());
            sb.append("\n");
        }
        
        return sb.toString();
    }
    
}
