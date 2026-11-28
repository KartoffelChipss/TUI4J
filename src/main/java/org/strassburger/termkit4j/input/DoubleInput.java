package org.strassburger.termkit4j.input;

import org.strassburger.termkit4j.console.Console;
import org.strassburger.termkit4j.formatting.StyledText;
import org.strassburger.termkit4j.input.exceptions.InputValidationException;

public class DoubleInput extends Input<Double, DoubleInput> {

    /**
     * Create a new DoubleInput with the given prompt
     * @param prompt the prompt to display
     * @return the new DoubleInput
     */
    public static DoubleInput withPrompt(String prompt) {
        return new DoubleInput().prompt(prompt);
    }

    /**
     * Create a new DoubleInput with the given prompt
     * @param prompt the prompt to display
     * @return the new DoubleInput
     */
    public static DoubleInput withPrompt(StyledText prompt) {
        return new DoubleInput().prompt(prompt);
    }

    private boolean inline = true;
    private boolean allowComma = true;

    @Override
    protected void printPrompt(Console console) {
        printPromptAndCursor(console, inline);
    }

    @Override
    protected Double parse(String input) throws InputValidationException {
        if (allowComma) input = input.replace(",", ".");
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw invalidInput();
        }
    }

    public DoubleInput inline(boolean inline) {
        this.inline = inline;
        return this;
    }

    /**
     * Set whether the input should allow commas as decimal separators.
     * @param allowComma Whether to allow commas as decimal separators.
     * @return The DoubleInput object.
     */
    public DoubleInput allowComma(boolean allowComma) {
        this.allowComma = allowComma;
        return this;
    }

    public boolean inline() {
        return inline;
    }

    public boolean allowComma() {
        return allowComma;
    }
}
