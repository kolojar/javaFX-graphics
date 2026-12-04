package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Black and white image: pixels at or above the threshold become white. */
public class ThresholdFilter extends PointFilter {

    @Override
    public String name() {
        return "Prahování";
    }

    @Override
    public Parameter parameter() {
        return new Parameter("Práh", 0, 255, 128);
    }

    @Override
    protected int transform(int argb, int value) {
        // perceived brightness gives better results than a plain average
        int colour = Luminance.of(argb) >= value ? 255 : 0;
        return PixelImage.argb(PixelImage.alpha(argb), colour, colour, colour);
    }
}
