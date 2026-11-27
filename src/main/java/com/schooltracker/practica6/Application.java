package com.schooltracker.practica6;

import com.schooltracker.practica6.Model.MainModel;
import com.schooltracker.practica6.View.MainView;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        MainView view = new MainView();
        MainModel model = new MainModel();
        Controller controller = new Controller(model, view);
        Scene scene = new Scene(view, 720, 480);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
