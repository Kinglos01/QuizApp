package com.example.quizapp.database;


import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.*;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoClients;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;

public class MongoManager {

    private static MongoClient client;

    public static MongoDatabase getDatabase() {
        if (client == null) {
            ConnectionString cs = new ConnectionString(
                    "mongodb+srv://Kinglos:Killjoy2480@quizcluster.4belbc4.mongodb.net/?appName=QuizCluster"
            );

            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(cs)
                    .serverApi(ServerApi.builder().version(ServerApiVersion.V1).build())
                    .build();

            client = MongoClients.create(settings);
        }

        return client.getDatabase("quiz-app-db");
    }
}
