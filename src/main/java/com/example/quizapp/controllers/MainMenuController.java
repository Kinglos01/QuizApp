package com.example.quizapp.controllers;

import com.example.quizapp.services.SceneManager;
import com.example.quizapp.database.MongoDBConnection;
import com.example.quizapp.services.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

public class MainMenuController {
    @FXML
    private Button startBut;

    @FXML
    private Button ViewProfBut;

    @FXML
    private Button LogoutBut;

    @FXML
    public void StartButPressed(ActionEvent event) {
    SceneManager.switchTo("quiz.fxml");
    }

    @FXML
    public void ViewProfButPressed(ActionEvent event) {
    SceneManager.switchTo("profile.fxml");
    }

    @FXML
    public void LogoutButPressed(ActionEvent event) {
        boolean confirmed = showConfirmation("Logout", "Are you sure you want to logout?");
        if(confirmed) {
            MongoDBConnection.closeConnection();
            SessionManager.clear();
            SceneManager.switchTo("login.fxml");
        }
    }

    private boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().filter(response -> response.getText().equals("OK")).isPresent();
    }


}