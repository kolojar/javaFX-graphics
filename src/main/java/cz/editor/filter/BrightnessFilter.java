package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Changes the brightness of the image. */
public class BrightnessFilter extends PointFilter {

    @Override
    public String name() {
        return "Jas";
    }

    @Override
    public Parameter parameter() {
        return new Parameter("Jas", -100, 100, 30);
    }

    @Override
    protected int transform(int argb, int value) {
        return PixelImage.argb(PixelImage.alpha(argb),
                PixelImage.red(argb) + value,
                PixelImage.green(argb) + value,
                PixelImage.blue(argb) + value);
    }
}
