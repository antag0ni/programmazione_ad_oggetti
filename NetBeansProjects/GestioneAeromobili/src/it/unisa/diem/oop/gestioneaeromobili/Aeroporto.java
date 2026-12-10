/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestioneaeromobili;

import java.io.Serializable;
import java.io.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author antagoni
 */
public class Aeroporto implements Serializable {
    private final Map<String, Aeromobile> aeromobili;
    private final CodeChecker checker;
    
    public Aeroporto(CodeChecker checker) {
        this.aeromobili = new LinkedHashMap<>();
        this.checker = checker;
    }
    
    public boolean inserisci(Aeromobile a) {
        if (checker == null || checker.check(a.getCodice())) {
            aeromobili.put(a.getCodice(), a);
            return true;
        }
        
        return false;
        
    }
    
    public Aeromobile cerca (String codice) {
        Aeromobile trovato = aeromobili.get(codice);
        
        if (trovato == null) {
            return null;
        }
        
        //SHALLOW COPY
        return trovato.clone();
    }
    
    public Aeromobile rimuovi(String codice) {
        return aeromobili.remove(codice);
    }
    
    public int elementi() {
        
        return aeromobili.size();
    }
    
    public void salvaOBJ(String nomefile) {
        try(ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(nomefile)))) {
            oos.writeObject(this);
        } catch (IOException ex) {
            Logger.getLogger(Aeroporto.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static Aeroporto leggiOBJ(String nomefile) {
        Aeroporto a = null;
        try(ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(nomefile)))) {
            a = (Aeroporto) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(Aeroporto.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Aeroporto.class.getName()).log(Level.SEVERE, null, ex);
        }
        return a;
    }
    
    @Override 
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Aeromobile a : aeromobili.values()) {
            sb.append(a.toString());
        }
        return sb.toString();
    }
    
}
