package cz.editor;

import cz.editor.ui.MainWindow;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Grafický editor");
        MainWindow window = new MainWindow(stage);
        stage.setScene(new Scene(window.build(), 1000, 700));
        stage.setOnCloseRequest(event -> {
            if (!window.confirmDiscard()) {
                event.consume();
            }
        });
        stage.setMinWidth(600);
        stage.setMinHeight(450);
        stage.show();
    }
}
