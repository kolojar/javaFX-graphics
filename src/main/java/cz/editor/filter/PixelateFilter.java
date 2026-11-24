package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Pixelizace */
public class PixelateFilter implements Filter {

    @Override
    public String name() {
        return "Pixelizace";
    }

    @Override
    public Parameter parameter() {
        return new Parameter("Velikost bloku", 2, 50, 10);
    }

    @Override
    public PixelImage apply(PixelImage source, int value) {
        int size = Math.max(1, value);
        PixelImage result = new PixelImage(source.width(), source.height());
        for (int top = 0; top < source.height(); top += size) {
            for (int left = 0; left < source.width(); left += size) {
                fillBlock(source, result, left, top, size);
            }
        }
        return result;
    }

    /** Fills one block with the average colour of its pixels. */
    private void fillBlock(PixelImage source, PixelImage result, int left, int top, int size) {
        int right = Math.min(left + size, source.width());
        int bottom = Math.min(top + size, source.height());
        long a = 0;
        long r = 0;
        long g = 0;
        long b = 0;
        for (int y = top; y < bottom; y++) {
            for (int x = left; x < right; x++) {
                int argb = source.get(x, y);
                a += PixelImage.alpha(argb);
                r += PixelImage.red(argb);
                g += PixelImage.green(argb);
                b += PixelImage.blue(argb);
            }
        }
        int count = (right - left) * (bottom - top);
        int average = PixelImage.argb((int) (a / count), (int) (r / count),
                (int) (g / count), (int) (b / count));
        for (int y = top; y < bottom; y++) {
            for (int x = left; x < right; x++) {
                result.set(x, y, average);
            }
        }
    }
}
