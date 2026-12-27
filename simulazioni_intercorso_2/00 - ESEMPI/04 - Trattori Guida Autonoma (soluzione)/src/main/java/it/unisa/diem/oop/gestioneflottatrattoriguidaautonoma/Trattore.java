/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestioneflottatrattoriguidaautonoma;

import java.util.Objects;

/**
 *
 * @author leonardorundo
 */
public class Trattore {
    
    // Attributi
    private final int idTelaio;
    private final String modello;
    private final int peso;
    private final int annoImmatricolazione;
    

    // Costruttore
    
    public Trattore(int idTelaio, String modello, int peso, int annoImmatricolazione) {
        this.idTelaio = idTelaio;
        this.modello = modello;
        this.annoImmatricolazione = annoImmatricolazione;
        
        if (peso > 0)
            this.peso = peso;
        else {
            this.peso = 0;
            throw new IllegalArgumentException("Il peso del trattore deve essere maggiore di 0 kg!");
        }
        
    }

    // Getter
    
    public int getIdTelaio(){
        return idTelaio;
    }
    
    public String getModello() {
        return modello;
    }

    public int getPeso() {
        return peso;
    }
    
    public int getAnnoImmatricolazione(){
        return annoImmatricolazione;
    }
    
    // Comportamenti
    
    public void eseguiAzione() {
        System.out.println("Trattore ID: " + this.idTelaio);
        System.out.println("  + in azione...");
    }

    
    // Override dei metodi
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (! (obj instanceof Trattore)) {
            return false;
        }
        final Trattore other = (Trattore) obj;
        if (this.idTelaio != other.idTelaio) {
            return false;
        }
        return true;
        
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.idTelaio);
        return hash;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ID Telaio: ");
        stringBuffer.append(getIdTelaio());
        stringBuffer.append("\n - Modello = ");
        stringBuffer.append(getModello());
        stringBuffer.append("\n - Peso (kg) = ");
        stringBuffer.append(getPeso());
        stringBuffer.append("\n - Anno Immatricolazione = ");
        stringBuffer.append(getAnnoImmatricolazione());
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }
    
}
