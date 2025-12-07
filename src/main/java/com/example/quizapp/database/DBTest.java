package com.example.quizapp.database;

public class DBTest {
    public static void main(String[] args) {
        var db = MongoManager.getDatabase();
        System.out.println("Connected to: " + db.getName());
    }
}
