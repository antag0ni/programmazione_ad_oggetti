/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestioneaeromobili;

/**
 *
 * @author antagoni
 */
public abstract class Aeromobile {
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
    public String toString() {
        return String.format("Aeromobile n.%d - Codice = %s%n", numeroSequenziale, codice);
    }
}

