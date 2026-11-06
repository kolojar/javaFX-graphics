package cz.editor;

import cz.editor.ui.MainWindow;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Grafický editor");
        stage.setScene(new Scene(new MainWindow(stage).build(), 1000, 700));
        stage.setMinWidth(600);
        stage.setMinHeight(450);
        stage.show();
    }
}
