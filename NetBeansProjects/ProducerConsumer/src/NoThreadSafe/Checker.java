/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NoThreadSafe;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Gionatan
 */
public class Checker implements Runnable {
    private Set<Thread> threads;
    private int periodo;
    
    public Checker(int periodo) {
        this.periodo = periodo;
        this.threads = new HashSet<>();
    }

    public void add(Thread t) {
        threads.add(t);
    }

    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(periodo);
            } catch (InterruptedException ex) {
                return;
            }
        }
    }
}
