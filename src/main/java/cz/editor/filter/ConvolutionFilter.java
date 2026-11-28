package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Base class for filters that combine each pixel with its neighbours using a 3×3 matrix. */
public abstract class ConvolutionFilter implements Filter {

    private final int[] kernel;
    private final int offset;

    protected ConvolutionFilter(int[] kernel, int offset) {
        this.kernel = kernel;
        this.offset = offset;
    }

    @Override
    public PixelImage apply(PixelImage source, int value) {
        PixelImage result = new PixelImage(source.width(), source.height());
        for (int y = 0; y < source.height(); y++) {
            for (int x = 0; x < source.width(); x++) {
                result.set(x, y, convolve(source, x, y));
            }
        }
        return result;
    }

    private int convolve(PixelImage source, int x, int y) {
        int r = offset;
        int g = offset;
        int b = offset;
        for (int i = 0; i < 9; i++) {
            // pixels outside the image repeat the edge
            int nx = Math.max(0, Math.min(source.width() - 1, x + i % 3 - 1));
            int ny = Math.max(0, Math.min(source.height() - 1, y + i / 3 - 1));
            int argb = source.get(nx, ny);
            r += PixelImage.red(argb) * kernel[i];
            g += PixelImage.green(argb) * kernel[i];
            b += PixelImage.blue(argb) * kernel[i];
        }
        return PixelImage.argb(PixelImage.alpha(source.get(x, y)), r, g, b);
    }
}
