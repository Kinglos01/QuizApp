package com.example.quizapp.controllers;

import com.example.quizapp.services.AuthService;
import com.example.quizapp.services.SceneManager;
import com.example.quizapp.services.SessionManager;
import com.example.quizapp.models.User; // make sure to import your User class
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class ProfileController {

    @FXML
    private Label ProfileAverageScoreLabel;

    @FXML
    private Label ProfileAttemptCountLabel;

    @FXML
    private Button ProfileBackBut;

    @FXML
    private TableColumn<User, String> tableUser;

    @FXML
    private TableColumn<User, Double> tableAverage;

    @FXML
    private TableColumn<User, Integer> tableAttempts;

    @FXML
    private TableView<User> LeaderBoard;

    private final AuthService authService = new AuthService();

    /**
     * This method is automatically called by JavaFX after the FXML is loaded.
     * Use it to set up your TableView and display the leaderboard.
     */
    @FXML
    public void initialize() {

        // Bind TableView columns to User properties
        tableUser.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsername()));

        tableAverage.setCellValueFactory(cellData -> {
            List<Integer> scores = cellData.getValue().getQuizScores();
            double avg = scores.isEmpty() ? 0 : scores.stream().mapToInt(Integer::intValue).average().orElse(0);
            return new SimpleDoubleProperty(avg).asObject();
        });

        tableAttempts.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getQuizScores().size()).asObject()
        );

        // Load Top 5 users and display
        List<User> topUsers = getTop5Users();
        LeaderBoard.setItems(FXCollections.observableArrayList(topUsers));

        // Existing profile labels for current user
        String username = SessionManager.getCurrentUser();
        if (username == null) {
            ProfileAttemptCountLabel.setText("0");
            ProfileAverageScoreLabel.setText("0%");
            return;
        }
        Document stats = authService.getStats(username);
        int attempts = stats.getInteger("attempts", 0);
        double average = stats.getDouble("average") != null ? stats.getDouble("average") : 0.0;
        ProfileAttemptCountLabel.setText(String.valueOf(attempts));
        ProfileAverageScoreLabel.setText(String.format("%.2f%%", average));
    }

    @FXML
    public void ProfileBackButPressed() {
        SceneManager.switchTo("mainMenu.fxml");
    }

    // Example method to fetch top 5 users from MongoDB
    private List<User> getTop5Users() {
        List<User> users = new ArrayList<>();
        List<Document> docs = authService.getAllUsers();

        for (Document doc : docs) {
            String username = doc.getString("username");
            List<Integer> scores = (List<Integer>) doc.get("quizScores");
            if (scores == null) scores = new ArrayList<>();
            User user = new User(username, "");
            user.getQuizScores().addAll(scores);
            users.add(user);
        }

        // Sort by average descending
        users.sort((u1, u2) -> {
            double avg1 = u1.getQuizScores().isEmpty() ? 0 : u1.getQuizScores().stream().mapToInt(i -> i).average().orElse(0);
            double avg2 = u2.getQuizScores().isEmpty() ? 0 : u2.getQuizScores().stream().mapToInt(i -> i).average().orElse(0);
            return Double.compare(avg2, avg1);
        });

        return users.size() > 5 ? users.subList(0, 5) : users;
    }
}
