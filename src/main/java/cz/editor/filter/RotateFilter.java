package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Otočení o 90° */
public class RotateFilter implements Filter {

    @Override
    public String name() {
        return "Otočení o 90°";
    }

    @Override
    public PixelImage apply(PixelImage source, int value) {
        // width and height are swapped
        PixelImage result = new PixelImage(source.height(), source.width());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                result.set(source.height() - 1 - y, x, source.get(x, y));
            }
        }
        return result;
    }
}
