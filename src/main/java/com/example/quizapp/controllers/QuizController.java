package com.example.quizapp.controllers;

import com.example.quizapp.models.Question;
import com.example.quizapp.services.AuthService;
import com.example.quizapp.services.SceneManager;
import com.example.quizapp.services.SessionManager;
import com.example.quizapp.services.TriviaService;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.List;

public class QuizController {

    @FXML
    private Label QuizQuestionNumLabel, QuizQuestionLabel, QuizFeedbackLabel;
    @FXML
    private Button QuizABut, QuizBBut, QuizCBut, QuizDBut, QuizSubmitBut;

    private List<Question> questions;
    private int currentIndex = 0;
    private String selectedAnswer = null;
    private int score = 0;
    long quizStartTime;


    @FXML
    public void initialize() {
        QuizSubmitBut.setDisable(true);
        quizStartTime = System.currentTimeMillis();
        loadQuestions();
    }

    private void loadQuestions() {
        new Thread(() -> {
            try {
                questions = TriviaService.fetchQuestions();
                Platform.runLater(this::showQuestion);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void showQuestion() {
        if (currentIndex >= questions.size()) {
            // All questions done
            SceneManager.switchTo("results.fxml");
            return;
        }

        Question q = questions.get(currentIndex);
        QuizQuestionNumLabel.setText((currentIndex + 1) + ". ");
        QuizQuestionLabel.setText(q.getQuestion());

        List<String> opts = q.getOptions();
        QuizABut.setText(opts.get(0));
        QuizBBut.setText(opts.get(1));
        QuizCBut.setText(opts.get(2));
        QuizDBut.setText(opts.get(3));

        selectedAnswer = null;
        QuizSubmitBut.setDisable(true);
    }

    @FXML
    private void QuizAButPressed(ActionEvent event) {
        selectAnswer(QuizABut.getText());
    }

    @FXML
    private void QuizBButPressed(ActionEvent event) {
        selectAnswer(QuizBBut.getText());
    }

    @FXML
    private void QuizCButPressed(ActionEvent event) {
        selectAnswer(QuizCBut.getText());
    }

    @FXML
    private void QuizDButPressed(ActionEvent event) {
        selectAnswer(QuizDBut.getText());
    }

    private void selectAnswer(String answer) {
        selectedAnswer = answer;
        QuizSubmitBut.setDisable(false);
    }

    @FXML
    private void QuizSubmitButPressed(ActionEvent event) {
        Question q = questions.get(currentIndex);

        if (selectedAnswer != null) {
            boolean correct = selectedAnswer.equals(q.getCorrectAnswer());
            if (correct) {
                score++;
                QuizFeedbackLabel.setText("Correct!");
                QuizFeedbackLabel.setStyle("-fx-text-fill: #01ff01;");
            } else {
                QuizFeedbackLabel.setText("Wrong! Correct answer: " + q.getCorrectAnswer());
                QuizFeedbackLabel.setStyle("-fx-text-fill: #ff0202;");
            }

            // Disable submit button temporarily
            QuizSubmitBut.setDisable(true);

            // Move to next question after short delay
            new Thread(() -> {
                try {
                    Thread.sleep(2000); // 1 second
                } catch (InterruptedException ignored) {}
                Platform.runLater(() -> {
                    currentIndex++;
                    if (currentIndex < questions.size()) {
                        showQuestion();
                    } else {
                        long timeTaken = System.currentTimeMillis() - quizStartTime;
                        SessionManager.setLastQuizResult(score, questions.size(), timeTaken);

                        String username = SessionManager.getCurrentUser();
                        if (username != null) {
                            AuthService authService = new AuthService();

                            int percentage = (int) (((double) score / questions.size()) * 100.0);

                            authService.addScore(username, percentage);
                        }

                        SceneManager.switchTo("results.fxml");
                    }
                });
            }).start();
        }
    }
}
