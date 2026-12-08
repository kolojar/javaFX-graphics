package cz.editor.ui;

import cz.editor.filter.Filter;
import cz.editor.filter.FilterRegistry;
import cz.editor.filter.Parameter;
import cz.editor.image.PixelImage;
import cz.editor.io.ImageFiles;
import cz.editor.model.EditorModel;
import java.io.File;
import java.io.IOException;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.control.TitledPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/** Main window: menu on top, image in the middle, controls on the right. */
public class MainWindow {

    private final Stage stage;
    private final ImagePane imagePane = new ImagePane();
    private final TextArea log = new TextArea();
    private final VBox sidePanel = new VBox(8);
    private final ListView<Filter> filterList = new ListView<>();
    private final Label parameterLabel = new Label();
    private final Slider slider = new Slider();
    private final EditorModel model = new EditorModel();
    private final RadioButton showOriginal = new RadioButton("Originál");
    private final RadioButton showEdited = new RadioButton("Upravený");
    private File file;

    public MainWindow(Stage stage) {
        this.stage = stage;
    }

    public Parent build() {
        log.setEditable(false);
        log.setPrefRowCount(6);
        log.setWrapText(true);

        filterList.getItems().setAll(FilterRegistry.all());
        filterList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Filter filter, boolean empty) {
                super.updateItem(filter, empty);
                setText(empty || filter == null ? null : filter.name());
            }
        });
        filterList.getSelectionModel().selectedItemProperty()
                .addListener((observable, old, selected) -> updateParameter(selected));
        slider.valueProperty().addListener((observable, old, value) -> updateParameterLabel());
        filterList.getSelectionModel().selectFirst();
        filterList.setPrefHeight(170);

        ToggleGroup versions = new ToggleGroup();
        showOriginal.setToggleGroup(versions);
        showEdited.setToggleGroup(versions);
        showEdited.setSelected(true);
        versions.selectedToggleProperty().addListener((observable, old, selected) -> refresh());

        sidePanel.setPadding(new Insets(8));
        sidePanel.getChildren().addAll(
                section("Soubor", new VBox(4,
                        button("Vygenerovat obrázek", this::generate),
                        button("Otevřít obrázek", this::open),
                        button("Uložit", this::save),
                        button("Uložit jako…", this::saveAs))),
                section("Filtry", new VBox(4,
                        filterList,
                        button("Použít filtr", this::applySelected))),
                section("Parametr", new VBox(4, parameterLabel, slider)),
                section("Zobrazení", new VBox(6,
                        new HBox(12, showOriginal, showEdited),
                        button("Zpět", this::undo),
                        button("Obnovit originál", this::restoreOriginal))),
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
                item("Vygenerovat…", "Shortcut+N", this::generate),
                item("Otevřít…", "Shortcut+O", this::open),
                item("Uložit", "Shortcut+S", this::save),
                item("Uložit jako…", "Shortcut+Shift+S", this::saveAs),
                item("Konec", "Shortcut+Q", this::exit));

        Menu edit = new Menu("Úpravy");
        edit.getItems().addAll(
                item("Zpět", "Shortcut+Z", this::undo),
                item("Obnovit originál", null, this::restoreOriginal));

        Menu filters = new Menu("Filtry");
        for (Filter filter : FilterRegistry.all()) {
            filters.getItems().add(item(filter.name(), null, () -> {
                filterList.getSelectionModel().select(indexOf(filter.name()));
                applySelected();
            }));
        }

        Menu help = new Menu("Nápověda");
        help.getItems().add(item("O aplikaci", "F1", this::about));
        return new MenuBar(file, edit, filters, help);
    }

    /** Asks before unsaved changes would be thrown away. */
    public boolean confirmDiscard() {
        if (!model.hasUnsavedChanges()) {
            return true;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Neuložené změny budou ztraceny.");
        alert.setHeaderText("Pokračovat bez uložení?");
        alert.initOwner(stage);
        return alert.showAndWait().filter(ButtonType.OK::equals).isPresent();
    }

    private void exit() {
        if (confirmDiscard()) {
            Platform.exit();
        }
    }

    private void generate() {
        if (!confirmDiscard()) {
            return;
        }
        new GeneratorDialog(stage).showAndWait().ifPresent(generated -> {
            openDocument(generated);
            file = null;
            log("Vygenerován nový obrázek " + generated.width() + " × " + generated.height());
        });
    }

    private void open() {
        if (!confirmDiscard()) {
            return;
        }
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Otevřít obrázek");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Obrázky", "*.png", "*.jpg", "*.jpeg", "*.bmp", "*.gif"));
        File chosen = chooser.showOpenDialog(stage);
        if (chosen == null) {
            return;
        }
        try {
            openDocument(ImageFiles.load(chosen));
            file = chosen;
            log("Načten obrázek: " + chosen.getName());
        } catch (IOException e) {
            error("Obrázek se nepodařilo načíst", e.getMessage());
        }
    }

    private void save() {
        if (file == null) {
            saveAs();
        } else {
            write(file);
        }
    }

    private void saveAs() {
        if (model.isEmpty()) {
            log("Není co uložit.");
            return;
        }
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Uložit jako");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("PNG", "*.png"),
                new FileChooser.ExtensionFilter("JPEG", "*.jpg", "*.jpeg"),
                new FileChooser.ExtensionFilter("BMP", "*.bmp"));
        chooser.setInitialFileName("obrazek.png");
        File chosen = chooser.showSaveDialog(stage);
        if (chosen != null && write(chosen)) {
            file = chosen;
        }
    }

    private boolean write(File target) {
        try {
            ImageFiles.save(model.current(), target);
            model.markSaved();
            log("Uloženo: " + target.getName());
            return true;
        } catch (IOException e) {
            error("Obrázek se nepodařilo uložit", e.getMessage());
            return false;
        }
    }

    private int indexOf(String name) {
        for (int i = 0; i < filterList.getItems().size(); i++) {
            if (filterList.getItems().get(i).name().equals(name)) {
                return i;
            }
        }
        return -1;
    }

    private void updateParameter(Filter filter) {
        Parameter parameter = filter == null ? null : filter.parameter();
        slider.setDisable(parameter == null);
        if (parameter != null) {
            slider.setMin(parameter.min());
            slider.setMax(parameter.max());
            slider.setValue(parameter.defaultValue());
        }
        updateParameterLabel();
    }

    private void updateParameterLabel() {
        Filter filter = filterList.getSelectionModel().getSelectedItem();
        Parameter parameter = filter == null ? null : filter.parameter();
        parameterLabel.setText(parameter == null
                ? "Tento filtr nemá parametr."
                : parameter.label() + ": " + Math.round(slider.getValue()));
    }

    private void applySelected() {
        Filter filter = filterList.getSelectionModel().getSelectedItem();
        if (model.isEmpty() || filter == null) {
            log("Nejdřív otevřete obrázek a vyberte filtr.");
            return;
        }
        int value = (int) Math.round(slider.getValue());
        change(filter.apply(model.current(), value));
        log("Použit filtr: " + filter.name());
    }

    private void openDocument(PixelImage image) {
        model.open(image);
        showEdited.setSelected(true);
        refresh();
    }

    private void change(PixelImage image) {
        model.change(image);
        showEdited.setSelected(true);
        refresh();
    }

    private void refresh() {
        if (!model.isEmpty()) {
            PixelImage visible = showOriginal.isSelected() ? model.original() : model.current();
            imagePane.setImage(FxImages.toFx(visible));
        }
    }

    private void undo() {
        if (model.undo()) {
            showEdited.setSelected(true);
            refresh();
            log("Poslední úprava vrácena.");
        }
    }

    private void restoreOriginal() {
        if (!model.isEmpty()) {
            model.restoreOriginal();
            showEdited.setSelected(true);
            refresh();
            log("Obnoven originál.");
        }
    }

    private void about() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION,
                "Jednoduchý editor obrázků v JavaFX.\nTýmový projekt, 4. ročník.");
        alert.setHeaderText("Grafický editor");
        alert.initOwner(stage);
        alert.showAndWait();
    }

    private void error(String header, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText(header);
        alert.initOwner(stage);
        alert.showAndWait();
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
