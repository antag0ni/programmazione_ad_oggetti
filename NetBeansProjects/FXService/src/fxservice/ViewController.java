/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fxservice;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;

/**
 *
 * @author Gionatan
 */
public class ViewController implements Initializable {
    
    private Label label;
    @FXML
    private Button button;
    @FXML
    private Button button1;
    @FXML
    private Label display;
    @FXML
    private Label status;
    
    @FXML
    private ProgressIndicator progressInd;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void noServiceAction(ActionEvent event) {
        Thread t = new Thread(new NoService(display));
        t.start();
        
    }

    @FXML
    private void serviceAction(ActionEvent event) {
        MyService myservice = new MyService();
        myservice.start();
        display.textProperty().bind(myservice.valueProperty());
        status.textProperty().bind(myservice.messageProperty());
        progressInd.visibleProperty().bind(myservice.runningProperty());
        progressInd.progressProperty().bind(myservice.progressProperty());
        
        myservice.setOnSucceeded(e -> {
            display.textProperty().unbind();
            display.setText("Completato: " + myservice.getValue());
        });
    }
    
}
