package cz.editor.filter;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import cz.editor.generate.ImageGenerator;
import cz.editor.image.PixelImage;
import org.junit.jupiter.api.Test;

class GeometryFilterTest {

    private final PixelImage sample =
            ImageGenerator.generate(ImageGenerator.Type.LANDSCAPE, 40, 30, 1);

    @Test
    void mirroringTwiceGivesTheOriginal() {
        Filter mirror = new MirrorFilter();
        assertArrayEquals(sample.pixels(), mirror.apply(mirror.apply(sample, 0), 0).pixels());
    }

    @Test
    void rotationSwapsSides() {
        PixelImage rotated = new RotateFilter().apply(sample, 0);
        assertEquals(30, rotated.width());
        assertEquals(40, rotated.height());
    }

    @Test
    void blurKeepsFlatColour() {
        PixelImage flat = new PixelImage(5, 5);
        java.util.Arrays.fill(flat.pixels(), 0xff336699);
        assertArrayEquals(flat.pixels(), new BlurFilter().apply(flat, 2).pixels());
        assertArrayEquals(flat.pixels(), new SharpenFilter().apply(flat, 0).pixels());
    }

    @Test
    void pixelateMakesOneColourPerBlock() {
        PixelImage result = new PixelateFilter().apply(sample, 10);
        assertEquals(result.get(0, 0), result.get(9, 9));
    }
}
