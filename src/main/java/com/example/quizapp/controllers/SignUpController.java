package com.example.quizapp.controllers;

import com.example.quizapp.services.SceneManager;
import com.example.quizapp.services.AuthService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SignUpController {

    @FXML
    private TextField SignUpUsernameText;

    @FXML
    private TextField SignUpPasswordText;

    @FXML
    private TextField SignUpCPasswordText;

    @FXML
    private Button SignUpBut;

    @FXML
    private Button SignUpBackBut;

    @FXML
    private Label SignUpAlertLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void SignUpPressed(ActionEvent event) {
    String username = SignUpUsernameText.getText();
    String password = SignUpPasswordText.getText();
    String cPassword = SignUpCPasswordText.getText();

    if(!password.equals(cPassword)) {
        SignUpAlertLabel.setText("Passwords do not match");
        SignUpAlertLabel.setVisible(true);
        return;
    }

    boolean success = authService.signUp(username, password);

    if(success) {
        SignUpAlertLabel.setText("Sign up successful! Please Login!");
        SignUpAlertLabel.setVisible(true);
    }else {
        SignUpAlertLabel.setText("Username Already Exists");
    }

    }

    @FXML
    public void SignUpBackButPressed(ActionEvent event) {
        SceneManager.switchTo("login.fxml");
    }
}
