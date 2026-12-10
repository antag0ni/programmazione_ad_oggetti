/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NoThreadSafe;
        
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
    
    public boolean isEmpty() {
        return buffer.size() == 0;
    }
    
    public boolean isFull() {
        return buffer.size() == size;
    }
    
    public void add(E el) {
        buffer.add(el);
    }
    
    public E remove() {
        return buffer.remove();
    }
    
}
