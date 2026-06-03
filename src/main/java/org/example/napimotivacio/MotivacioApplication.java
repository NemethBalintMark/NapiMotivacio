package org.example.napimotivacio;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Random;

public class MotivacioApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MotivacioApplication.class.getResource("motivacio-view.fxml"));
        Parent root = fxmlLoader.load();

        if (root instanceof AnchorPane) {
            AnchorPane pane = (AnchorPane) root;
            if (!pane.getChildren().isEmpty() && pane.getChildren().get(0) instanceof ImageView) {
                ImageView backgroundImageView = (ImageView) pane.getChildren().get(0);

                String[] images = {
                        "/org/example/napimotivacio/kep1.png",
                        "/org/example/napimotivacio/kep2.png",
                        "/org/example/napimotivacio/kep3.png"
                };

                Random random = new Random();
                int randomIndex = random.nextInt(images.length);

                String imagePath = getClass().getResource(images[randomIndex]).toExternalForm();
                backgroundImageView.setImage(new Image(imagePath));
                backgroundImageView.fitWidthProperty().bind(pane.widthProperty());
                backgroundImageView.fitHeightProperty().bind(pane.heightProperty());
            }
        }

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Napi motiváció");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}