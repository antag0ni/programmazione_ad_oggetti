/* IMPORT DA COMPLETARE*/

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;
import java.util.TreeSet;

public class Libretto {
    // completare
    private final Set<EsameSuperato> libretto;
    
    public Libretto() {
    // completare
        libretto = new TreeSet<>();
    }
    
    public void aggiungi (EsameSuperato e) {
    // completare
        libretto.add(e);
    }
    
    @Override
    public String toString() {
    // completare
        StringBuilder sb = new StringBuilder();
        for (EsameSuperato e : libretto) {
            sb.append(e.toString());
        }
        return sb.toString();
    }
    
    public void salvaCSV(String nomefile) {
    // completare
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomefile)))) {
            for (EsameSuperato e : libretto)
                pw.println(e.getMatricola()+";"+e.getData()+";"+e.getNome()+";"+e.getVoto());
        } catch (IOException ex)  {
            System.err.println(ex.getMessage());
        }
        
    }
}