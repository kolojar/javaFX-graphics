package cz.editor.ui;

import cz.editor.generate.ImageGenerator;
import cz.editor.image.PixelImage;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.layout.GridPane;
import javafx.stage.Window;

/** Asks for the type and size of a generated image. */
public class GeneratorDialog extends Dialog<PixelImage> {

    public GeneratorDialog(Window owner) {
        initOwner(owner);
        setTitle("Nový obrázek");

        ComboBox<ImageGenerator.Type> type = new ComboBox<>();
        type.getItems().setAll(ImageGenerator.Type.values());
        type.getSelectionModel().selectFirst();
        Spinner<Integer> width = new Spinner<>(16, 4000, 800, 50);
        Spinner<Integer> height = new Spinner<>(16, 4000, 600, 50);
        width.setEditable(true);
        height.setEditable(true);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));
        grid.addRow(0, new Label("Typ"), type);
        grid.addRow(1, new Label("Šířka"), width);
        grid.addRow(2, new Label("Výška"), height);

        getDialogPane().setContent(grid);
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        setResultConverter(button -> button == ButtonType.OK
                ? ImageGenerator.generate(type.getValue(), width.getValue(), height.getValue(),
                        System.nanoTime())
                : null);
    }
}
