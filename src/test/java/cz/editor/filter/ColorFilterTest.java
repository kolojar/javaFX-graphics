package cz.editor.filter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import cz.editor.image.PixelImage;
import org.junit.jupiter.api.Test;

class ColorFilterTest {

    private static PixelImage pixel(int argb) {
        PixelImage image = new PixelImage(1, 1);
        image.set(0, 0, argb);
        return image;
    }

    private static int apply(Filter filter, int argb, int value) {
        return filter.apply(pixel(argb), value).get(0, 0);
    }

    @Test
    void negativeInvertsColoursAndKeepsAlpha() {
        assertEquals(0x80ff00f0, apply(new NegativeFilter(), 0x8000ff0f, 0));
    }

    @Test
    void grayscaleHasEqualChannels() {
        int result = apply(new GrayscaleFilter(), 0xffff0000, 0);
        assertEquals(PixelImage.red(result), PixelImage.green(result));
        assertEquals(PixelImage.green(result), PixelImage.blue(result));
    }

    @Test
    void thresholdGivesBlackOrWhite() {
        assertEquals(0xffffffff, apply(new ThresholdFilter(), 0xffc8c8c8, 128));
        assertEquals(0xff000000, apply(new ThresholdFilter(), 0xff323232, 128));
    }

    @Test
    void brightnessIsClamped() {
        assertEquals(0xffffffff, apply(new BrightnessFilter(), 0xfff0f0f0, 100));
        assertEquals(0xff000000, apply(new BrightnessFilter(), 0xff101010, -100));
    }

    @Test
    void zeroContrastChangesNothing() {
        assertEquals(0xff123456, apply(new ContrastFilter(), 0xff123456, 0));
    }
}
