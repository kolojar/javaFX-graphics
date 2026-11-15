package cz.editor.filter;

/** Adjustable value of a filter. */
public record Parameter(String label, int min, int max, int defaultValue) {
}
