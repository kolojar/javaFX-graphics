package cz.editor.filter;

/** Emphasises differences between a pixel and its neighbours. */
public class SharpenFilter extends ConvolutionFilter {

    public SharpenFilter() {
        super(new int[] {
                 0, -1,  0,
                -1,  5, -1,
                 0, -1,  0}, 0);
    }

    @Override
    public String name() {
        return "Ostření";
    }
}
