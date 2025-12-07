package com.example.quizapp.database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnection {

    private static final String CONNECTION_STRING = "mongodb+srv://Kinglos:Killjoy2480@quizcluster.4belbc4.mongodb.net/?appName=QuizCluster";
    private static final String DATABASE_NAME = "quizapp";
    private static MongoDatabase database;
    private static MongoClient client;

    public static MongoDatabase getDatabase() {
        if (database == null) {
            MongoClient client = MongoClients.create(CONNECTION_STRING);
            database = client.getDatabase(DATABASE_NAME);
        }
        return database;
    }

    public static void closeConnection() {
        if (client != null) {
            client.close();
            client = null;
            database = null;
            System.out.println("MongoDB connection closed.");
        }
}

}

