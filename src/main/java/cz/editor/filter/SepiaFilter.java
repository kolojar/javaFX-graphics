package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Old photo look. The parameter mixes the original with the sepia colour. */
public class SepiaFilter extends PointFilter {

    @Override
    public String name() {
        return "Sépie";
    }

    @Override
    public Parameter parameter() {
        return new Parameter("Intenzita (%)", 0, 100, 100);
    }

    @Override
    protected int transform(int argb, int value) {
        int r = PixelImage.red(argb);
        int g = PixelImage.green(argb);
        int b = PixelImage.blue(argb);
        return PixelImage.argb(PixelImage.alpha(argb),
                mix(r, 0.393 * r + 0.769 * g + 0.189 * b, value),
                mix(g, 0.349 * r + 0.686 * g + 0.168 * b, value),
                mix(b, 0.272 * r + 0.534 * g + 0.131 * b, value));
    }

    private static int mix(int original, double sepia, int percent) {
        double limited = Math.min(255, sepia);
        return (int) Math.round(original + (limited - original) * percent / 100.0);
    }
}
