package cz.editor.io;

import cz.editor.image.PixelImage;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/** Loading image files. */
public final class ImageFiles {

    private ImageFiles() {
    }

    public static PixelImage load(File file) throws IOException {
        BufferedImage image = ImageIO.read(file);
        if (image == null) {
            throw new IOException("Nepodporovaný formát obrázku");
        }
        PixelImage result = new PixelImage(image.getWidth(), image.getHeight());
        image.getRGB(0, 0, result.width(), result.height(), result.pixels(), 0, result.width());
        return result;
    }
}
