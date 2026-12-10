/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.parseringv;

/**
 *
 * @author leonardorundo
 */
import java.util.Comparator;

/**
 *
 * @author lucagreco
 */
public class MagnitudeComparator implements Comparator<EQEvent> {

    @Override
    public int compare(EQEvent o1, EQEvent o2) {
       
        return Double.compare(o1.getMagnitude(), o2.getMagnitude());
        
    }
    
    
    
}
