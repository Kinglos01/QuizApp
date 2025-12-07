package com.example.quizapp;
//connection url mongodb+srv://Kinglos:Killjoy2480@quizcluster.4belbc4.mongodb.net/?appName=QuizCluster
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
        SceneManager.setStage(primaryStage);
        SceneManager.switchTo("login.fxml");
        primaryStage.setTitle("Quizer");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}