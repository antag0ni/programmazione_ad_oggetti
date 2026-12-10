/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NoThreadSafe;

import java.util.Random;

/**
 *
 * @author Gionatan
 */
public class Producer implements Runnable {
    private  Buffer<String> buffer;
    private int periodo;
    
    public  Producer(Buffer<String> buffer, int periodo) {
        this.buffer = buffer;
        this.periodo = periodo;
    } 

    @Override
    public void run() {
        Random r = new Random(12000);
        while(!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(periodo);
                String msg = "Info " + r.nextInt(100);
                synchronized (buffer) {
                    while (buffer.isFull()) {
                        buffer.wait();
                    }
                    
                    buffer.add(msg);
                    System.out.println("Il thread " + Thread.currentThread().getName() + " ha prodotto il msg: " + msg);
                    
                    buffer.notifyAll();
                }
            } catch(InterruptedException ex) {
                return;
            }
        }
    }
}
