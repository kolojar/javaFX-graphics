package cz.editor.model;

import cz.editor.image.PixelImage;
import java.util.ArrayDeque;
import java.util.Deque;

/** State of the edited document: the loaded original and the current version. */
public class EditorModel {

    private static final int HISTORY_LIMIT = 20;

    private final Deque<PixelImage> history = new ArrayDeque<>();
    private PixelImage original;
    private PixelImage current;
    private PixelImage saved;

    /** Starts a new document. */
    public void open(PixelImage image) {
        original = image;
        current = image;
        history.clear();
        saved = image;
    }

    public void change(PixelImage image) {
        history.push(current);
        if (history.size() > HISTORY_LIMIT) {
            history.removeLast();
        }
        current = image;
    }

    /** Returns false when there is nothing to undo. */
    public boolean undo() {
        if (history.isEmpty()) {
            return false;
        }
        current = history.pop();
        return true;
    }

    public void restoreOriginal() {
        change(original);
    }

    public void markSaved() {
        saved = current;
    }

    public boolean hasUnsavedChanges() {
        return current != saved;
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
