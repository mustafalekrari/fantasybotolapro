package com.example.fantasy;

import com.example.fantasy.util.DataInitializer;
import com.example.fantasy.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DataInitializer.initializeData();
        SceneManager.setPrimaryStage(stage);
        SceneManager.showLoginScene();
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
