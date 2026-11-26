package cz.editor.model;

import cz.editor.image.PixelImage;

/** State of the edited document: the loaded original and the current version. */
public class EditorModel {

    private PixelImage original;
    private PixelImage current;

    /** Starts a new document. */
    public void open(PixelImage image) {
        original = image;
        current = image;
    }

    public void change(PixelImage image) {
        current = image;
    }

    public void restoreOriginal() {
        change(original);
    }

    public boolean isEmpty() {
        return current == null;
    }

    public PixelImage original() {
        return original;
    }

    public PixelImage current() {
        return current;
    }
}
