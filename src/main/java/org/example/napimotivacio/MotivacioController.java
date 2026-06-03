package org.example.napimotivacio;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MotivacioController {
    @FXML
    public Label quoteLabel;

    public void generateQuote() {
        try {
            Idezet quote = MotivacioService.getRandomTranslatedQuote();
            quoteLabel.setText(quote.getQuote() + "\n\n" + quote.getAuthor());
        } catch (RuntimeException re) {
            System.err.println(re.getMessage());
        }
    }
}