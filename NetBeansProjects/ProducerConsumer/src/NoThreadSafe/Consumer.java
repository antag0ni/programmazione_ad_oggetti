/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NoThreadSafe;

/**
 *
 * @author Gionatan
 */
public class Consumer implements Runnable {
    private  Buffer<String> buffer;
    private int periodo;
    
    public  Consumer(Buffer<String> buffer, int periodo) {
        this.buffer = buffer;
        this.periodo = periodo;
    } 

    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(periodo);
                 
                synchronized (buffer) {
                    while (buffer.isEmpty()) {
                        buffer.wait();
                    }
                    String msg = buffer.remove();
                    System.out.println("Il thread " + Thread.currentThread().getName() + " ha letto il msg: " + msg);
                    
                    buffer.notifyAll();
                }
            } catch(InterruptedException ex) {
                return;
            }
        }
    }
}
