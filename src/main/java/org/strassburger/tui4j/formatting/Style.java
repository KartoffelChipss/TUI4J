package org.strassburger.tui4j.formatting;

import org.jspecify.annotations.Nullable;
import org.strassburger.colorlab4j.color.Color;
import org.strassburger.colorlab4j.gradients.Gradient;
import org.strassburger.tui4j.formatting.ansi.AnsiCode;

import java.util.Objects;

/**
 * Represents text style attributes.
 */
public final class Style {
    private final @Nullable Color foreground;
    private final @Nullable Color background;
    private final boolean bold;
    private final boolean underline;
    private final boolean inverse;
    private final boolean italic;
    private final boolean dim;
    private final boolean blinking;
    private final boolean hidden;
    private final @Nullable Gradient<?> fgGradient;
    private final @Nullable Gradient<?> bgGradient;

    /**
     * Default style
     */
    public Style() {
        this(null, null, false, false, false, false, false, false, false, null, null);
    }

    private Style(
            @Nullable Color foreground,
            @Nullable Color background,
            boolean bold,
            boolean underline,
            boolean inverse,
            boolean italic,
            boolean dim,
            boolean blinking,
            boolean hidden,
            @Nullable Gradient<?> fgGradient,
            @Nullable Gradient<?> bgGradient
    ) {
        this.foreground = foreground;
        this.background = background;
        this.bold = bold;
        this.underline = underline;
        this.inverse = inverse;
        this.italic = italic;
        this.dim = dim;
        this.blinking = blinking;
        this.hidden = hidden;
        this.fgGradient = fgGradient;
        this.bgGradient = bgGradient;
    }

    /**
     * Copy constructor
     */
    public Style(Style other) {
        this(
                other.foreground,
                other.background,
                other.bold,
                other.underline,
                other.inverse,
                other.italic,
                other.dim,
                other.blinking,
                other.hidden,
                other.fgGradient,
                other.bgGradient
        );
    }


    public Style fg(Color color) {
        Objects.requireNonNull(color, "Foreground color cannot be null");
        return new Style(color, background, bold, underline, inverse, italic, dim, blinking, hidden, fgGradient, bgGradient);
    }

    public Style bg(Color color) {
        Objects.requireNonNull(color, "Background color cannot be null");
        return new Style(foreground, color, bold, underline, inverse, italic, dim, blinking, hidden, fgGradient, bgGradient);
    }

    public Style bold() {
        return new Style(foreground, background, true, underline, inverse, italic, dim, blinking, hidden, fgGradient, bgGradient);
    }

    public Style underline() {
        return new Style(foreground, background, bold, true, inverse, italic, dim, blinking, hidden, fgGradient, bgGradient);
    }

    public Style inverse() {
        return new Style(foreground, background, bold, underline, true, italic, dim, blinking, hidden, fgGradient, bgGradient);
    }

    public Style italic() {
        return new Style(foreground, background, bold, underline, inverse, true, dim, blinking, hidden, fgGradient, bgGradient);
    }

    public Style dim() {
        return new Style(foreground, background, bold, underline, inverse, italic, true, blinking, hidden, fgGradient, bgGradient);
    }

    /**
     * Make the text blink
     * <p>
     * Note: Blinking text is not supported by every terminal and is often disabled by default.
     * If the text does not blink, check the terminal settings. On macOS, both Terminal and iTerm2
     * have a "Blinking text" option under Settings &rarr; Profiles &rarr; Text.
     * </p>
     * @return a new Style with blinking enabled
     */
    public Style blinking() {
        return new Style(foreground, background, bold, underline, inverse, italic, dim, true, hidden, fgGradient, bgGradient);
    }

    /**
     * Hide the text (ANSI conceal). The text still takes up space and can be selected or copied,
     * so this must not be used to hide sensitive information such as passwords.
     * @return a new Style with hidden enabled
     */
    public Style hidden() {
        return new Style(foreground, background, bold, underline, inverse, italic, dim, blinking, true, fgGradient, bgGradient);
    }

    /**
     * Color the text with a foreground gradient. The gradient is spread across the characters
     * of each span, so every character gets its own color. If a foreground color is also set,
     * the gradient takes precedence.
     * @param gradient the gradient to use for the foreground
     * @return a new Style with the foreground gradient set
     */
    public Style fgGradient(Gradient<?> gradient) {
        Objects.requireNonNull(gradient, "Gradient cannot be null");
        return new Style(foreground, background, bold, underline, inverse, italic, dim, blinking, hidden, gradient, bgGradient);
    }

    /**
     * Color the background with a gradient. The gradient is spread across the characters
     * of each span, so every character gets its own background color. If a background color
     * is also set, the gradient takes precedence.
     * @param gradient the gradient to use for the background
     * @return a new Style with the background gradient set
     */
    public Style bgGradient(Gradient<?> gradient) {
        Objects.requireNonNull(gradient, "Gradient cannot be null");
        return new Style(foreground, background, bold, underline, inverse, italic, dim, blinking, hidden, fgGradient, gradient);
    }


    public @Nullable Color foreground() {
        return foreground;
    }

    public @Nullable Color background() {
        return background;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isUnderline() {
        return underline;
    }

    public boolean isInverse() {
        return inverse;
    }

    public boolean isItalic() {
        return italic;
    }

    public boolean isDim() {
        return dim;
    }

    public boolean isBlinking() {
        return blinking;
    }

    public boolean isHidden() {
        return hidden;
    }

    /**
     * Get the foreground gradient of this style
     * @return the foreground gradient, or {@code null} if none is set
     */
    public @Nullable Gradient<?> fgGradient() {
        return fgGradient;
    }

    /**
     * Get the background gradient of this style
     * @return the background gradient, or {@code null} if none is set
     */
    public @Nullable Gradient<?> bgGradient() {
        return bgGradient;
    }

    @Override
    public String toString() {
        return "Style{" +
                "foreground=" + foreground +
                ", background=" + background +
                ", bold=" + bold +
                ", underline=" + underline +
                ", inverse=" + inverse +
                ", italic=" + italic +
                ", dim=" + dim +
                ", blinking=" + blinking +
                ", hidden=" + hidden +
                ", fgGradient=" + fgGradient +
                ", bgGradient=" + bgGradient +
                '}';
    }

    @Override
    public boolean equals(@Nullable Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Style style = (Style) object;
        return bold == style.bold && underline == style.underline && inverse == style.inverse && italic == style.italic && dim == style.dim && blinking == style.blinking && hidden == style.hidden && Objects.equals(foreground, style.foreground) && Objects.equals(background, style.background) && Objects.equals(fgGradient, style.fgGradient) && Objects.equals(bgGradient, style.bgGradient);
    }

    @Override
    public int hashCode() {
        return Objects.hash(foreground, background, bold, underline, inverse, italic, dim, blinking, hidden, fgGradient, bgGradient);
    }
}