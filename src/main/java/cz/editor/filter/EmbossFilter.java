package cz.editor.filter;

/** Relief effect: edges look raised, flat areas turn gray. */
public class EmbossFilter extends ConvolutionFilter {

    public EmbossFilter() {
        super(new int[] {
                -2, -1, 0,
                -1,  0, 1,
                 0,  1, 2}, 128);
    }

    @Override
    public String name() {
        return "Emboss";
    }
}
