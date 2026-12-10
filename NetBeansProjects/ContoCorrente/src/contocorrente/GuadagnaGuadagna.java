/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package contocorrente;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Gionatan
 */
public class GuadagnaGuadagna implements Runnable {

    private ContoCorrente c;
    private int periodo;
    
    public GuadagnaGuadagna(ContoCorrente c, int periodo) {
        this.c = c;
        this.periodo = periodo;
    }
    
    @Override
    public void run() {
        Random r = new Random(23500);
        while(!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(periodo);
            } catch (InterruptedException ex) {
                return; //altrimenti il thread non risulterà interrotto
            }
            double importo = 50 * (r.nextInt(19) + 1);
            synchronized (c) {
                c.versa(importo);

                System.out.println("Il thread " + Thread.currentThread().getName() + " ha versato " + importo + ". Nuovo saldo: " + c.getSaldo());
            }
        }
    }
    
}
