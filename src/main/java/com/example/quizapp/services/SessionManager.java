package com.example.quizapp.services;

public class SessionManager {
    private static String currentUsername;
    private static int lastQuizScore;
    private static int lastQuizTotal;
    private static long lastQuizTime;

    public static void setCurrentUser(String username) {
        currentUsername = username;
    }

    public static String getCurrentUser() {
        return currentUsername;
    }

    public static void clear() {
        currentUsername = null;
    }
    public static void setLastQuizResult(int score, int total, long time) {
        lastQuizScore = score;
        lastQuizTotal = total;
        lastQuizTime = time;
    }

    public static int getLastQuizScore() { return lastQuizScore; }
    public static int getLastQuizTotal() { return lastQuizTotal; }
    public static long getLastQuizTime() { return lastQuizTime; }
}
