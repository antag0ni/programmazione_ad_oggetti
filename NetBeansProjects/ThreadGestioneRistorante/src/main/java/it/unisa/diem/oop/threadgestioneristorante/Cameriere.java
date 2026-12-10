/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.threadgestioneristorante;

import java.util.Random;

/**
 *
 * @author leonardorundo
 */
public class Cameriere implements Runnable {
    
    private final String nome;
    private final Comande comande;
    private final Random random;

    public Cameriere(String nome, Comande comande) {
        this.nome = nome;
        this.comande = comande;
        this.random = new Random(12);
    }

    @Override
    public void run() {
        Menu menu = new Menu();
        while (!Thread.currentThread().isInterrupted()) {
            int tavolo = 1 + random.nextInt(4);
            int quantita = 1 + random.nextInt(3);
            String piatto = menu.getPiatto();
            try {
                Thread.sleep(5000 + random.nextInt(5000));
            } catch (InterruptedException ex) {
                System.err.println("Interrupted while sleeping!");
            }
            Ordinazione ordinazione = new Ordinazione(piatto, tavolo, quantita);
            comande.aggiungiOrdinazione(ordinazione);
            System.out.println("Ordinazione presa da " + nome + ": " + ordinazione);
        }
    }
    
}
