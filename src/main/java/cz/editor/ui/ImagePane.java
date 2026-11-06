package cz.editor.ui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;

/** Shows an image centred and scaled down to fit the available space. */
public class ImagePane extends Region {

    private final ImageView view = new ImageView();

    public ImagePane() {
        view.setPreserveRatio(true);
        view.setSmooth(true);
        getChildren().add(view);
        getStyleClass().add("image-pane");
        setMinSize(200, 200);
    }

    public void setImage(Image image) {
        view.setImage(image);
        requestLayout();
    }

    @Override
    protected void layoutChildren() {
        Image image = view.getImage();
        if (image == null) {
            return;
        }
        double width = Math.min(image.getWidth(), getWidth() - 20);
        double height = Math.min(image.getHeight(), getHeight() - 20);
        view.setFitWidth(width);
        view.setFitHeight(height);
        double shownWidth = view.getBoundsInLocal().getWidth();
        double shownHeight = view.getBoundsInLocal().getHeight();
        view.relocate((getWidth() - shownWidth) / 2, (getHeight() - shownHeight) / 2);
    }
}
