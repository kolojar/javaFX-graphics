package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Changes the contrast of the image. */
public class ContrastFilter extends PointFilter {

    @Override
    public String name() {
        return "Kontrast";
    }

    @Override
    public Parameter parameter() {
        return new Parameter("Kontrast", -100, 100, 30);
    }

    @Override
    protected int transform(int argb, int value) {
        // standard contrast correction factor for value in <-255, 255>
        double factor = 259.0 * (value + 255) / (255.0 * (259 - value));
        return PixelImage.argb(PixelImage.alpha(argb),
                stretch(PixelImage.red(argb), factor),
                stretch(PixelImage.green(argb), factor),
                stretch(PixelImage.blue(argb), factor));
    }

    private static int stretch(int channel, double factor) {
        return (int) Math.round(factor * (channel - 128) + 128);
    }
}
