module com.example.quizapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.quizapp to javafx.fxml;
    exports com.example.quizapp;
}