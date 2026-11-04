package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Inverts all colour channels, alpha stays. */
public class NegativeFilter extends PointFilter {

    @Override
    public String name() {
        return "Negativ";
    }

    @Override
    protected int transform(int argb, int value) {
        return PixelImage.argb(PixelImage.alpha(argb),
                255 - PixelImage.red(argb),
                255 - PixelImage.green(argb),
                255 - PixelImage.blue(argb));
    }
}
