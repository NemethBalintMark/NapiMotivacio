package org.example.napimotivacio;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MotivacioController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}