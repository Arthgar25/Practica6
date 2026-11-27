package com.schooltracker.practica6;

import com.schooltracker.practica6.View.MainView;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        MainView view = new MainView();
        Scene scene = new Scene(view, 720, 480);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
