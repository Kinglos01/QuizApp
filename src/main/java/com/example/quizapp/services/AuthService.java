package com.example.quizapp.services;

import com.example.quizapp.database.MongoDBConnection;
import com.example.quizapp.models.User;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.mindrot.jbcrypt.BCrypt;
import com.mongodb.client.model.Updates;

import java.util.ArrayList;
import java.util.List;

public class AuthService {

    private final MongoCollection<Document> usersCollection;

    public AuthService() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        usersCollection = db.getCollection("users");
    }

    public boolean usernameExists(String username) {
        Document user = usersCollection.find(new Document("username", username)).first();
        return user != null;
    }

    public boolean signUp(String username, String password) {
        if (usernameExists(username)) {
            return false;
        }
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        User user = new User(username, hashed);
        usersCollection.insertOne(user.toDocument());
        return true;
    }

    public boolean signIn(String username, String password) {
        Document user = usersCollection.find(new Document("username", username)).first();
        if (user == null) return false;
        String storedHash = user.getString("password");
        return BCrypt.checkpw(password, storedHash);
    }

    public void addScore(String username, int score) {
        usersCollection.updateOne(
                new Document("username", username),
                Updates.push("quizScores", score)
        );
    }

    public Document getStats(String username) {
        Document user = usersCollection
                .find(new Document("username", username))
                .projection(new Document("quizScores", 1))
                .first();

        if (user == null) {
            return new Document("attempts", 0).append("average", 0.0);
        }

        var scores = user.getList("quizScores", Integer.class);

        if (scores == null || scores.isEmpty()) {
            return new Document("attempts", 0).append("average", 0.0);
        }

        int attempts = scores.size();
        int sum = scores.stream().mapToInt(i -> i).sum();
        double avg = (double) sum / attempts;

        return new Document("attempts", attempts)
                .append("average", avg);
    }

    public List<Document> getAllUsers() {
        // Create a list to hold all user documents
        List<Document> allUsers = new ArrayList<>();

        // Fetch all documents from the users collection
        usersCollection.find().into(allUsers);

        // Return the list
        return allUsers;
    }

}
