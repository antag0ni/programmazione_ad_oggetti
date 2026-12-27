/* IMPORT DA COMPLETARE*/
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;


public class Elenco {
    
    /*CODICE DA COMPLETARE*/
    private final Map<String, Persona> elenco;

    public Elenco() {
        elenco = new HashMap<>();
    }
    
    public void aggiungi(Persona p) {
        /*CODICE DA COMPLETARE*/
        elenco.put(p.getCodiceFiscale(), p);
    }
    
    public Persona cerca(String codFiscale) {
        /*CODICE DA COMPLETARE*/
        return elenco.get(codFiscale);
    }
    
    public void stampaSuFile(String nomeFile) {
        /*CODICE DA COMPLETARE*/
        try(PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomeFile)))) {
            pw.println("NOME;CODICEFISCALE;DATADINASCITA");
            for (Persona p : elenco.values()) {
                pw.append(p.getNome());
                pw.append(";");
                pw.append(p.getCodiceFiscale());
                pw.append(";");
                pw.println(p.getDataDiNascita());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
    public void leggiCSV(String nomeFile) {
        /*CODICE DA COMPLETARE*/
        
    }


    @Override
    public String toString() {
        /*CODICE DA COMPLETARE*/
        StringBuilder sb = new StringBuilder();
        for (Persona p : elenco.values()) {
            sb.append(p.toString());
        }
        return sb.toString();
    }
    
}