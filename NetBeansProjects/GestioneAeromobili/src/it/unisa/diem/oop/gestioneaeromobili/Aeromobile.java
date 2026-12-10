/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestioneaeromobili;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author antagoni
 */
public abstract class Aeromobile  implements Cloneable {
    private final String codice;
    private static int contatore = 0;
    private final int numeroSequenziale;
    
    public Aeromobile(String codice) {
        this.codice = codice;
        this.numeroSequenziale = ++contatore;
    }

    public String getCodice() {
        return codice;
    }

    public int getNumeroSequenziale() {
        return numeroSequenziale;
    }
    
    @Override 
    public Aeromobile clone() {
        Aeromobile copia = null;
        try {
            copia = (Aeromobile) super.clone();
        } catch (CloneNotSupportedException ex) {
            Logger.getLogger(Aeromobile.class.getName()).log(Level.SEVERE, null, ex);
        }
        return copia;
    }
    
    @Override
    public String toString() {
        return String.format("Aeromobile n. %d - Codice = %s", numeroSequenziale, codice);
    }
}

