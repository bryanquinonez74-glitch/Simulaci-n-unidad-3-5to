package com.brayansystem.vadejer1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class VAD1Application extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(VAD1Application.class.getResource("VAD-Ejer1-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Variables Aleatorias Discretas - Lanzamiento de Dado");
        stage.setScene(scene);
        stage.show();
    }
}
