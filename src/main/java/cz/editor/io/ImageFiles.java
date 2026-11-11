package cz.editor.io;

import cz.editor.image.PixelImage;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/** Loading and saving image files. */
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

    /** Saves in the format given by the file extension (png, jpg or bmp). */
    public static void save(PixelImage image, File file) throws IOException {
        String format = formatOf(file.getName());
        boolean transparency = format.equals("png");
        BufferedImage out = new BufferedImage(image.width(), image.height(),
                transparency ? BufferedImage.TYPE_INT_ARGB : BufferedImage.TYPE_INT_RGB);
        out.setRGB(0, 0, image.width(), image.height(), image.pixels(), 0, image.width());
        if (!ImageIO.write(out, format, file)) {
            throw new IOException("Formát " + format + " nelze uložit");
        }
    }

    static String formatOf(String fileName) {
        String name = fileName.toLowerCase();
        if (name.endsWith(".jpg") || name.endsWith(".jpeg")) {
            return "jpg";
        }
        if (name.endsWith(".bmp")) {
            return "bmp";
        }
        return "png";
    }
}
