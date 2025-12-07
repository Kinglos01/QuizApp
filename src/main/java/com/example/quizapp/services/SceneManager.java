package com.example.quizapp.services;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {
    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void switchTo(String fxml) {
        try {
            Parent root = FXMLLoader.load(SceneManager.class.getResource("/com/example/quizapp/" + fxml));
            Scene scene = new Scene(root);

            // Add your global stylesheet here (make sure the file exists at /styles/app.css)
            scene.getStylesheets().add(SceneManager.class.getResource("/com/example/quizapp/styles/app.css").toExternalForm());

            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
