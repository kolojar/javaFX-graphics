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
        Scene scene = new Scene(window.build(), 1000, 700);
        scene.getStylesheets().add(App.class.getResource("style.css").toExternalForm());
        stage.setScene(scene);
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
