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
public class AereoAMotore extends Aeromobile {
    
    private final int numRotori;
    
    public AereoAMotore(String codice, int numRotori) {
        super(codice);
        this.numRotori = numRotori;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" - Tipo = Aereo a motore - Numero rotori = %d%n", numRotori);
    }
}
