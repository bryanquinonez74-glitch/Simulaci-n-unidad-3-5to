package com.brayansystem.mtiejer3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MTIApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MTIApplication.class.getResource("MTI-Ejer3-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Transformada Inversa - Distribución Exponencial");
        stage.setScene(scene);
        stage.show();
    }
}
