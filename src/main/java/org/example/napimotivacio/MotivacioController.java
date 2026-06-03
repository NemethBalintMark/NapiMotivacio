package org.example.napimotivacio;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class MotivacioController implements Initializable {
    @FXML
    public Label quoteLabel;

    public void generateQuote() {
        quoteLabel.setText("Generálás...");
        try {
            Idezet quote = MotivacioService.getRandomTranslatedQuote();
            quoteLabel.setText('"' + quote.getQuote() + '"' + "\n\n" + quote.getAuthor());
        } catch (RuntimeException re) {
            System.err.println(re.getMessage());
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        generateQuote();
    }
}