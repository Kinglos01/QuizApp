package com.example.quizapp.models;

import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private String passwordHash;
    private List<Integer> quizScores;

    public User(String username, String passwordHash) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.quizScores = new ArrayList<>();
    }

    public void addScore(int score) {
        quizScores.add(score);
    }

    public Document toDocument() {
        return new Document("username", username)
                .append("password", passwordHash)
                .append("stats", new Document("attempts", 0).append("averageScore", 0));
    }

    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public List<Integer> getQuizScores() { return quizScores; }
}
