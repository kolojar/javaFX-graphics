package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Perceived brightness of a colour (ITU-R BT.601 weights). */
final class Luminance {

    private Luminance() {
    }

    static int of(int argb) {
        return (299 * PixelImage.red(argb)
                + 587 * PixelImage.green(argb)
                + 114 * PixelImage.blue(argb)) / 1000;
    }
}
