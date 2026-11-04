package cz.editor.filter;

import cz.editor.image.PixelImage;

/** One image operation. Filters never modify the source image. */
public interface Filter {

    String name();

    PixelImage apply(PixelImage source, int value);
}
