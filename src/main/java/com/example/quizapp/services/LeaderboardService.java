package com.example.quizapp.services;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.FindIterable;
import com.mongodb.client.model.Sorts;

import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardService {

    private MongoCollection<Document> usersCollection;

    public LeaderboardService(MongoDatabase db) {
        usersCollection = db.getCollection("users");
    }

    public List<Document> getTop5Users() {
        List<Document> topUsers = new ArrayList<>();
        FindIterable<Document> iterable = usersCollection
                .find()
                .sort(Sorts.descending("averageScore"))
                .limit(5);

        for (Document doc : iterable) {
            topUsers.add(doc);
        }

        return topUsers;
    }
}
