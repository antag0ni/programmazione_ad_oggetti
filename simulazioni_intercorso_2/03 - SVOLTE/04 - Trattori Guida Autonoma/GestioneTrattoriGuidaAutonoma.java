// Importare ulteriori package, ove necessario

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class GestioneTrattoriGuidaAutonoma {
    
    //Attributi
    private final Map<Integer, Trattore> elenco;
    
    //Costruttore
    public GestioneTrattoriGuidaAutonoma() {
        elenco = new HashMap<>();
    }
    
    //Metodi
    
    public void aggiungiTrattore(Trattore t) {
        
        // Completare
        elenco.put(t.getIdTelaio(), t);
        
    }
    
    public void rimuoviTrattore(Integer key){
        
        // Completare
        elenco.remove(key);
    }
    
    public Trattore ricercaTrattore(Integer key){
        
        return elenco.get(key);
         
    }
    
    public void esportaInventarioTrattori(String nomefile) {

        // Completare
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomefile)))) {
            for (Trattore t : elenco.values()) {
                int attributoSpecifico = 0;
                if (t.getClass() == Trattore.class) {
                    attributoSpecifico = -1;
                } else if (t.getClass() == Irrigatore.class) {
                    Irrigatore ir = (Irrigatore) t;
                    attributoSpecifico = ir.getNumeroTestine();
                } else if (t.getClass() == Imballatrice.class) {
                    Imballatrice im = (Imballatrice) t;
                    attributoSpecifico = im.getNumeroRulli();
                }
                pw.println(t.getClass().getSimpleName()+";"+t.getIdTelaio()+";"+t.getModello()+";"+t.getPeso()+";"+t.getAnno()+";"+attributoSpecifico);
            }
        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
        
    }
    
    
    public GestioneTrattoriGuidaAutonoma importaInventarioTrattori(String nomefile) {
        GestioneTrattoriGuidaAutonoma gtga = new GestioneTrattoriGuidaAutonoma();
        
        try (Scanner s = new Scanner(new BufferedReader(new FileReader(nomefile)))) {
            s.useLocale(Locale.US);
            s.useDelimiter(";|\\n");
            String tipologiaTrattore;
            int id;
            String modello;
            int peso;
            int anno;
            while(s.hasNext()) {
                tipologiaTrattore = s.next();
                id = s.nextInt();
                modello = s.next();
                peso = s.nextInt();
                anno = s.nextInt();
                

                if (tipologiaTrattore.equals(Irrigatore.class.getSimpleName())) {
                    int numTestine = s.nextInt();
                    Irrigatore ir = new Irrigatore(id, modello, peso, anno, numTestine);
                    gtga.aggiungiTrattore(ir);
                } else if (tipologiaTrattore.equals(Imballatrice.class.getSimpleName())) {
                    int numRulli = s.nextInt();
                    Imballatrice im = new Imballatrice(id, modello, peso, anno, numRulli);
                    gtga.aggiungiTrattore(im);
                }
                if (tipologiaTrattore.equals(Trattore.class.getSimpleName())) {
                    Trattore t = new Trattore(id, modello, peso, anno);
                    gtga.aggiungiTrattore(t);
                }
            }

        } catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage());
            return null;
        } catch (RuntimeException ex) {
        }
        
        return gtga;
        
    }

    
    // Override dei metodi
    @Override
    public String toString(){
        
        // Completare
        StringBuilder sb = new StringBuilder();
        for (Trattore t : elenco.values()) {
            sb.append(t.toString() + "\n");
        }
        return sb.toString();
        
    }
    
}
