package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Zrcadlení */
public class MirrorFilter implements Filter {

    @Override
    public String name() {
        return "Zrcadlení";
    }

    @Override
    public PixelImage apply(PixelImage source, int value) {
        PixelImage result = new PixelImage(source.width(), source.height());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                result.set(source.width() - 1 - x, y, source.get(x, y));
            }
        }
        return result;
    }
}
