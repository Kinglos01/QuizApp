module com.example.quizapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires org.mongodb.driver.core;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.bson;
    requires jbcrypt;
    requires com.google.gson;

    opens com.example.quizapp to javafx.fxml;
    opens com.example.quizapp.models to com.google.gson;
    exports com.example.quizapp;
    exports com.example.quizapp.database;
    opens com.example.quizapp.database to javafx.fxml;
    exports com.example.quizapp.controllers;
    opens com.example.quizapp.controllers to javafx.fxml;
    exports com.example.quizapp.services;
    opens com.example.quizapp.services to javafx.fxml;
    exports com.example.quizapp.models;
}