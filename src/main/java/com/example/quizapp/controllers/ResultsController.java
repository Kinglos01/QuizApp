package com.example.quizapp.controllers;

import com.example.quizapp.services.SceneManager;
import com.example.quizapp.services.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ResultsController {

    @FXML
    private Label ResultsScoreLabel;

    @FXML
    private Label ResultsTimeLabel;

    @FXML
    private Button ResultsMenuBut;

    @FXML
    public void initialize() {
        int score = SessionManager.getLastQuizScore();
        int total = SessionManager.getLastQuizTotal();
        long time = SessionManager.getLastQuizTime();

        ResultsScoreLabel.setText(score + " / " + total);

        // Format time nicely: mm:ss
        long seconds = time / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        ResultsTimeLabel.setText(String.format("%02d:%02d", minutes, seconds));
    }

    @FXML
    public void ResultsMenuButPressed(ActionEvent event) {
    SceneManager.switchTo("mainMenu.fxml");
    }

}
