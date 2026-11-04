package cz.editor.image;

/** Image stored as an array of ARGB pixels, independent of the GUI. */
public class PixelImage {

    private final int width;
    private final int height;
    private final int[] pixels;

    public PixelImage(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Image size must be positive");
        }
        this.width = width;
        this.height = height;
        this.pixels = new int[width * height];
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public int get(int x, int y) {
        return pixels[y * width + x];
    }

    public void set(int x, int y, int argb) {
        pixels[y * width + x] = argb;
    }

    /** Direct access to the pixel buffer, row by row. */
    public int[] pixels() {
        return pixels;
    }

    public static int argb(int a, int r, int g, int b) {
        return (clamp(a) << 24) | (clamp(r) << 16) | (clamp(g) << 8) | clamp(b);
    }

    public static int alpha(int argb) {
        return argb >>> 24;
    }

    public static int red(int argb) {
        return (argb >> 16) & 0xff;
    }

    public static int green(int argb) {
        return (argb >> 8) & 0xff;
    }

    public static int blue(int argb) {
        return argb & 0xff;
    }

    public static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }
}
