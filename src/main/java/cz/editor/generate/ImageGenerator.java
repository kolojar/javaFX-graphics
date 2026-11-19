package cz.editor.generate;

import cz.editor.image.PixelImage;
import java.util.Random;

/** Creates new images from scratch. */
public final class ImageGenerator {

    public enum Type {
        LANDSCAPE("Krajina"),
        GRADIENT("Barevný přechod"),
        CHECKERBOARD("Šachovnice"),
        CIRCLES("Soustředné kruhy");

        private final String label;

        Type(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private ImageGenerator() {
    }

    public static PixelImage generate(Type type, int width, int height, long seed) {
        return switch (type) {
            case LANDSCAPE -> landscape(width, height, new Random(seed));
            case GRADIENT -> gradient(width, height);
            case CHECKERBOARD -> checkerboard(width, height);
            case CIRCLES -> circles(width, height);
        };
    }

    private static PixelImage gradient(int width, int height) {
        PixelImage image = new PixelImage(width, height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int red = 255 * x / Math.max(1, width - 1);
                int green = 255 * y / Math.max(1, height - 1);
                image.set(x, y, PixelImage.argb(255, red, green, 255 - red));
            }
        }
        return image;
    }

    private static PixelImage checkerboard(int width, int height) {
        PixelImage image = new PixelImage(width, height);
        int cell = Math.max(1, Math.min(width, height) / 8);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boolean dark = (x / cell + y / cell) % 2 == 1;
                image.set(x, y, dark ? 0xff303040 : 0xfff0f0e0);
            }
        }
        return image;
    }

    private static PixelImage circles(int width, int height) {
        PixelImage image = new PixelImage(width, height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double distance = Math.hypot(x - width / 2.0, y - height / 2.0);
                int wave = (int) (127.5 + 127.5 * Math.sin(distance / 12));
                image.set(x, y, PixelImage.argb(255, wave, 80, 255 - wave));
            }
        }
        return image;
    }

    /** Sky with a sun, two mountain ridges and a lake. */
    private static PixelImage landscape(int width, int height, Random random) {
        PixelImage image = new PixelImage(width, height);
        int horizon = height * 2 / 3;
        for (int y = 0; y < height; y++) {
            int shade = 120 * y / height;
            int colour = y < horizon
                    ? PixelImage.argb(255, 110 + shade, 180 + shade / 2, 245)
                    : PixelImage.argb(255, 40, 100 + shade / 3, 170);
            for (int x = 0; x < width; x++) {
                image.set(x, y, colour);
            }
        }
        sun(image, width * 3 / 4, height / 5, Math.max(2, height / 12));
        ridge(image, random, horizon, height / 3, 0xff6f8fb8);
        ridge(image, random, horizon, height / 6, 0xff2f5d50);
        return image;
    }

    private static void sun(PixelImage image, int cx, int cy, int radius) {
        for (int y = Math.max(0, cy - radius); y < Math.min(image.height(), cy + radius); y++) {
            for (int x = Math.max(0, cx - radius); x < Math.min(image.width(), cx + radius); x++) {
                if (Math.hypot(x - cx, y - cy) <= radius) {
                    image.set(x, y, 0xfffff3c4);
                }
            }
        }
    }

    /** Draws a jagged line of mountains standing on the horizon. */
    private static void ridge(PixelImage image, Random random, int horizon, int maxHeight, int colour) {
        int step = Math.max(1, image.width() / 8);
        int previous = random.nextInt(maxHeight + 1);
        for (int start = 0; start < image.width(); start += step) {
            int next = random.nextInt(maxHeight + 1);
            for (int x = start; x < Math.min(start + step, image.width()); x++) {
                int peak = previous + (next - previous) * (x - start) / step;
                for (int y = Math.max(0, horizon - peak); y < horizon; y++) {
                    image.set(x, y, colour);
                }
            }
            previous = next;
        }
    }
}
