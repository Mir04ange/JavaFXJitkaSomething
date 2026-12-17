package com.example.demo2;

import javafx.scene.control.Alert;

public class TextService {

    public void upozorneni(String text) {
        new Alert(Alert.AlertType.WARNING, text).showAndWait();
    }

    public void informace(String text) {
        new Alert(Alert.AlertType.INFORMATION, text).showAndWait();
    }
}

