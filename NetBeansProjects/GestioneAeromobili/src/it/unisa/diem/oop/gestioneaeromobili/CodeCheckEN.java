/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.gestioneaeromobili;

/**
 *
 * @author antagoni
 */
public class CodeCheckEN implements CodeChecker {

    @Override
    public boolean check(String codice) {
        if (codice.matches("EN[0-9]{2}[a-zA-Z]{2}")) {
            return true;
        } else {
            return false;
        }
    }

}
