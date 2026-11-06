package cz.editor.ui;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TitledPane;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/** Main window: menu on top, image in the middle, controls on the right. */
public class MainWindow {

    private final Stage stage;
    private final ImagePane imagePane = new ImagePane();
    private final TextArea log = new TextArea();
    private final VBox sidePanel = new VBox(8);

    public MainWindow(Stage stage) {
        this.stage = stage;
    }

    public Parent build() {
        log.setEditable(false);
        log.setPrefRowCount(6);
        log.setWrapText(true);

        sidePanel.setPadding(new Insets(8));
        sidePanel.getChildren().addAll(
                section("Stav", log));

        ScrollPane scroll = new ScrollPane(sidePanel);
        scroll.setFitToWidth(true);
        scroll.setPrefWidth(280);
        scroll.setMinWidth(280);

        BorderPane root = new BorderPane(imagePane);
        root.setTop(createMenu());
        root.setRight(scroll);
        return root;
    }

    private MenuBar createMenu() {
        Menu file = new Menu("Soubor");
        file.getItems().addAll(
                item("Konec", "Shortcut+Q", Platform::exit));
        return new MenuBar(file);
    }

    private static MenuItem item(String text, String shortcut, Runnable action) {
        MenuItem item = new MenuItem(text);
        if (shortcut != null) {
            item.setAccelerator(KeyCombination.keyCombination(shortcut));
        }
        item.setOnAction(e -> action.run());
        return item;
    }

    private static Button button(String text, Runnable action) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setOnAction(e -> action.run());
        return button;
    }

    private static TitledPane section(String title, javafx.scene.Node content) {
        TitledPane pane = new TitledPane(title, content);
        pane.setCollapsible(false);
        return pane;
    }

    private void log(String message) {
        log.appendText(message + System.lineSeparator());
    }
}
