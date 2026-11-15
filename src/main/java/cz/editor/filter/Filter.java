package cz.editor.filter;

import cz.editor.image.PixelImage;

/** One image operation. Filters never modify the source image. */
public interface Filter {

    String name();

    /** Returns null when the filter has nothing to adjust. */
    default Parameter parameter() {
        return null;
    }

    PixelImage apply(PixelImage source, int value);
}
