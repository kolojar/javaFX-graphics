package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Rozmazání */
public class BlurFilter implements Filter {

    @Override
    public String name() {
        return "Rozmazání";
    }

    @Override
    public Parameter parameter() {
        return new Parameter("Poloměr", 1, 15, 3);
    }

    @Override
    public PixelImage apply(PixelImage source, int value) {
        // box blur done in two passes: horizontal, then vertical
        int radius = Math.max(1, value);
        return pass(pass(source, radius, 1, 0), radius, 0, 1);
    }

    private PixelImage pass(PixelImage source, int radius, int dx, int dy) {
        PixelImage result = new PixelImage(source.width(), source.height());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                int a = 0;
                int r = 0;
                int g = 0;
                int b = 0;
                for (int i = -radius; i <= radius; i++) {
                    int nx = Math.max(0, Math.min(source.width() - 1, x + i * dx));
                    int ny = Math.max(0, Math.min(source.height() - 1, y + i * dy));
                    int argb = source.get(nx, ny);
                    a += PixelImage.alpha(argb);
                    r += PixelImage.red(argb);
                    g += PixelImage.green(argb);
                    b += PixelImage.blue(argb);
                }
                int count = 2 * radius + 1;
                result.set(x, y, PixelImage.argb(a / count, r / count, g / count, b / count));
            }
        }
        return result;
    }
}
