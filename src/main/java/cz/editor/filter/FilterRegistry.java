package cz.editor.filter;

import java.util.List;

/** All filters offered by the editor, in menu order. */
public final class FilterRegistry {

    private FilterRegistry() {
    }

    public static List<Filter> all() {
        return List.of(
                new NegativeFilter(),
                new GrayscaleFilter(),
                new ThresholdFilter(),
                new MirrorFilter(),
                new RotateFilter(),
                new BrightnessFilter(),
                new ContrastFilter(),
                new PixelateFilter(),
                new BlurFilter(),
                new SharpenFilter(),
                new SepiaFilter(),
                new EmbossFilter()
        );
    }
}
