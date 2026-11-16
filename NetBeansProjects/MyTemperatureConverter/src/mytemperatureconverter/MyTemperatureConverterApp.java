package mytemperatureconverter;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MyTemperatureConverterApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        MyTemperatureConverterView view = new MyTemperatureConverterView();
        new MyTemperatureConverterController(view);

        Scene scene = new Scene(view, 300, 200);

        primaryStage.setTitle("Temperature Converter");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}