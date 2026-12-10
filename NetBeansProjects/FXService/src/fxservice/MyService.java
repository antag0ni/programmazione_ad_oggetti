/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fxservice;

import javafx.concurrent.Service;
import javafx.concurrent.Task;

/**
 *
 * @author Gionatan
 */
public class MyService extends Service<String> {

    @Override
    protected Task<String> createTask() {
        return new Task<String>() {
            @Override
            protected String call() throws Exception {
                String msg = null;
                for (int i = 0; i < 11; i++) {
                    Thread.sleep(1000);
                    msg = "Info " + i;
                    this.updateMessage("Caricamento in corso...");
                    updateValue(msg);
                    this.updateProgress(i, 10);
                }
                this.updateMessage("Caricamento terminato.");
                return msg;
            }
        };
    }

}
