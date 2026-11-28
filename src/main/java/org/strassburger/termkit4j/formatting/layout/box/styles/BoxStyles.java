package org.strassburger.termkit4j.formatting.layout.box.styles;

/**
 * Predefined box styles
 */
public final class BoxStyles {
    public static final BoxStyle DEFAULT = new DefaultBoxStyle();
    public static final BoxStyle UNICODE_BOX = new UnicodeBoxStyle();
    public static final BoxStyle ROUNDED = new RoundedBoxStyle();
    public static final BoxStyle DOUBLE = new DoubleBoxStyle();
    public static final BoxStyle HEAVY = new HeavyBoxStyle();

    private BoxStyles() {}
}
