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
public class Aliante extends Aeromobile{
    
    private final double efficienza;
    
    public Aliante(String codice, double efficienza) {
        super(codice);
        this.efficienza = efficienza;
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" - Tipo = Aliante - Efficienza = %.2f%n", efficienza);
    }
    
}
