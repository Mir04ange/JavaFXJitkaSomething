package com.example.demo2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("app.fxml")
        );

        stage.setTitle("Seznam nejhorších dárků");
        stage.setScene(new Scene(loader.load(), 800, 550));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
