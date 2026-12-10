/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ThreadSafe;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Gionatan
 */
public class Buffer<E> {
    private Queue<E> buffer;
    private int size;
    
    public Buffer(int size) {
        this.size = size;
        this.buffer = new LinkedList<>();
    }
    
    public synchronized boolean isEmpty() {
        return buffer.size() == 0;
    }
    
    public synchronized boolean isFull() {
        return buffer.size() == size;
    }
    
    public synchronized void add(E el) throws InterruptedException {
        
        while (isFull()) {
            wait();
        }
        
        buffer.add(el);
        
        notifyAll();
        
    }
    
    public synchronized E remove() throws InterruptedException {
        
        while (isEmpty()) {
            wait();
        }
        
        notifyAll();
        
        return buffer.remove();
        
    }
    
}
