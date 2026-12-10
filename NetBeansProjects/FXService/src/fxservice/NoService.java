/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fxservice;

import javafx.application.Platform;
import javafx.scene.control.Label;

/**
 *
 * @author Gionatan
 */
public class NoService implements Runnable {
    private Label display;
    
    public NoService (Label display) {
        this.display = display;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                return;
            }
            String msg = "Info " + i;
            Platform.runLater(() -> display.setText(msg));
            
        }
    }
}
