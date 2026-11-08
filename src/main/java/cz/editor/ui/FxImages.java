package cz.editor.ui;

import cz.editor.image.PixelImage;
import javafx.scene.image.Image;
import javafx.scene.image.PixelFormat;
import javafx.scene.image.WritableImage;

/** Conversion between PixelImage and JavaFX images. */
public final class FxImages {

    private FxImages() {
    }

    public static Image toFx(PixelImage source) {
        WritableImage image = new WritableImage(source.width(), source.height());
        image.getPixelWriter().setPixels(0, 0, source.width(), source.height(),
                PixelFormat.getIntArgbInstance(), source.pixels(), 0, source.width());
        return image;
    }
}
