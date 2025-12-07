package com.example.quizapp.controllers;

import com.example.quizapp.services.SceneManager;
import com.example.quizapp.services.AuthService;
import com.example.quizapp.services.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField LoginUsernameText;

    @FXML
    private TextField LoginPasswordText;

    @FXML
    private Button LoginSignInBut;

    @FXML
    private Button LoginSignUpBut;

    @FXML
    private Label LoginAlertLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void LoginSignInButPressed(ActionEvent event) {
        String username = LoginUsernameText.getText();
        String password = LoginPasswordText.getText();

        AuthService authService = new AuthService();

        if (authService.signIn(username, password)) {
            // Set the current user in SessionManager
            SessionManager.setCurrentUser(username);

            // Go to main menu
            SceneManager.switchTo("mainMenu.fxml");
        } else {
            LoginAlertLabel.setText("Invalid username or password");
        }
    }

    @FXML
    public void LoginSignUpButPressed(ActionEvent event) {
        SceneManager.switchTo("signup.fxml");
    }

}
