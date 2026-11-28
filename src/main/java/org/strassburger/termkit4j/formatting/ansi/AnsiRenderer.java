package org.strassburger.termkit4j.formatting.ansi;

import org.strassburger.colorlab4j.color.Color;
import org.strassburger.termkit4j.formatting.Span;
import org.strassburger.termkit4j.formatting.StyledText;
import org.strassburger.termkit4j.formatting.StyledTextRenderer;

import java.util.ArrayList;
import java.util.List;

/**
 * A StyledTextRenderer implementation that renders text with ANSI escape codes
 */
public class AnsiRenderer implements StyledTextRenderer {
    /**
     * Render the given StyledText to a string with ANSI escape codes
     * @param styledText the styled text to render
     * @return the ANSI encoded string
     */
    @Override
    public String render(StyledText styledText) {
        StringBuilder sb = new StringBuilder();
        for (Span span : styledText.spans()) {
            sb.append(renderSpan(span));
        }
        return sb.toString();
    }

    private String renderSpan(Span span) {
        StringBuilder rendered = new StringBuilder();

        if (span.style().isBold()) rendered.append(AnsiCode.BOLD);
        if (span.style().isUnderline()) rendered.append(AnsiCode.UNDERLINE);
        if (span.style().isInverse()) rendered.append(AnsiCode.INVERSE);
        if (span.style().isItalic()) rendered.append(AnsiCode.ITALIC);
        if (span.style().isDim()) rendered.append(AnsiCode.DIM);
        if (span.style().isBlinking()) rendered.append(AnsiCode.BLINK);
        if (span.style().isHidden()) rendered.append(AnsiCode.HIDDEN);
        if (span.style().foreground() != null) rendered.append(span.style().foreground().toAnsi());
        if (span.style().background() != null) rendered.append(span.style().background().toAnsiBackground());

        if (span.style().bgGradient() == null && span.style().fgGradient() == null) {
            rendered.append(span.text());
        } else {
            int[] codePoints = span.text().codePoints().toArray();
            int steps = codePoints.length;
            List<Color> fgColors = new ArrayList<>();
            List<Color> bgColors = new ArrayList<>();

            if (span.style().fgGradient() != null) {
                fgColors.addAll(span.style().fgGradient().getColorsExact(steps));
            }
            if (span.style().bgGradient() != null) {
                bgColors.addAll(span.style().bgGradient().getColorsExact(steps));
            }

            for (int i = 0; i < codePoints.length; i++) {
                if (!fgColors.isEmpty()) rendered.append(fgColors.get(i).toAnsi());
                if (!bgColors.isEmpty()) rendered.append(bgColors.get(i).toAnsiBackground());
                rendered.appendCodePoint(codePoints[i]);
            }
        }

        rendered.append(AnsiCode.RESET);
        return rendered.toString();
    }
}
