package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Converts the image to shades of gray. */
public class GrayscaleFilter extends PointFilter {

    @Override
    public String name() {
        return "Odstíny šedi";
    }

    @Override
    protected int transform(int argb, int value) {
        int gray = Luminance.of(argb);
        return PixelImage.argb(PixelImage.alpha(argb), gray, gray, gray);
    }
}
