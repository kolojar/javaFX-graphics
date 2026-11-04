package cz.editor.filter;

import cz.editor.image.PixelImage;

/** Base class for filters that compute every pixel only from its own colour. */
public abstract class PointFilter implements Filter {

    protected abstract int transform(int argb, int value);

    @Override
    public PixelImage apply(PixelImage source, int value) {
        PixelImage result = new PixelImage(source.width(), source.height());
        int[] in = source.pixels();
        int[] out = result.pixels();
        for (int i = 0; i < in.length; i++) {
            out[i] = transform(in[i], value);
        }
        return result;
    }
}
