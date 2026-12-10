/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.threadgestioneristorante;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author leonardorundo
 */
public class Comande {
    
    private final Queue<Ordinazione> ordinazioni;
    private final String fileName;

    public Comande(String fileName, boolean leggiBackup) throws IOException {
        Queue<Ordinazione> queue = null;
        if (leggiBackup) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(new FileInputStream(fileName)))) {
                queue = (Queue<Ordinazione>) objectInputStream.readObject();
            } catch (ClassNotFoundException ex) {
                System.err.println(ex.getMessage());
            }
            this.ordinazioni = queue;
        } else {
            this.ordinazioni = new LinkedList<>();
        }
        this.fileName = fileName;
    }

    public synchronized void aggiungiOrdinazione(Ordinazione ordinazione) {
        ordinazioni.add(ordinazione);
        notifyAll();
    }

    public synchronized Ordinazione consegnaOrdinazione() {
        while (ordinazioni.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException ex) {
                System.err.println("Interrupted while waiting!");
            }
        }
        notifyAll();
        return ordinazioni.remove();
    }

    public synchronized void salvaOrdinazioni() throws IOException {
        while (ordinazioni.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException ex) {
                System.err.println("Interrupted while waiting!");
            }
        }
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(fileName)))) {
            objectOutputStream.writeObject(ordinazioni);
        }
    }
    
}
