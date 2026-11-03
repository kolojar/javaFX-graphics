package cz.editor;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Grafický editor");
        stage.setScene(new Scene(new StackPane(), 1000, 700));
        stage.show();
    }
}
